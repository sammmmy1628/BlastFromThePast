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
import net.sammmmy1628.blastfromthepast.entity.animation.GlacerosAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.GlacerosEntity;

public class GlacerosModel extends HierarchicalModel<GlacerosEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("glaceros"), "main");

	public final ModelPart root;
	public final ModelPart deer;
	public final ModelPart body;
	public final ModelPart neck;
	public final ModelPart left_horn;
	public final ModelPart right_horn;
	public final ModelPart Antlers1;
	public final ModelPart tail;
	public final ModelPart leg0;
	public final ModelPart leg3;
	public final ModelPart leg1;
	public final ModelPart leg2;

	public GlacerosModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.deer = this.root.getChild("deer");
		this.body = this.deer.getChild("body");
		this.neck = this.body.getChild("neck");
		this.left_horn = this.neck.getChild("left_horn");
		this.right_horn = this.neck.getChild("right_horn");
		this.Antlers1 = this.neck.getChild("Antlers1");
		this.tail = this.body.getChild("tail");
		this.leg0 = this.deer.getChild("leg0");
		this.leg3 = this.deer.getChild("leg3");
		this.leg1 = this.deer.getChild("leg1");
		this.leg2 = this.deer.getChild("leg2");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition deer = root.addOrReplaceChild("deer", CubeListBuilder.create(), PartPose.offset(0.0F, -16.0F, -1.0F));

		PartDefinition body = deer.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -5.0F, -10.0F, 10.0F, 10.0F, 19.0F, new CubeDeformation(0.0F))
		.texOffs(0, 29).addBox(-5.0F, 5.0F, -10.0F, 10.0F, 3.0F, 19.0F, new CubeDeformation(0.0F))
		.texOffs(39, 32).addBox(0.0F, -10.0F, -6.5F, 0.0F, 5.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, 1.0F));

		body.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(11, 69).addBox(-5.0F, -5.0F, -6.0F, 0.0F, 8.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, 3.0F, -8.0F, 0.1745F, 0.0F, 0.0F));

		PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(40, 30).addBox(-3.0F, -15.0F, -5.0F, 6.0F, 5.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(1, 52).addBox(-3.0F, -10.0F, -3.0F, 6.0F, 13.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(0, 99).addBox(0.0F, -17.0F, 0.0F, 0.0F, 12.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(24, 51).addBox(-1.5F, -15.0F, -10.0F, 3.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(21, 52).addBox(1.5F, -14.0F, -10.0F, 4.0F, 3.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(21, 52).mirror().addBox(-5.5F, -14.0F, -10.0F, 4.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(37, 50).addBox(-1.5F, -10.0F, -10.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(10, 0).addBox(3.0F, -15.0F, 0.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F))
		.texOffs(10, 0).mirror().addBox(-6.0F, -15.0F, 0.0F, 3.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(59, 35).addBox(0.0F, -10.0F, -10.0F, 0.0F, 5.0F, 7.0F, new CubeDeformation(0.0F))
		.texOffs(39, 29).addBox(-1.5F, -19.0F, -9.0F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, -8.4F));

		neck.addOrReplaceChild("left_horn", CubeListBuilder.create().texOffs(59, 33).addBox(0.0F, -2.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(61, 30).addBox(3.0F, -3.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(61, 30).addBox(0.0F, -6.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(59, 33).addBox(0.0F, -5.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(59, 33).addBox(0.0F, -8.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(67, 28).addBox(3.0F, -10.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(71, 32).addBox(1.0F, -10.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -15.0F, -5.0F, -0.3116F, -1.02F, 0.3352F));

		neck.addOrReplaceChild("right_horn", CubeListBuilder.create().texOffs(59, 33).mirror().addBox(-5.0F, -2.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(61, 30).mirror().addBox(-5.0F, -3.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(61, 30).mirror().addBox(-2.0F, -6.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(59, 33).mirror().addBox(-5.0F, -5.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(59, 33).mirror().addBox(-5.0F, -8.0F, -1.0F, 5.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(67, 28).mirror().addBox(-5.0F, -10.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(71, 32).mirror().addBox(-3.0F, -10.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.5F, -15.0F, -5.0F, -0.3116F, 1.02F, -0.3352F));

		PartDefinition Antlers1 = neck.addOrReplaceChild("Antlers1", CubeListBuilder.create(), PartPose.offset(0.5F, 18.0F, 3.0F));

		Antlers1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(40, 97).mirror().addBox(-14.5F, -18.0F, 0.0F, 15.0F, 19.0F, 12.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0F, -33.0F, -6.0F, 0.0F, 0.3054F, 0.0F));

		Antlers1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 60).mirror().addBox(0.5F, -18.0F, 0.0F, 0.0F, 19.0F, 26.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-9.0F, -33.0F, -3.0F, 0.0F, -0.2618F, 0.0F));

		Antlers1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 60).addBox(-0.5F, -18.0F, 0.0F, 0.0F, 19.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -33.0F, -3.0F, 0.0F, 0.2618F, 0.0F));

		Antlers1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(40, 97).addBox(-0.5F, -18.0F, 0.0F, 15.0F, 19.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -33.0F, -6.0F, 0.0F, -0.3054F, 0.0F));

		Antlers1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(39, 0).mirror().addBox(-9.0F, -10.0F, 0.0F, 11.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.5F, -33.5F, -5.0F, 0.1745F, 0.2618F, -0.2182F));

		Antlers1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(58, 17).mirror().addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.5F, -33.5F, -5.0F, 0.2182F, 0.2618F, -0.2182F));

		Antlers1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(58, 17).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(39, 0).addBox(-2.0F, -10.0F, 0.0F, 11.0F, 10.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -33.5F, -5.0F, 0.2182F, -0.2618F, 0.2182F));

		PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -5.0F, 9.0F));

		tail.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(24, 72).addBox(-2.0F, -22.2F, -5.4F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 21.175F, -10.625F, -0.9146F, 0.0F, 0.0F));

		tail.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(29, 77).addBox(-2.0F, -24.2F, -10.4F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 23.0F, -13.0F, -0.9146F, 0.0F, 0.0F));

		tail.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(33, 0).addBox(-2.0F, -24.2F, -10.4F, 3.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 23.0F, -13.0F, -0.9163F, 0.0F, 0.0F));

		deer.addOrReplaceChild("leg0", CubeListBuilder.create().texOffs(0, 29).addBox(-1.5F, 1.0F, -2.0F, 3.0F, 13.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(24, 61).addBox(-1.5F, 7.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.5F))
		.texOffs(73, 31).addBox(0.0F, 7.0F, 2.0F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 2.0F, -6.0F));

		deer.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(0, 29).mirror().addBox(-1.5F, 1.0F, -2.0F, 3.0F, 13.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(73, 31).mirror().addBox(0.0F, 7.0F, 2.0F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(24, 61).mirror().addBox(-1.5F, 7.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.5F)).mirror(false), PartPose.offset(3.0F, 2.0F, -6.0F));

		deer.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(0, 0).addBox(-1.5F, 0.0F, -2.0F, 3.0F, 14.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(24, 61).addBox(-1.5F, 7.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.5F))
		.texOffs(73, 31).addBox(0.0F, 7.0F, 2.0F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-3.0F, 2.0F, 9.0F));

		deer.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-1.5F, 0.0F, -2.0F, 3.0F, 14.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(24, 61).mirror().addBox(-1.5F, 7.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.5F)).mirror(false)
		.texOffs(73, 31).mirror().addBox(0.0F, 7.0F, 2.0F, 0.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(3.0F, 2.0F, 9.0F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(GlacerosEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		AdvancedKeyframeAnimations.animate(this, entity.idleAnimationState, GlacerosAnimation.IDLE, ageInTicks);
		AdvancedKeyframeAnimations.animateWalk(this, entity.walkAnimationState, GlacerosAnimation.WALK, ageInTicks, limbSwing, limbSwingAmount, 1.0F, 1.0F);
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