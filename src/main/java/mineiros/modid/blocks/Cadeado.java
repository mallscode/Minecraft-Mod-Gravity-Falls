package mineiros.modid.blocks;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Consumer;

public class Cadeado extends HorizontalDirectionalBlock {

    public static final MapCodec<Cadeado> CODEC = simpleCodec(Cadeado::new);
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;

    // Ponte estática para chamar a GUI no cliente sem importar classes do cliente diretamente
    public static Consumer<BlockPos> openScreenAction = pos -> {};

    private static final VoxelShape SHAPE_NORTH = Block.box(5.0D, 2.0D, 12.0D, 11.0D, 14.0D, 16.0D);
    private static final VoxelShape SHAPE_SOUTH = Block.box(5.0D, 2.0D, 0.0D, 11.0D, 14.0D, 4.0D);
    private static final VoxelShape SHAPE_EAST  = Block.box(0.0D, 2.0D, 5.0D, 4.0D, 14.0D, 11.0D);
    private static final VoxelShape SHAPE_WEST  = Block.box(12.0D, 2.0D, 5.0D, 16.0D, 14.0D, 11.0D);

    public Cadeado(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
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
        builder.add(FACING);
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
        if (level.isClientSide()) {
            openScreenAction.accept(pos);
        }
        return InteractionResult.SUCCESS;
    }
}