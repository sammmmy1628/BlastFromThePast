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
import net.sammmmy1628.blastfromthepast.entity.animation.PsychoBearAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.PsychoBearEntity;

public class PsychoBearModel extends HierarchicalModel<PsychoBearEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("psycho_bear"), "main");

	public final ModelPart root;
	public final ModelPart psycho_bear;
	public final ModelPart body_arms;
	public final ModelPart body;
	public final ModelPart head;
	public final ModelPart booger_bubble;
	public final ModelPart jaw;
	public final ModelPart drool_one;
	public final ModelPart drool_three;
	public final ModelPart drool_two;
	public final ModelPart four;
	public final ModelPart tongue;
	public final ModelPart tail;
	public final ModelPart left_arm;
	public final ModelPart right_arm;
	public final ModelPart right_leg;
	public final ModelPart left_leg;

	public PsychoBearModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.psycho_bear = this.root.getChild("psycho_bear");
		this.body_arms = this.psycho_bear.getChild("body_arms");
		this.body = this.body_arms.getChild("body");
		this.head = this.body.getChild("head");
		this.booger_bubble = this.head.getChild("booger_bubble");
		this.jaw = this.head.getChild("jaw");
		this.drool_one = this.jaw.getChild("drool_one");
		this.drool_three = this.jaw.getChild("drool_three");
		this.drool_two = this.jaw.getChild("drool_two");
		this.four = this.jaw.getChild("four");
		this.tongue = this.jaw.getChild("tongue");
		this.tail = this.body.getChild("tail");
		this.left_arm = this.body_arms.getChild("left_arm");
		this.right_arm = this.body_arms.getChild("right_arm");
		this.right_leg = this.psycho_bear.getChild("right_leg");
		this.left_leg = this.psycho_bear.getChild("left_leg");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition psycho_bear = root.addOrReplaceChild("psycho_bear", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition body_arms = psycho_bear.addOrReplaceChild("body_arms", CubeListBuilder.create(), PartPose.offset(0.0F, -11.0F, 10.0F));

		PartDefinition body = body_arms.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-9.5F, -25.0F, -15.0F, 19.0F, 27.0F, 22.0F, new CubeDeformation(0.0F))
		.texOffs(46, 86).addBox(0.0F, -30.0F, -13.0F, 0.0F, 5.0F, 17.0F, new CubeDeformation(0.0F))
		.texOffs(0, 49).addBox(-9.5F, -25.0F, 7.0F, 19.0F, 27.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(82, 0).addBox(-7.0F, -13.0F, 7.0F, 14.0F, 15.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, -16.0F));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(80, 107).addBox(-3.5F, -1.0F, -14.0F, 7.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(106, 107).addBox(-3.5F, 3.0F, -14.0F, 7.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(82, 27).addBox(-6.5F, -5.0F, -8.0F, 13.0F, 10.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(44, 108).mirror().addBox(4.0F, -8.0F, -6.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(44, 108).addBox(-6.0F, -8.0F, -6.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(56, 108).addBox(-5.0F, -10.0F, -5.0F, 0.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(56, 108).mirror().addBox(5.0F, -10.0F, -5.0F, 0.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, -15.0F, -15.0F));

		head.addOrReplaceChild("booger_bubble", CubeListBuilder.create().texOffs(100, 109).addBox(0.0F, -2.0F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 0.5F, -14.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 106).addBox(-4.0F, -3.0F, -6.0F, 8.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(98, 60).addBox(-4.0F, 0.0F, -7.0F, 8.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 3.0F, -8.0F));

		jaw.addOrReplaceChild("drool_one", CubeListBuilder.create().texOffs(121, 61).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 2.0F, -6.5F));

		jaw.addOrReplaceChild("drool_three", CubeListBuilder.create().texOffs(121, 61).addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(4.0F, 2.0F, -1.5F));

		jaw.addOrReplaceChild("drool_two", CubeListBuilder.create().texOffs(121, 61).mirror().addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-4.0F, 2.0F, -4.5F));

		jaw.addOrReplaceChild("four", CubeListBuilder.create().texOffs(121, 61).mirror().addBox(0.0F, 0.0F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-4.0F, 2.0F, -0.5F));

		jaw.addOrReplaceChild("tongue", CubeListBuilder.create().texOffs(98, 80).addBox(-1.5F, 0.0F, -6.0F, 3.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(98, 45).addBox(-3.5F, -3.0F, 0.0F, 7.0F, 6.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -11.0F, 19.0F));

		body_arms.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 83).addBox(-4.0F, 2.0F, -3.0F, 9.0F, 9.0F, 14.0F, new CubeDeformation(0.4F))
		.texOffs(98, 69).addBox(0.0F, -1.05F, -3.0F, 5.0F, 3.0F, 8.0F, new CubeDeformation(0.0F))
		.texOffs(52, 49).addBox(-4.0F, 2.0F, -3.0F, 9.0F, 23.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(28, 106).addBox(-8.0F, 18.0F, -3.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(28, 106).addBox(-8.0F, 18.0F, 2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(28, 106).addBox(-8.0F, 18.0F, 7.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(9.5F, -14.0F, -26.0F));

		body_arms.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(0, 83).mirror().addBox(-5.0F, 2.0F, -3.0F, 9.0F, 9.0F, 14.0F, new CubeDeformation(0.4F)).mirror(false)
		.texOffs(98, 69).mirror().addBox(-5.0F, -1.05F, -3.0F, 5.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(52, 49).mirror().addBox(-5.0F, 2.0F, -3.0F, 9.0F, 23.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(28, 106).mirror().addBox(4.0F, 18.0F, -3.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(28, 106).mirror().addBox(4.0F, 18.0F, 2.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(28, 106).mirror().addBox(4.0F, 18.0F, 7.0F, 4.0F, 7.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-9.5F, -14.0F, -26.0F));

		psycho_bear.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(80, 86).mirror().addBox(-3.0F, 0.0F, -5.0F, 7.0F, 11.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(104, 91).mirror().addBox(-3.0F, 9.0F, -8.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(104, 91).mirror().addBox(2.0F, 9.0F, -8.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(104, 91).mirror().addBox(-0.5F, 9.0F, -8.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-5.0F, -11.0F, 10.0F));

		psycho_bear.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(80, 86).addBox(-4.0F, 0.0F, -5.0F, 7.0F, 11.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(104, 91).addBox(1.0F, 9.0F, -8.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(104, 91).addBox(-4.0F, 9.0F, -8.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(104, 91).addBox(-1.5F, 9.0F, -8.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, -11.0F, 10.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(PsychoBearEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		AdvancedKeyframeAnimations.animate(this, entity.idleAnimationState, PsychoBearAnimation.IDLE, ageInTicks);
		AdvancedKeyframeAnimations.animateWalk(this, entity.walkAnimationState, PsychoBearAnimation.WALK, ageInTicks, limbSwing, limbSwingAmount, 1.0F, 1.0F);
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