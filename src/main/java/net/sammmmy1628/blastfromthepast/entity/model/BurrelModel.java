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
import net.sammmmy1628.blastfromthepast.api.util.ClientUtil;
import net.sammmmy1628.blastfromthepast.entity.animation.BurrelAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.BurrelEntity;

public class BurrelModel extends HierarchicalModel<BurrelEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("burrel"), "main");

	public final ModelPart root;
	public final ModelPart burrel;
	public final ModelPart body;
	public final ModelPart head;
	public final ModelPart right_ear;
	public final ModelPart left_ear;
	public final ModelPart jaw;
	public final ModelPart right_arm;
	public final ModelPart left_arm;
	public final ModelPart tail;
	public final ModelPart left_leg;
	public final ModelPart left_foot;
	public final ModelPart right_leg;
	public final ModelPart right_foot;

	public BurrelModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.burrel = this.root.getChild("burrel");
		this.body = this.burrel.getChild("body");
		this.head = this.body.getChild("head");
		this.right_ear = this.head.getChild("right_ear");
		this.left_ear = this.head.getChild("left_ear");
		this.jaw = this.head.getChild("jaw");
		this.right_arm = this.body.getChild("right_arm");
		this.left_arm = this.body.getChild("left_arm");
		this.tail = this.body.getChild("tail");
		this.left_leg = this.burrel.getChild("left_leg");
		this.left_foot = this.left_leg.getChild("left_foot");
		this.right_leg = this.burrel.getChild("right_leg");
		this.right_foot = this.right_leg.getChild("right_foot");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition burrel = root.addOrReplaceChild("burrel", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition body = burrel.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -3.0F, -4.0F, 5.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, 1.5F));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(18, 10).addBox(-3.0F, -3.0F, -4.0F, 6.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(28, 26).addBox(-1.5F, -1.0F, -8.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(34, 3).addBox(-1.5F, -2.0F, -8.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(34, 5).addBox(-1.0F, 0.0F, -8.015F, 2.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, -4.0F));

		head.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(34, 0).mirror().addBox(-4.0F, -1.5F, 0.0F, 4.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.0F, -0.5F, -3.0F, 0.0F, 0.6981F, 0.0F));

		head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(34, 0).addBox(0.0F, -1.5F, 0.0F, 4.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -0.5F, -3.0F, 0.0F, -0.6981F, 0.0F));

		head.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(32, 31).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(26, 31).addBox(0.0F, -5.0F, -1.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, -3.0F, -1.0F));

		head.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(32, 31).mirror().addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(26, 31).mirror().addBox(0.0F, -5.0F, -1.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.5F, -3.0F, -1.0F));

		head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(12, 29).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -4.0F));

		body.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(12, 26).addBox(-5.0F, 0.0F, -1.5F, 5.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, 1.0F, -3.5F));

		body.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(12, 26).mirror().addBox(0.0F, 0.0F, -1.5F, 5.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.5F, 1.0F, -3.5F));

		body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(22, 0).addBox(-1.5F, -8.5F, 1.0F, 3.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(18, 18).addBox(-1.5F, -1.5F, -1.0F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 10).addBox(-1.5F, -8.5F, 4.0F, 3.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.5F, 2.0F));

		PartDefinition left_leg = burrel.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 23).mirror().addBox(0.0F, -1.0F, -2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(1.5F, -4.0F, 2.5F));

		left_leg.addOrReplaceChild("left_foot", CubeListBuilder.create().texOffs(-2, 31).mirror().addBox(-1.5F, 0.0F, -6.0F, 3.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.0F, 3.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition right_leg = burrel.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 23).addBox(-2.0F, -1.0F, -2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, -4.0F, 2.5F));

		right_leg.addOrReplaceChild("right_foot", CubeListBuilder.create().texOffs(-2, 31).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 3.0F, 2.0F, 0.1745F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(BurrelEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		ClientUtil.animateHead(this.head, netHeadYaw, headPitch);
		AdvancedKeyframeAnimations.animate(this, entity.idleAnimationState, BurrelAnimation.IDLE, ageInTicks);
		AdvancedKeyframeAnimations.animate(this, entity.eatAnimationState, BurrelAnimation.EAT, ageInTicks);
		AdvancedKeyframeAnimations.animate(this, entity.sleepAnimationState, BurrelAnimation.SLEEP, ageInTicks);
		AdvancedKeyframeAnimations.animate(this, entity.danceAnimationState, BurrelAnimation.DANCE, ageInTicks);
		
		AdvancedKeyframeAnimations.animateWalk(this, entity.walkAnimationState, BurrelAnimation.WALK, ageInTicks, limbSwing, limbSwingAmount, 2.5F, 2.5F);
		//overlayed animation;
		this.animate(entity.lookAnimationState, BurrelAnimation.LOOK, ageInTicks);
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