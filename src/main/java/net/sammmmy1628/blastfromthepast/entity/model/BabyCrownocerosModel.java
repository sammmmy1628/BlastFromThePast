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
import net.sammmmy1628.blastfromthepast.entity.animation.BabyCrownocerosAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.CrownocerosEntity;

public class BabyCrownocerosModel extends HierarchicalModel<CrownocerosEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("baby_crownoceros"), "main");

	public final ModelPart root;
	public final ModelPart baby_crowno;
	public final ModelPart body;
	public final ModelPart tail;
	public final ModelPart head;
	public final ModelPart left_ear;
	public final ModelPart right_ear;
	public final ModelPart left_back_leg;
	public final ModelPart right_back_leg;
	public final ModelPart right_front_leg;
	public final ModelPart left_front_leg;

	public BabyCrownocerosModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.baby_crowno = this.root.getChild("baby_crowno");
		this.body = this.baby_crowno.getChild("body");
		this.tail = this.body.getChild("tail");
		this.head = this.body.getChild("head");
		this.left_ear = this.head.getChild("left_ear");
		this.right_ear = this.head.getChild("right_ear");
		this.left_back_leg = this.baby_crowno.getChild("left_back_leg");
		this.right_back_leg = this.baby_crowno.getChild("right_back_leg");
		this.right_front_leg = this.baby_crowno.getChild("right_front_leg");
		this.left_front_leg = this.baby_crowno.getChild("left_front_leg");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition baby_crowno = root.addOrReplaceChild("baby_crowno", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition body = baby_crowno.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -5.0F, -7.0F, 8.0F, 9.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(30, 33).addBox(0.0F, -7.0F, -3.0F, 0.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -10.0F, 0.0F));

		body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(30, 23).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, 7.0F));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 23).addBox(-2.5F, -4.0F, -9.0F, 5.0F, 6.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(44, 0).addBox(-2.5F, -7.0F, -9.0F, 5.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(44, 6).addBox(-1.5F, -6.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, -5.0F));

		head.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(44, 10).addBox(0.0F, -5.0F, -0.5F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(1.75F, -3.0F, -0.5F));

		head.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(44, 10).mirror().addBox(-3.0F, -5.0F, -0.5F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-1.75F, -3.0F, -0.5F));

		baby_crowno.addOrReplaceChild("left_back_leg", CubeListBuilder.create().texOffs(0, 39).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.25F, -6.1F, 6.0F));

		baby_crowno.addOrReplaceChild("right_back_leg", CubeListBuilder.create().texOffs(0, 39).mirror().addBox(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.25F, -6.1F, 6.0F));

		baby_crowno.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(0, 39).mirror().addBox(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.25F, -6.1F, -4.0F));

		baby_crowno.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(0, 39).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.25F, -6.1F, -4.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(CrownocerosEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		AdvancedKeyframeAnimations.animate(this, entity.idleAnimationState, BabyCrownocerosAnimation.IDLE, ageInTicks);
		AdvancedKeyframeAnimations.animateWalk(this, entity.walkAnimationState, BabyCrownocerosAnimation.WALK, ageInTicks, limbSwing, limbSwingAmount, 1.0F, 1.0F);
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