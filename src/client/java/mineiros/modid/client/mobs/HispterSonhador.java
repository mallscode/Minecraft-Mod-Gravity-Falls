package mineiros.modid.client.mobs;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public class HispterSonhador<T extends LivingEntityRenderState> extends EntityModel<T> {
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			Identifier.fromNamespaceAndPath("mineiros-que-craftam", "hispter_sonhador"), "main"
	);

	private final ModelPart root;
	private final ModelPart body;
	private final ModelPart tudo;
	private final ModelPart corpo;
	private final ModelPart head_1;
	private final ModelPart chapeu;
	private final ModelPart bracos;
	private final ModelPart bracos2;
	private final ModelPart pernas1;
	private final ModelPart pernas2;
	private final ModelPart bb_main;

	public HispterSonhador(ModelPart root) {
		super(root);
		this.root = root;
		this.body = root.getChild("body");
		this.tudo = this.body.getChild("tudo");
		this.corpo = this.tudo.getChild("corpo");
		this.head_1 = this.tudo.getChild("head_1");
		this.chapeu = this.tudo.getChild("chapeu");
		this.bracos = this.tudo.getChild("bracos");
		this.bracos2 = this.tudo.getChild("bracos2");
		this.pernas1 = this.tudo.getChild("pernas1");
		this.pernas2 = this.tudo.getChild("pernas2");
		this.bb_main = root.getChild("bb_main");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition tudo = body.addOrReplaceChild("tudo", CubeListBuilder.create(), PartPose.offset(0.0F, -2.0F, 0.0F));

		PartDefinition corpo = tudo.addOrReplaceChild("corpo", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		corpo.addOrReplaceChild("corpo_r1", CubeListBuilder.create().texOffs(0, 1).addBox(-1.0F, -6.0F, -3.0F, 2.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, 1.0F, 0.0F, 0.0F, -0.1745F));

		PartDefinition head_1 = tudo.addOrReplaceChild("head_1", CubeListBuilder.create().texOffs(12, 0).addBox(-2.0F, -3.0F, -1.5F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -13.0F, 0.5F, 0.0F, 0.0F, -0.3927F));

		head_1.addOrReplaceChild("chapeutuff2_r1", CubeListBuilder.create().texOffs(15, 8).addBox(-2.0F, -2.0F, -1.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, -0.5F, 0.0F, 0.0F, 0.2618F));

		head_1.addOrReplaceChild("chapeutuff_r1", CubeListBuilder.create().texOffs(0, 16).addBox(-3.0F, -1.0F, -2.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0F, -0.5F, 0.0F, 0.0F, 0.1309F));

		tudo.addOrReplaceChild("chapeu", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition bracos = tudo.addOrReplaceChild("bracos", CubeListBuilder.create(), PartPose.offset(0.25F, -13.0F, 3.0F));

		bracos.addOrReplaceChild("braço2_r1", CubeListBuilder.create().texOffs(5, 24).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 1.75F, 1.0F, 0.48F, 0.0F, 0.0F));

		bracos.addOrReplaceChild("braço1_r1", CubeListBuilder.create().texOffs(5, 24).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 6.25F, 2.0F, -0.1745F, 0.0F, 0.0F));

		PartDefinition bracos2 = tudo.addOrReplaceChild("bracos2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.25F, -12.75F, -2.0F, 3.1416F, 0.0F, 3.1416F));

		bracos2.addOrReplaceChild("braço2_r2", CubeListBuilder.create().texOffs(5, 24).addBox(0.0F, -2.0F, -1.0F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5F, 1.0F, 0.48F, 0.0F, 0.0F));

		bracos2.addOrReplaceChild("braço1_r2", CubeListBuilder.create().texOffs(5, 24).addBox(0.0F, -2.0F, -1.0F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0F, 2.0F, -0.1745F, 0.0F, 0.0F));

		tudo.addOrReplaceChild("pernas1", CubeListBuilder.create().texOffs(12, 22).addBox(-1.0F, 0.0F, 0.5F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 0.5F));

		tudo.addOrReplaceChild("pernas2", CubeListBuilder.create().texOffs(12, 22).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, -1.0F));

		partdefinition.addOrReplaceChild("bb_main", CubeListBuilder.create().texOffs(12, 27).addBox(-1.0F, -8.0F, -0.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}



	@Override
	public void setupAnim(T state) {
		super.setupAnim(state);

		// 1. Restaura a pose base original exportada do Blockbench
		this.root.getAllParts().forEach(ModelPart::resetPose);

		// 2. Rotaciona a raiz em 90 graus para alinhar a frente do modelo com o vetor de movimento do Minecraft
		this.tudo.yRot = -(float) Math.PI / 2.0F;

		// 3. Rotação da cabeça (visão)
		this.head_1.yRot += state.yRot * ((float) Math.PI / 180F);
		this.head_1.zRot += state.xRot * ((float) Math.PI / 180F);

		// 4. Animação de caminhada no eixo Z (frente/trás do modelo)
		float walkPos = state.walkAnimationPos;
		float walkSpeed = state.walkAnimationSpeed;
		float swing = Mth.cos(walkPos * 0.6662F) * 1F * walkSpeed;
		float swing2 = Mth.cos(walkPos * 0.6662F) * 0.7F * walkSpeed;

		// Pernas alternadas
		this.pernas1.zRot += swing;
		this.pernas2.zRot -= swing;

		// Braços alternados somados às rotações base existentes
		this.bracos.zRot -= swing2;
		this.bracos2.zRot += swing2;
	}
}