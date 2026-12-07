package mineiros.modid.blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class Moldura extends HorizontalDirectionalBlock {

    public static final MapCodec<Moldura> CODEC = simpleCodec(Moldura::new);
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    // Propriedade para controlar se a moldura contém o item/pista do puzzle
    public static final BooleanProperty COM_ITEM = BooleanProperty.create("com_item");

    // Hitbox fina colada na parede (espessura de 2 pixels)
    private static final VoxelShape SHAPE_NORTH = Block.box(2.0D, 2.0D, 28.0D, 28.0D, 28.0D, 32.0D);
    private static final VoxelShape SHAPE_SOUTH = Block.box(2.0D, 2.0D, 0.0D, 28.0D, 28.0D, 2.0D);
    private static final VoxelShape SHAPE_EAST  = Block.box(0.0D, 2.0D, 2.0D, 2.0D, 28.0D, 28.0D);
    private static final VoxelShape SHAPE_WEST  = Block.box(28.0D, 2.0D, 2.0D, 32.0D, 28.0D, 28.0D);

    public Moldura(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(COM_ITEM, false));
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, COM_ITEM);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        switch (state.getValue(FACING)) {
            case SOUTH:
                return SHAPE_SOUTH;
            case NORTH:
                return SHAPE_NORTH;
            case WEST:
                return SHAPE_WEST;
            case EAST:
            default:
                return SHAPE_EAST;
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            boolean estaComItem = state.getValue(COM_ITEM);

            if (!estaComItem) {
                // Alterna o estado da moldura ao interagir (ex: revela o enigma na parede)
                level.setBlock(pos, state.setValue(COM_ITEM, true), 3);
                player.displayClientMessage(Component.literal("§eExaminaste a moldura e encontraste um compartimento secreto!"), true);
            } else {
                level.setBlock(pos, state.setValue(COM_ITEM, false), 3);
                player.displayClientMessage(Component.literal("§cFechaste a moldura."), true);
            }
        }
        return InteractionResult.SUCCESS;
    }
}