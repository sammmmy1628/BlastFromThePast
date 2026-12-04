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
import net.sammmmy1628.blastfromthepast.entity.animation.BabyPsychoBearAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.PsychoBearEntity;

public class BabyPsychoBearModel extends HierarchicalModel<PsychoBearEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("baby_psycho_bear"), "main");

	public final ModelPart root;
	public final ModelPart behr;
	public final ModelPart right_leg;
	public final ModelPart left_leg;
	public final ModelPart body;
	public final ModelPart torso;
	public final ModelPart tail;
	public final ModelPart head;
	public final ModelPart left_arm;
	public final ModelPart right_arm;

	public BabyPsychoBearModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.behr = this.root.getChild("behr");
		this.right_leg = this.behr.getChild("right_leg");
		this.left_leg = this.behr.getChild("left_leg");
		this.body = this.behr.getChild("body");
		this.torso = this.body.getChild("torso");
		this.tail = this.torso.getChild("tail");
		this.head = this.torso.getChild("head");
		this.left_arm = this.body.getChild("left_arm");
		this.right_arm = this.body.getChild("right_arm");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition behr = root.addOrReplaceChild("behr", CubeListBuilder.create(), PartPose.offset(0.0F, -9.0F, 0.0F));

		behr.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(20, 28).mirror().addBox(-1.5F, 0.0F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(19, 21).mirror().addBox(-1.5F, 4.0F, -3.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.75F, 4.0F, 4.25F));

		behr.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(20, 28).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(19, 21).addBox(-1.5F, 4.0F, -3.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.75F, 4.0F, 4.25F));

		PartDefinition body = behr.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 4.0F, 5.0F));

		PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -4.0F, -6.5F, 9.0F, 8.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, -5.0F));

		torso.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(24, 21).addBox(-2.0F, -1.0F, 0.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, 6.5F));

		PartDefinition head = torso.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 32).addBox(-2.0F, 0.0F, -7.75F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 21).addBox(-3.5F, -3.0F, -4.75F, 7.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(7, 0).addBox(-3.5F, -4.0F, -3.75F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(7, 0).mirror().addBox(2.5F, -4.0F, -3.75F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, -2.0F, -5.75F));

		head.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(0.0F, -2.0F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.0F, 0.975F, -2.7F, 0.0F, -0.1745F, 0.0F));

		head.addOrReplaceChild("head_r2", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -2.0F, -1.5F, 2.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, 0.975F, -2.7F, 0.0F, 0.1745F, 0.0F));

		body.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(31, 0).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(3, 10).addBox(-2.5F, 4.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(3, 10).addBox(-2.5F, 4.0F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(3, 10).addBox(-2.5F, 4.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.75F, 0.0F, -9.25F));

		body.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(31, 0).mirror().addBox(-1.5F, 0.0F, -2.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(3, 10).mirror().addBox(1.5F, 4.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(3, 10).mirror().addBox(1.5F, 4.0F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(3, 10).mirror().addBox(1.5F, 4.0F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.75F, 0.0F, -9.25F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(PsychoBearEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		AdvancedKeyframeAnimations.animate(this, entity.idleAnimationState, BabyPsychoBearAnimation.IDLE, ageInTicks);
		AdvancedKeyframeAnimations.animateWalk(this, entity.walkAnimationState, BabyPsychoBearAnimation.WALK, ageInTicks, limbSwing, limbSwingAmount, 1.0F, 1.0F);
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