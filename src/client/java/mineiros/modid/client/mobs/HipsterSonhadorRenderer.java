package mineiros.modid.client.mobs;

import mineiros.modid.entity.HipsterSonhador;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class HipsterSonhadorRenderer extends MobRenderer<HipsterSonhador, LivingEntityRenderState, HispterSonhador<LivingEntityRenderState>> {

    public HipsterSonhadorRenderer(EntityRendererProvider.Context context) {
        super(context, new HispterSonhador<>(context.bakeLayer(HispterSonhador.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public void extractRenderState(HipsterSonhador entity, LivingEntityRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return Identifier.fromNamespaceAndPath("mineiros-que-craftam", "textures/entity/texture_hipster_sonhador.png");
    }
}


