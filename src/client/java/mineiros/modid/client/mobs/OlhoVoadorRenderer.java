package mineiros.modid.client.mobs;

import mineiros.modid.MineirosQueCraftam;
import mineiros.modid.entity.OlhoVoadorEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class OlhoVoadorRenderer extends MobRenderer<OlhoVoadorEntity, LivingEntityRenderState, OlhoVoadorModel<LivingEntityRenderState>> {

    // Aponta para a textura dentro de: assets/mineiros-que-craftam/textures/entity/texture_olho_voador.png
    private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath(
            MineirosQueCraftam.MOD_ID,
            "textures/entity/texture_olho_voador.png"
    );

    public OlhoVoadorRenderer(EntityRendererProvider.Context context) {
        super(context, new OlhoVoadorModel<>(context.bakeLayer(OlhoVoadorModel.LAYER_LOCATION)), 0.5F); // 0.5F é o tamanho da sombra no chão
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }
}