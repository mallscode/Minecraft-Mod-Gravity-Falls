package mineiros.modid.blocks;

import mineiros.modid.init.ModEntityTypes;
import mineiros.modid.init.ModItem;
import mineiros.modid.init.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class RitualBlock extends Block {

    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    protected static final VoxelShape SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 27.2, 16.0);

    public RitualBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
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
        return SHAPE;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide()) {

            boolean temPinheiro = possuiItem(player, ModItem.PINHEIRO);
            boolean temCruz = possuiItem(player, ModItem.CRUZ);
            boolean temEstrela = possuiItem(player, ModItem.ESTRELA);
            boolean temPeixe = possuiItem(player, ModItem.PEIXE);

            if (temPinheiro && temCruz && temEstrela && temPeixe) {

                // 1. Consome 1 unidade de cada item do inventário do jogador (se não estiver no criativo)
                if (!player.getAbilities().instabuild) {
                    removerUmItem(player, ModItem.PINHEIRO);
                    removerUmItem(player, ModItem.CRUZ);
                    removerUmItem(player, ModItem.ESTRELA);
                    removerUmItem(player, ModItem.PEIXE);
                }

                // 2. Destrói uma grande área ao redor do ritual (Raio de 3 blocos em X, Y e Z)
                destruirAreaAoRedor(level, pos, 2);

                // 3. Preenche a área definida entre os dois cantos no mapa
                gerarBlocosNoMapa(level);

                // 4. Invoca o Bill Cypher no topo da posição do ritual
                if (ModEntityTypes.BILL_CYPHER != null) {
                    ModEntityTypes.BILL_CYPHER.spawn(
                            (net.minecraft.server.level.ServerLevel) level,
                            pos.above(),
                            EntitySpawnReason.TRIGGERED
                    );
                }

                // Efeitos visuais e sonoros impactantes
                player.displayClientMessage(
                        Component.literal("Que lugar é esse? Um mod num trabalho escolar? Hahahaha, isso é tão engraçado!"),
                        false
                );

                level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), ModSounds.BILL_CYPHER_LAUGH1, SoundSource.BLOCKS, 8.0F, 1.0F);

            } else {
                // Mensagem e som tenso de falha
                player.displayClientMessage(
                        Component.literal("Busque os quatro itens."),
                        true
                );
                level.playSound(null, pos, SoundEvents.WARDEN_HEARTBEAT, SoundSource.BLOCKS, 1.2F, 0.8F);
            }
        }

        return InteractionResult.SUCCESS;
    }

    // Preenche a área entre canto1 e canto2 com o bloco escolhido
    private void gerarBlocosNoMapa(Level level) {
        BlockPos canto1 = new BlockPos(1204, 83, 152); // Troque pelas coordenadas X, Y, Z do primeiro canto
        BlockPos canto2 = new BlockPos(1200, 87, 152); // Troque pelas coordenadas X, Y, Z do canto oposto

        BlockState blocoParaColocar = Blocks.GRAY_CONCRETE.defaultBlockState(); // Troque pelo bloco desejado

        for (BlockPos posAtual : BlockPos.betweenClosed(canto1, canto2)) {
            level.setBlock(posAtual, blocoParaColocar, 3);
        }
    }

    // Método para remover exatamente 1 unidade de um item do inventário
    private void removerUmItem(Player player, Item itemParaRemover) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.is(itemParaRemover)) {
                stack.shrink(1);
                break;
            }
        }
    }

    // Método para destruir um cubo de 4 blocos de raio sem dropar itens
    private void destruirAreaAoRedor(Level level, BlockPos posCentro, int raio) {
        for (int x = -raio; x <= raio; x++) {
            for (int y = -raio; y <= raio; y++) {
                for (int z = -raio; z <= raio; z++) {
                    BlockPos posAlvo = posCentro.offset(x, y, z);

                    // Evita destruir o próprio bloco de ritual no processo
                    if (!posAlvo.equals(posCentro)) {
                        // false = destrói o bloco instantaneamente sem dropar o item no chão
                        level.destroyBlock(posAlvo, false);
                    }
                }
            }
        }
    }

    private boolean possuiItem(Player player, Item itemBuscado) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.is(itemBuscado)) {
                return true;
            }
        }
        return false;
    }
}