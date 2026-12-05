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
import net.sammmmy1628.blastfromthepast.entity.animation.ColdfishAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.ColdfishEntity;

public class ColdfishModel extends HierarchicalModel<ColdfishEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("coldfish"), "main");

	public final ModelPart root;
	public final ModelPart body;
	public final ModelPart tail;
	public final ModelPart tail_fin;
	public final ModelPart left_fin;
	public final ModelPart right_fin;
	public final ModelPart head;
	public final ModelPart jaw;

	public ColdfishModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.body = this.root.getChild("body");
		this.tail = this.body.getChild("tail");
		this.tail_fin = this.tail.getChild("tail_fin");
		this.left_fin = this.body.getChild("left_fin");
		this.right_fin = this.body.getChild("right_fin");
		this.head = this.body.getChild("head");
		this.jaw = this.head.getChild("jaw");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(36, 10).mirror().addBox(2.5F, -1.25F, -6.5F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(36, 10).addBox(-4.5F, -1.25F, -6.5F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(0, 41).addBox(0.0F, -7.25F, -3.5F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-2.5F, -3.25F, -6.5F, 5.0F, 6.0F, 13.0F, new CubeDeformation(0.0F))
		.texOffs(46, 22).addBox(0.0F, -5.25F, 4.5F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(38, 46).addBox(0.0F, 1.75F, 4.5F, 0.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.75F, 0.5F));

		body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(24, 19).addBox(0.0F, -2.0F, 0.0F, 0.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -3.25F, -6.5F, 0.0F, 0.0F, -0.7854F));

		body.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(24, 19).mirror().addBox(0.0F, -2.0F, 0.0F, 0.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.0F, -3.25F, -6.5F, 0.0F, 0.0F, 0.7854F));

		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(36, 0).addBox(-1.5F, -1.5F, 0.0F, 3.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.75F, 6.5F));

		tail.addOrReplaceChild("tail_fin", CubeListBuilder.create().texOffs(0, 19).addBox(0.0F, -2.5F, -1.0F, 0.0F, 6.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 4.0F));

		body.addOrReplaceChild("left_fin", CubeListBuilder.create().texOffs(0, 37).addBox(0.0F, 0.0F, -2.0F, 6.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 2.75F, -3.5F));

		body.addOrReplaceChild("right_fin", CubeListBuilder.create().texOffs(0, 37).mirror().addBox(-6.0F, 0.0F, -2.0F, 6.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.5F, 2.75F, -3.5F));

		PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(12, 42).addBox(-1.5F, -2.0F, -4.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(26, 42).addBox(-1.5F, -2.0F, -7.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(46, 17).addBox(-1.5F, -2.0F, -9.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.75F, -6.5F));

		head.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(46, 29).mirror().addBox(0.0F, 0.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.4F, -0.75F, -5.5F, 0.0F, 0.0F, -0.1309F));

		head.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(46, 29).addBox(0.0F, 0.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, -0.75F, -5.5F, 0.0F, 0.0F, 0.1309F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(24, 32).addBox(-1.5F, 0.0F, -9.0F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(38, 42).addBox(-1.5F, -1.0F, -7.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, 0.0F));

		jaw.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(22, 37).mirror().addBox(0.0F, -1.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(20, 37).mirror().addBox(0.0F, -2.0F, -2.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.5F, -1.0F, -4.5F, 0.0F, 0.0F, 0.1309F));

		jaw.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(22, 37).addBox(0.0F, -1.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(20, 37).addBox(0.0F, -2.0F, -2.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -1.0F, -4.5F, 0.0F, 0.0F, -0.1309F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(ColdfishEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		ClientUtil.animateHead(this.root, netHeadYaw, headPitch);
		AdvancedKeyframeAnimations.animateWalk(this, entity.swimAnimationState, ColdfishAnimation.SWIM, ageInTicks, limbSwing, limbSwingAmount, 2.5F, 2.5F);
		AdvancedKeyframeAnimations.animate(this, entity.flopAnimationState, ColdfishAnimation.FLOP, ageInTicks);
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