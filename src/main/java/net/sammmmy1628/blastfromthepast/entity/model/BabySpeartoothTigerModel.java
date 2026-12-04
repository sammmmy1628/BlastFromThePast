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
import net.sammmmy1628.blastfromthepast.entity.animation.BabySpeartoothTigerAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.SpeartoothTigerEntity;

public class BabySpeartoothTigerModel extends HierarchicalModel<SpeartoothTigerEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("baby_speartooth_tiger"), "main");

	public final ModelPart root;
	public final ModelPart kitty;
	public final ModelPart body;
	public final ModelPart head;
	public final ModelPart left_ear;
	public final ModelPart right_ear;
	public final ModelPart tail;
	public final ModelPart leg_1;
	public final ModelPart leg_2;
	public final ModelPart leg_3;
	public final ModelPart leg_4;

	public BabySpeartoothTigerModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.kitty = this.root.getChild("kitty");
		this.body = this.kitty.getChild("body");
		this.head = this.body.getChild("head");
		this.left_ear = this.head.getChild("left_ear");
		this.right_ear = this.head.getChild("right_ear");
		this.tail = this.body.getChild("tail");
		this.leg_1 = this.kitty.getChild("leg_1");
		this.leg_2 = this.kitty.getChild("leg_2");
		this.leg_3 = this.kitty.getChild("leg_3");
		this.leg_4 = this.kitty.getChild("leg_4");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition kitty = root.addOrReplaceChild("kitty", CubeListBuilder.create(), PartPose.offset(0.0F, -8.0F, 0.0F));

		PartDefinition body = kitty.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.5F, -3.0F, -6.0F, 9.0F, 7.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -0.5F));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(24, 20).addBox(-3.0F, -3.0F, -5.0F, 6.0F, 5.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-2.0F, -1.0F, -7.0F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-2.0F, 2.0F, -7.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).mirror().addBox(2.0F, 2.0F, -7.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, -1.0F, -5.0F));

		head.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(0, 5).mirror().addBox(-2.0F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.35F, 0.4F, -3.525F, 0.0F, 0.2094F, -0.2313F));

		head.addOrReplaceChild("head_r2", CubeListBuilder.create().texOffs(0, 5).addBox(0.0F, -1.5F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.35F, 0.4F, -3.525F, 0.0F, -0.2094F, 0.2313F));

		head.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(7, 5).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(2.0F, -3.0F, -1.5F));

		head.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(7, 5).mirror().addBox(-1.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.0F, -3.0F, -1.5F));

		body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(31, 0).addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 20).addBox(-2.5F, -2.5F, 5.0F, 5.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 7.0F));

		kitty.addOrReplaceChild("leg_1", CubeListBuilder.create().texOffs(20, 31).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.25F, 4.0F, -4.0F));

		kitty.addOrReplaceChild("leg_2", CubeListBuilder.create().texOffs(20, 31).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.25F, 4.0F, -4.0F));

		kitty.addOrReplaceChild("leg_3", CubeListBuilder.create().texOffs(20, 31).mirror().addBox(-2.0F, 0.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(2.25F, 4.0F, 5.0F));

		kitty.addOrReplaceChild("leg_4", CubeListBuilder.create().texOffs(20, 31).addBox(-2.0F, 0.0F, -2.0F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.25F, 4.0F, 5.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(SpeartoothTigerEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		AdvancedKeyframeAnimations.animate(this, entity.idleAnimationState, BabySpeartoothTigerAnimation.IDLE, ageInTicks);
		AdvancedKeyframeAnimations.animateWalk(this, entity.walkAnimationState, BabySpeartoothTigerAnimation.WALK, ageInTicks, limbSwing, limbSwingAmount, 1.0F, 1.0F);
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