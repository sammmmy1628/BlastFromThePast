package net.sammmmy1628.blastfromthepast.entity.model;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.api.util.ClientUtil;
import net.sammmmy1628.blastfromthepast.entity.animation.MothroraAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.MothroraEntity;

public class MothroraModel extends HierarchicalModel<MothroraEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("mothrora"), "main");

	public final ModelPart root;
	public final ModelPart body;
	public final ModelPart abdomen;
	public final ModelPart head;
	public final ModelPart right_antennae;
	public final ModelPart left_antennae;
	public final ModelPart left_front_leg;
	public final ModelPart right_front_leg;
	public final ModelPart left_middle_leg;
	public final ModelPart right_middle_leg;
	public final ModelPart left_back_leg;
	public final ModelPart right_back_leg;
	public final ModelPart right_front_wing;
	public final ModelPart left_front_wing;
	public final ModelPart right_back_wing;
	public final ModelPart left_back_wing;

	public MothroraModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.body = this.root.getChild("body");
		this.abdomen = this.body.getChild("abdomen");
		this.head = this.body.getChild("head");
		this.right_antennae = this.head.getChild("right_antennae");
		this.left_antennae = this.head.getChild("left_antennae");
		this.left_front_leg = this.body.getChild("left_front_leg");
		this.right_front_leg = this.body.getChild("right_front_leg");
		this.left_middle_leg = this.body.getChild("left_middle_leg");
		this.right_middle_leg = this.body.getChild("right_middle_leg");
		this.left_back_leg = this.body.getChild("left_back_leg");
		this.right_back_leg = this.body.getChild("right_back_leg");
		this.right_front_wing = this.body.getChild("right_front_wing");
		this.left_front_wing = this.body.getChild("left_front_wing");
		this.right_back_wing = this.body.getChild("right_back_wing");
		this.left_back_wing = this.body.getChild("left_back_wing");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 13).addBox(-2.0F, -2.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, -2.25F));

		body.addOrReplaceChild("abdomen", CubeListBuilder.create().texOffs(16, 13).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.5F, 2.0F));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 21).addBox(-1.5F, -1.0F, -2.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -2.0F));

		head.addOrReplaceChild("right_antennae", CubeListBuilder.create().texOffs(10, 21).addBox(0.0F, -3.0F, -1.5F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, -1.0F, -1.5F));

		head.addOrReplaceChild("left_antennae", CubeListBuilder.create().texOffs(10, 21).mirror().addBox(0.0F, -3.0F, -1.5F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.5F, -1.0F, -1.5F));

		body.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(14, 21).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 2.0F, -1.0F));

		body.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(14, 21).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.0F, 2.0F, -1.0F));

		body.addOrReplaceChild("left_middle_leg", CubeListBuilder.create().texOffs(14, 21).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 2.0F, 0.25F));

		body.addOrReplaceChild("right_middle_leg", CubeListBuilder.create().texOffs(14, 21).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.0F, 2.0F, 0.25F));

		body.addOrReplaceChild("left_back_leg", CubeListBuilder.create().texOffs(14, 21).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, 2.0F, 1.5F));

		body.addOrReplaceChild("right_back_leg", CubeListBuilder.create().texOffs(14, 21).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.0F, 2.0F, 1.5F));

		body.addOrReplaceChild("right_front_wing", CubeListBuilder.create().texOffs(0, 0).addBox(-13.0F, 0.0F, -2.0F, 13.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.0F, -2.0F, -1.0F));

		body.addOrReplaceChild("left_front_wing", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(0.0F, 0.0F, -2.0F, 13.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.0F, -2.0F, -1.0F));

		body.addOrReplaceChild("right_back_wing", CubeListBuilder.create().texOffs(0, 7).addBox(-10.0F, 0.0F, -1.0F, 10.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -1.5F, 1.0F, 0.0F, 0.3927F, 0.0F));

		body.addOrReplaceChild("left_back_wing", CubeListBuilder.create().texOffs(0, 7).mirror().addBox(0.0F, 0.0F, -1.0F, 10.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.0F, -1.5F, 1.0F, 0.0F, -0.3927F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(MothroraEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		ClientUtil.animateHead(this.root, netHeadYaw, headPitch);
		this.animate(entity.flyAnimationState, MothroraAnimation.FLY, ageInTicks);
	}

	@Override
	public ModelPart root()
	{
		return this.root;
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha)
	{
		root.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}