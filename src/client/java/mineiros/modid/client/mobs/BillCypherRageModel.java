// Made with Blockbench 5.2.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class BillCypher<T extends BillCypher> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "billcypher"), "main");
	private final ModelPart bone;
	private final ModelPart chapeu;
	private final ModelPart bracos;
	private final ModelPart pernas;

	public BillCypher(ModelPart root) {
		this.bone = root.getChild("bone");
		this.chapeu = root.getChild("chapeu");
		this.bracos = root.getChild("bracos");
		this.pernas = root.getChild("pernas");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition bone = partdefinition.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(24, 30).addBox(0.0F, -1.0F, 2.0F, 1.0F, 2.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(30, 1).addBox(0.0F, -3.0F, 3.0F, 1.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(2, 54).addBox(0.0F, -5.0F, 4.0F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(38, 54).addBox(0.0F, -7.0F, 5.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(54, 19).addBox(0.0F, -9.0F, 6.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(56, 13).addBox(0.0F, -11.0F, 7.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 18.0F, -8.0F));

		PartDefinition chapeu = partdefinition.addOrReplaceChild("chapeu", CubeListBuilder.create().texOffs(1, 0).addBox(0.0F, -23.0F, -1.0F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 17).addBox(0.0F, -18.0F, -5.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition bracos = partdefinition.addOrReplaceChild("bracos", CubeListBuilder.create().texOffs(11, 6).addBox(0.0F, -12.0F, 3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(15, 12).addBox(0.0F, -12.0F, -7.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(5, 37).addBox(0.0F, -15.0F, 6.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(10, 36).addBox(0.0F, -15.0F, -7.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition pernas = partdefinition.addOrReplaceChild("pernas", CubeListBuilder.create().texOffs(28, 22).addBox(0.0F, -5.0F, 2.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(33, 22).addBox(0.0F, -5.0F, -3.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(BillCypher entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		bone.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		chapeu.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		bracos.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		pernas.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}