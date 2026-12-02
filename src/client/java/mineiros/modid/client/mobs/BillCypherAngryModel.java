package mineiros.modid.client.mobs;

import mineiros.modid.MineirosQueCraftam;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.Identifier;

public class BillCypherAngryModel<T extends BillCypherRenderState> extends EntityModel<T> {

	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
			Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "bill_cypher_angry"), "main"
	);

	private final ModelPart bone;
	private final ModelPart chapeu;
	private final ModelPart bracos;
	private final ModelPart pernas;

	public BillCypherAngryModel(ModelPart root) {
		super(root);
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
	public void setupAnim(T state) {
		super.setupAnim(state);
	}
}