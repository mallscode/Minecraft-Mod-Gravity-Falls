package mineiros.modid.client.mobs;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.resources.Identifier;

public class OlhoVoadorModel<T extends EntityRenderState> extends EntityModel<T> {

    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            Identifier.fromNamespaceAndPath("mineiros-que-craftam", "zoi_voador"), "main"
    );

    private final ModelPart Body;
    private final ModelPart Eye;
    private final ModelPart Wings;
    private final ModelPart WingL;
    private final ModelPart bone1;
    private final ModelPart bone2;
    private final ModelPart bone3;
    private final ModelPart WingR;
    private final ModelPart bone4;
    private final ModelPart bone5;
    private final ModelPart bone6;

    public OlhoVoadorModel(ModelPart root) {
        super(root);
        this.Body = root.getChild("Body");
        this.Eye = this.Body.getChild("Eye");
        this.Wings = this.Body.getChild("Wings");
        this.WingL = this.Wings.getChild("WingL");
        this.bone1 = this.WingL.getChild("bone1");
        this.bone2 = this.WingL.getChild("bone2");
        this.bone3 = this.WingL.getChild("bone3");
        this.WingR = this.Wings.getChild("WingR");
        this.bone4 = this.WingR.getChild("bone4");
        this.bone5 = this.WingR.getChild("bone5");
        this.bone6 = this.WingR.getChild("bone6");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create(), PartPose.offset(0.0F, 18.0F, 0.0F));

        PartDefinition Eye = Body.addOrReplaceChild("Eye", CubeListBuilder.create().texOffs(1, 39).addBox(-2.0F, -13.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.2F)), PartPose.offset(0.0F, 4.0F, 0.0F));

        PartDefinition Wings = Body.addOrReplaceChild("Wings", CubeListBuilder.create(), PartPose.offset(0.0F, -4.0F, 0.0F));

        PartDefinition WingL = Wings.addOrReplaceChild("WingL", CubeListBuilder.create(), PartPose.offsetAndRotation(2.0F, -3.95F, -0.5F, 0.0F, 0.0F, 1.5708F));

        PartDefinition bone1 = WingL.addOrReplaceChild("bone1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.15F, -1.9732F, 0.5F, 0.0F, 0.0F, -0.7854F));

        PartDefinition memb1_r1 = bone1.addOrReplaceChild("memb1_r1", CubeListBuilder.create().texOffs(23, 26).addBox(1.0F, -4.8F, -1.0F, 6.0F, 4.8F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4786F, 5.6404F, 1.0F, 0.0F, 0.0F, -0.7854F));

        PartDefinition artt1_r1 = bone1.addOrReplaceChild("artt1_r1", CubeListBuilder.create().texOffs(10, 1).addBox(0.5F, -9.9F, 1.5F, 1.0F, 4.8F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-6.6632F, 3.4812F, -2.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition bone2 = WingL.addOrReplaceChild("bone2", CubeListBuilder.create().texOffs(24, 20).addBox(-2.4F, -1.05F, 0.0F, 5.0F, 4.8F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(31, 9).addBox(-3.1F, -1.85F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.5203F, -5.4094F, 0.5F, 0.0F, 0.0F, -0.7854F));

        PartDefinition bone3 = WingL.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(5.3F, -7.15F, 0.5F, 0.0F, 0.0F, -0.7854F));

        PartDefinition memb3_r1 = bone3.addOrReplaceChild("memb3_r1", CubeListBuilder.create().texOffs(23, 14).addBox(1.5F, -9.9F, 1.8F, 7.0F, 4.8F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-9.2277F, 2.8638F, -1.8F, 0.0F, 0.0F, 0.7854F));

        PartDefinition artt3_r1 = bone3.addOrReplaceChild("artt3_r1", CubeListBuilder.create().texOffs(17, 9).addBox(0.9F, -10.9F, 1.5F, 5.4F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-9.5106F, 3.7123F, -2.0F, 0.0F, 0.0F, 0.7854F));

        PartDefinition WingR = Wings.addOrReplaceChild("WingR", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.5F, -4.0F, -0.5F, -3.1416F, 0.0F, 1.5708F));

        PartDefinition bone4 = WingR.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(1.8F, 11.3137F, 8.1206F, 2.0462F, 0.7268F, 1.9003F));

        PartDefinition artt4_r1 = bone4.addOrReplaceChild("artt4_r1", CubeListBuilder.create().texOffs(47, 1).addBox(0.5F, -9.9F, 1.5F, 1.0F, 4.8F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(3.3589F, -12.7498F, -0.239F, -3.1416F, -1.2217F, 2.3562F));

        PartDefinition memb4_r1 = bone4.addOrReplaceChild("memb4_r1", CubeListBuilder.create().texOffs(1, 25).addBox(2.0F, -4.8F, -1.0F, 5.0F, 5.8F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8897F, -14.3552F, -1.914F, -3.1416F, -1.2217F, 2.3562F));

        PartDefinition bone5 = WingR.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(1.8F, 11.3137F, 8.1206F, 2.0462F, 0.7268F, 1.9003F));

        PartDefinition artt5_r1 = bone5.addOrReplaceChild("artt5_r1", CubeListBuilder.create().texOffs(31, 5).addBox(-5.0F, -2.0F, -1.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-7.9779F, -18.1669F, 3.9705F, 2.0462F, -0.7268F, -2.6857F));

        PartDefinition memb5_r1 = bone5.addOrReplaceChild("memb5_r1", CubeListBuilder.create().texOffs(1, 20).addBox(2.0F, -4.8F, -1.0F, 5.0F, 4.8F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8984F, -13.3464F, 2.0054F, 2.0462F, -0.7268F, -2.6857F));

        PartDefinition bone6 = WingR.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offsetAndRotation(1.8F, 11.3137F, 8.1206F, 2.0462F, 0.7268F, 1.9003F));

        PartDefinition artt6_r1 = bone6.addOrReplaceChild("artt6_r1", CubeListBuilder.create().texOffs(17, 5).addBox(0.9F, -10.9F, 1.5F, 5.4F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3669F, -14.0005F, 3.1624F, -3.1416F, -1.2217F, 2.3562F));

        PartDefinition memb6_r1 = bone6.addOrReplaceChild("memb6_r1", CubeListBuilder.create().texOffs(1, 14).addBox(1.5F, -9.9F, 1.8F, 7.0F, 4.8F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2349F, -14.53F, 2.7182F, -3.1416F, -1.2217F, 2.3562F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void setupAnim(T state) {
        super.setupAnim(state);
    }
}