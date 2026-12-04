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
import net.sammmmy1628.blastfromthepast.entity.animation.BabyGlacerosAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.GlacerosEntity;

public class BabyGlacerosModel extends HierarchicalModel<GlacerosEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("baby_glaceros"), "main");

	public final ModelPart root;
	public final ModelPart fawn;
	public final ModelPart body;
	public final ModelPart neck;
	public final ModelPart tail;
	public final ModelPart left_arm;
	public final ModelPart right_arm;
	public final ModelPart left_leg;
	public final ModelPart right_leg;

	public BabyGlacerosModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.fawn = this.root.getChild("fawn");
		this.body = this.fawn.getChild("body");
		this.neck = this.body.getChild("neck");
		this.tail = this.body.getChild("tail");
		this.left_arm = this.fawn.getChild("left_arm");
		this.right_arm = this.fawn.getChild("right_arm");
		this.left_leg = this.fawn.getChild("left_leg");
		this.right_leg = this.fawn.getChild("right_leg");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition fawn = root.addOrReplaceChild("fawn", CubeListBuilder.create(), PartPose.offset(0.0F, -12.0F, 0.0F));

		PartDefinition body = fawn.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, -3.0F, -6.0F, 6.0F, 6.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.5F));

		PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(18, 17).addBox(-2.0F, -5.0F, -2.0F, 4.0F, 7.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(20, 27).addBox(-1.5F, -8.0F, -7.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).mirror().addBox(-5.5F, -9.0F, 0.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(0, 0).addBox(2.5F, -9.0F, 0.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(0, 17).addBox(-2.5F, -9.0F, -3.0F, 5.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, -5.0F));

		neck.addOrReplaceChild("head_r1", CubeListBuilder.create().texOffs(0, 5).mirror().addBox(-2.5F, -3.0F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.75F, -9.0F, -1.0F, 0.0F, -0.3927F, 0.0F));

		neck.addOrReplaceChild("head_r2", CubeListBuilder.create().texOffs(0, 5).addBox(-0.5F, -3.0F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.75F, -9.0F, -1.0F, 0.0F, 0.3927F, 0.0F));

		body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(23, 0).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, 5.0F));

		fawn.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(10, 25).addBox(-1.0F, 0.0F, -1.5F, 2.0F, 9.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(6, 37).addBox(-1.5F, 4.0F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.75F, 3.0F, -3.75F));

		fawn.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(10, 25).mirror().addBox(-1.0F, 0.0F, -1.5F, 2.0F, 9.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(6, 37).mirror().addBox(-1.5F, 4.0F, -2.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-1.75F, 3.0F, -3.75F));

		fawn.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 25).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 11.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(6, 37).addBox(-1.5F, 5.0F, -1.5F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(1.75F, 2.0F, 4.5F));

		fawn.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 25).mirror().addBox(-1.0F, -1.0F, -1.0F, 2.0F, 11.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(6, 37).mirror().addBox(-1.5F, 5.0F, -1.5F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-1.75F, 2.0F, 4.5F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(GlacerosEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		AdvancedKeyframeAnimations.animate(this, entity.idleAnimationState, BabyGlacerosAnimation.IDLE, ageInTicks);
		AdvancedKeyframeAnimations.animateWalk(this, entity.walkAnimationState, BabyGlacerosAnimation.WALK, ageInTicks, limbSwing, limbSwingAmount, 1.0F, 1.0F);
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