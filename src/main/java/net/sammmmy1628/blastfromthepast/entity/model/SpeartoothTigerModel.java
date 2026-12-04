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
import net.sammmmy1628.blastfromthepast.entity.animation.SpeartoothTigerAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.SpeartoothTigerEntity;

public class SpeartoothTigerModel extends HierarchicalModel<SpeartoothTigerEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("speartooth_tiger"), "main");

	public final ModelPart root;
	public final ModelPart spearkitty;
	public final ModelPart body;
	public final ModelPart head;
	public final ModelPart jaw;
	public final ModelPart tongue;
	public final ModelPart right_ear;
	public final ModelPart left_ear;
	public final ModelPart tail;
	public final ModelPart tail_tip;
	public final ModelPart tail_puff;
	public final ModelPart right_leg;
	public final ModelPart left_leg;
	public final ModelPart right_hind_leg;
	public final ModelPart left_hind_leg;

	public SpeartoothTigerModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.spearkitty = this.root.getChild("spearkitty");
		this.body = this.spearkitty.getChild("body");
		this.head = this.body.getChild("head");
		this.jaw = this.head.getChild("jaw");
		this.tongue = this.jaw.getChild("tongue");
		this.right_ear = this.head.getChild("right_ear");
		this.left_ear = this.head.getChild("left_ear");
		this.tail = this.body.getChild("tail");
		this.tail_tip = this.tail.getChild("tail_tip");
		this.tail_puff = this.tail_tip.getChild("tail_puff");
		this.right_leg = this.spearkitty.getChild("right_leg");
		this.left_leg = this.spearkitty.getChild("left_leg");
		this.right_hind_leg = this.spearkitty.getChild("right_hind_leg");
		this.left_hind_leg = this.spearkitty.getChild("left_hind_leg");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, -3.0F));

		PartDefinition spearkitty = root.addOrReplaceChild("spearkitty", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition body = spearkitty.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -8.0F, -9.0F, 10.0F, 13.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(66, 43).addBox(-5.5F, -9.0F, -9.5F, 11.0F, 16.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(100, 36).addBox(-5.5F, -9.0F, 2.5F, 11.0F, 16.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(36, 25).addBox(-4.0F, -2.0F, 3.0F, 8.0F, 7.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(36, 38).addBox(0.0F, -11.0F, -9.0F, 0.0F, 3.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -14.0F, 3.0F));

		body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(44, 0).addBox(0.0F, 0.0F, 0.0F, 0.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.0F, -9.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(44, 64).addBox(-2.0F, -3.0F, -9.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(85, 37).addBox(-1.5F, 1.0F, -8.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(1, 44).addBox(-3.5F, -3.0F, -5.0F, 7.0F, 6.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(26, 43).addBox(1.025F, 0.0F, -9.025F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(32, 43).addBox(1.025F, 5.0F, -7.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(32, 45).addBox(-2.025F, 5.0F, -7.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 66).addBox(-2.025F, 0.0F, -9.025F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -5.0F, -9.0F));

		head.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(66, 6).addBox(0.0F, -2.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, 0.5F, -2.0F, 0.0F, -0.6109F, 0.0F));

		head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(66, 6).mirror().addBox(-3.0F, -2.5F, 0.0F, 3.0F, 5.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.5F, 0.5F, -2.0F, 0.0F, 0.6109F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(73, 37).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(85, 37).addBox(-1.5F, -1.0F, -3.75F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(56, 62).addBox(0.0F, 2.0F, -4.0F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, -5.0F));

		jaw.addOrReplaceChild("tongue", CubeListBuilder.create().texOffs(73, 33).addBox(-1.5F, 0.0F, -4.0F, 3.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		head.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(6, 66).mirror().addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(66, 0).mirror().addBox(-0.5F, -5.0F, -1.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.5F, -3.0F, -2.0F));

		head.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(6, 66).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(66, 0).addBox(0.5F, -5.0F, -1.0F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, -3.0F, -2.0F));

		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(44, 53).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0005F)), PartPose.offset(0.0F, -0.5F, 9.0F));

		PartDefinition tail_tip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create().texOffs(0, 55).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 8.0F));

		tail_tip.addOrReplaceChild("tail_puff", CubeListBuilder.create().texOffs(0, 25).addBox(-2.5F, -2.5F, 0.0F, 5.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 8.0F));

		spearkitty.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(26, 53).mirror().addBox(-2.0F, -1.0F, -2.5F, 4.0F, 13.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(26, 71).mirror().addBox(-2.0F, -1.0F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.3F)).mirror(false)
		.texOffs(64, 24).mirror().addBox(-2.5F, 12.0F, -3.5F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-4.0F, -15.0F, -2.5F));

		spearkitty.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(26, 53).addBox(-2.0F, -1.0F, -2.5F, 4.0F, 13.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(64, 24).addBox(-2.5F, 12.0F, -3.5F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(26, 71).addBox(-2.0F, -1.0F, -2.5F, 4.0F, 7.0F, 5.0F, new CubeDeformation(0.3F)), PartPose.offset(4.0F, -15.0F, -2.5F));

		spearkitty.addOrReplaceChild("right_hind_leg", CubeListBuilder.create().texOffs(60, 38).mirror().addBox(-2.0F, -1.0F, -2.0F, 4.0F, 9.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(44, 15).mirror().addBox(-2.5F, 8.0F, -3.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-3.0F, -11.0F, 10.0F));

		spearkitty.addOrReplaceChild("left_hind_leg", CubeListBuilder.create().texOffs(60, 38).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 9.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(44, 15).addBox(-2.5F, 8.0F, -3.0F, 5.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(3.0F, -11.0F, 10.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(SpeartoothTigerEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		AdvancedKeyframeAnimations.animate(this, entity.idleAnimationState, SpeartoothTigerAnimation.IDLE, ageInTicks);
		AdvancedKeyframeAnimations.animateWalk(this, entity.walkAnimationState, SpeartoothTigerAnimation.WALK, ageInTicks, limbSwing, limbSwingAmount, 1.0F, 1.0F);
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