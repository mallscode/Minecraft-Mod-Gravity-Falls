package mineiros.modid.client;

import mineiros.modid.blocks.Cadeado;
import mineiros.modid.client.gui.CadeadoScreen;
import mineiros.modid.client.mobs.*;
import mineiros.modid.client.sound.BillBossMusic;
import mineiros.modid.init.ModBlock;
import mineiros.modid.init.ModEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.Minecraft;

public class MineirosQueCraftamClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		// 1. Registo dos Modelos 3D (Camadas Geométricas) do Bill Cipher
		EntityModelLayerRegistry.registerModelLayer(BillCypherModel.LAYER_LOCATION, BillCypherModel::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(BillCypherAngryModel.LAYER_LOCATION, BillCypherAngryModel::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(BillCypherRageModel.LAYER_LOCATION, BillCypherRageModel::createBodyLayer);

		// Registo de outros mobs (como o Hipster Sonhador, se aplicável)
		EntityModelLayerRegistry.registerModelLayer(HispterSonhador.LAYER_LOCATION, HispterSonhador::createBodyLayer);

		// 2. Conexão do Renderer ao Tipo de Entidade
		EntityRendererRegistry.register(ModEntityTypes.BILL_CYPHER, BillCypherRenderer::new);
		EntityRendererRegistry.register(ModEntityTypes.HIPSTER_SONHADOR, HipsterSonhadorRenderer::new);
		Cadeado.openScreenAction = pos -> Minecraft.getInstance().setScreen(new CadeadoScreen(pos));
		EntityModelLayerRegistry.registerModelLayer(OlhoVoadorModel.LAYER_LOCATION, OlhoVoadorModel::createBodyLayer);
		EntityRendererRegistry.register(ModEntityTypes.OLHO_VOADOR, OlhoVoadorRenderer::new);
		BillBossMusic.registrar();
	}
	}
