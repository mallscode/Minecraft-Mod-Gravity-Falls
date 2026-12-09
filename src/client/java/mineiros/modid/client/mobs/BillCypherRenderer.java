package mineiros.modid.client.mobs;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import mineiros.modid.MineirosQueCraftam;
import mineiros.modid.entity.BillCypher;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class BillCypherRenderer extends MobRenderer<BillCypher, BillCypherRenderState, BillCypherModel<BillCypherRenderState>> {

    private static final Identifier NORMAL_TEXTURE = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "textures/entity/texture_bill_cypher.png");
    private static final Identifier ANGRY_TEXTURE = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "textures/entity/texture_bill_cypher_angry.png");
    private static final Identifier RAGE_TEXTURE = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "textures/entity/texture_bill_cypher_rage.png");

    private final BillCypherAngryModel<BillCypherRenderState> angryModel;
    private final BillCypherRageModel<BillCypherRenderState> rageModel;

    public BillCypherRenderer(EntityRendererProvider.Context context) {
        super(context, new BillCypherModel<>(context.bakeLayer(BillCypherModel.LAYER_LOCATION)), 0.4F);
        this.angryModel = new BillCypherAngryModel<>(context.bakeLayer(BillCypherAngryModel.LAYER_LOCATION));
        this.rageModel = new BillCypherRageModel<>(context.bakeLayer(BillCypherRageModel.LAYER_LOCATION));
    }

    @Override
    public BillCypherRenderState createRenderState() {
        return new BillCypherRenderState();
    }

    @Override
    public void extractRenderState(BillCypher entity, BillCypherRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.isAngry = entity.isAngry();
        state.isCritical = entity.isCritical();
    }

    @Override
    protected void setupRotations(BillCypherRenderState state, PoseStack poseStack, float bodyRot, float scale) {
        super.setupRotations(state, poseStack, bodyRot, scale);

        if (state.isAngry || state.isCritical) {
            poseStack.mulPose(Axis.YP.rotationDegrees(90.0F));
        }
    }

    @Override
    public Identifier getTextureLocation(BillCypherRenderState state) {
        if (state.isCritical) {
            return RAGE_TEXTURE;
        }
        if (state.isAngry) {
            return ANGRY_TEXTURE;
        }
        return NORMAL_TEXTURE;
    }
}