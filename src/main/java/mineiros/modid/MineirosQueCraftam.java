package mineiros.modid;

import mineiros.modid.blocks.Cadeado;
import mineiros.modid.init.ModBlock;
import mineiros.modid.init.ModEntityTypes;
import mineiros.modid.init.ModItem;
import mineiros.modid.network.CadeadoUnlockPayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

public class MineirosQueCraftam implements ModInitializer {
	public static final String MOD_ID = "mineiros-que-craftam";

	@Override
	public void onInitialize() {
		// Registros do Mod (Entidades, Atributos, Blocos e Itens)
		ModItem.registerModItems();
		ModEntityTypes.registerModEntityTypes();
		ModEntityTypes.registerAttributes();
		ModBlock.registerModBlocks();

		// Registro dos Pacotes de Rede (Cadeado)
		PayloadTypeRegistry.playC2S().register(CadeadoUnlockPayload.TYPE, CadeadoUnlockPayload.CODEC);

		ServerPlayNetworking.registerGlobalReceiver(CadeadoUnlockPayload.TYPE, (payload, context) -> {
			context.server().execute(() -> {
				Level level = context.player().level();
				BlockPos posCadeado = payload.pos();
				BlockState state = level.getBlockState(posCadeado);

				// Toca o som metálico de corrente a quebrar na posição do cadeado para todos os jogadores próximos
				level.playSound(null, posCadeado, SoundEvents.CHAIN_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);

				if (state.getBlock() instanceof Cadeado) {
					Direction facing = state.getValue(Cadeado.FACING);

					BlockPos posSuporte = posCadeado.relative(facing.getOpposite());
					BlockPos posCorrenteEsquerda = posSuporte.relative(facing.getClockWise());
					BlockPos posCorrenteDireita  = posSuporte.relative(facing.getCounterClockWise());

					// Destrói os 4 blocos simultaneamente
					level.destroyBlock(posCadeado, false);
					level.destroyBlock(posSuporte, false);
					level.destroyBlock(posCorrenteEsquerda, false);
					level.destroyBlock(posCorrenteDireita, false);
				} else {
					level.destroyBlock(posCadeado, false);
				}
			});
		});
	}
}