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
import net.sammmmy1628.blastfromthepast.api.animation.AdvancedKeyframeAnimations;
import net.sammmmy1628.blastfromthepast.entity.animation.BabyBurrelAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.BurrelEntity;

public class BabyBurrelModel extends HierarchicalModel<BurrelEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("baby_burrel"), "main");

	public final ModelPart root;
	public final ModelPart googoogaagaa;
	public final ModelPart body;
	public final ModelPart left_arm;
	public final ModelPart right_arm;
	public final ModelPart left_ear;
	public final ModelPart right_ear;
	public final ModelPart tail;
	public final ModelPart right_foot;
	public final ModelPart left_foot;

	public BabyBurrelModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.googoogaagaa = this.root.getChild("googoogaagaa");
		this.body = this.googoogaagaa.getChild("body");
		this.left_arm = this.body.getChild("left_arm");
		this.right_arm = this.body.getChild("right_arm");
		this.left_ear = this.body.getChild("left_ear");
		this.right_ear = this.body.getChild("right_ear");
		this.tail = this.body.getChild("tail");
		this.right_foot = this.googoogaagaa.getChild("right_foot");
		this.left_foot = this.googoogaagaa.getChild("left_foot");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition googoogaagaa = root.addOrReplaceChild("googoogaagaa", CubeListBuilder.create(), PartPose.offset(0.0F, -3.75F, 0.0F));

		PartDefinition body = googoogaagaa.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -3.0F, -2.5F, 5.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(10, 19).addBox(-1.0F, -1.0F, -4.5F, 2.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(8, 16).addBox(-1.0F, -2.0F, -4.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(14, 16).addBox(-1.0F, -3.0F, -4.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		body.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(20, 8).mirror().addBox(0.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.5F, -1.25F, -0.5F, 0.0F, -0.9119F, 0.0F));

		body.addOrReplaceChild("body_r2", CubeListBuilder.create().texOffs(20, 8).addBox(-2.0F, -1.5F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -1.25F, -0.5F, 0.0F, 0.9119F, 0.0F));

		PartDefinition left_arm = body.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(-2.0F, -0.35F, -1.95F));

		left_arm.addOrReplaceChild("left_arm_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.025F, -0.5F, -1.7628F, 1.4923F, -1.5708F));

		PartDefinition right_arm = body.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(2.0F, -0.35F, -1.95F));

		right_arm.addOrReplaceChild("right_arm_r1", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.0F, 0.0F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, -0.025F, -0.5F, -1.7628F, -1.4923F, 1.5708F));

		body.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(7, 11).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 3).addBox(-1.0F, -4.0F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, -3.0F, 0.0F));

		body.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(7, 11).mirror().addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(0, 3).mirror().addBox(-1.0F, -4.0F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.5F, -3.0F, 0.0F));

		body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(20, 9).addBox(-1.0F, -4.0F, 1.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(10, 11).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.0F, 2.5F));

		PartDefinition right_foot = googoogaagaa.addOrReplaceChild("right_foot", CubeListBuilder.create(), PartPose.offset(1.25F, 2.75F, -1.0F));

		right_foot.addOrReplaceChild("right_foot_r1", CubeListBuilder.create().texOffs(15, 0).mirror().addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -0.5672F, 0.0F));

		PartDefinition left_foot = googoogaagaa.addOrReplaceChild("left_foot", CubeListBuilder.create(), PartPose.offset(-1.25F, 2.75F, -1.0F));

		left_foot.addOrReplaceChild("left_foot_r1", CubeListBuilder.create().texOffs(15, 0).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.5672F, 0.0F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(BurrelEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		AdvancedKeyframeAnimations.animate(this, entity.idleAnimationState, BabyBurrelAnimation.IDLE, ageInTicks);
		AdvancedKeyframeAnimations.animate(this, entity.eatAnimationState, BabyBurrelAnimation.EAT, ageInTicks);
		AdvancedKeyframeAnimations.animateWalk(this, entity.walkAnimationState, BabyBurrelAnimation.WALK, ageInTicks, limbSwing, limbSwingAmount, 1.0F, 1.0F);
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