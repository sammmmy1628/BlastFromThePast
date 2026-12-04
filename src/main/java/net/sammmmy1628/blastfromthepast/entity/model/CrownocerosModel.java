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
import net.sammmmy1628.blastfromthepast.entity.animation.CrownocerosAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.CrownocerosEntity;

public class CrownocerosModel extends HierarchicalModel<CrownocerosEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("crownoceros"), "main");

	public final ModelPart root;
	public final ModelPart Crownoceros;
	public final ModelPart Body;
	public final ModelPart Head;
	public final ModelPart horn_exotic;
	public final ModelPart left_ear;
	public final ModelPart right_ear;
	public final ModelPart tail;
	public final ModelPart right_front_leg;
	public final ModelPart left_front_leg;
	public final ModelPart right_rear_leg;
	public final ModelPart left_rear_leg;

	public CrownocerosModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.Crownoceros = this.root.getChild("Crownoceros");
		this.Body = this.Crownoceros.getChild("Body");
		this.Head = this.Body.getChild("Head");
		this.horn_exotic = this.Head.getChild("horn_exotic");
		this.left_ear = this.Head.getChild("left_ear");
		this.right_ear = this.Head.getChild("right_ear");
		this.tail = this.Body.getChild("tail");
		this.right_front_leg = this.Crownoceros.getChild("right_front_leg");
		this.left_front_leg = this.Crownoceros.getChild("left_front_leg");
		this.right_rear_leg = this.Crownoceros.getChild("right_rear_leg");
		this.left_rear_leg = this.Crownoceros.getChild("left_rear_leg");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition Crownoceros = root.addOrReplaceChild("Crownoceros", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, -2.0F));

		PartDefinition Body = Crownoceros.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 0).addBox(-11.0F, -17.0F, -20.0F, 22.0F, 30.0F, 25.0F, new CubeDeformation(0.001F))
		.texOffs(137, 32).addBox(-11.0F, 13.0F, -20.0F, 22.0F, 3.0F, 25.0F, new CubeDeformation(0.001F))
		.texOffs(124, 15).addBox(-9.5F, 13.0F, 5.0F, 19.0F, 3.0F, 14.0F, new CubeDeformation(0.001F))
		.texOffs(39, 85).addBox(0.0F, -22.0F, -15.0F, 0.0F, 5.0F, 20.0F, new CubeDeformation(0.001F))
		.texOffs(0, 55).addBox(-9.5F, -8.0F, 5.0F, 19.0F, 21.0F, 14.0F, new CubeDeformation(0.001F))
		.texOffs(24, 76).addBox(0.0F, -15.0F, 5.0F, 0.0F, 7.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Head = Body.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(69, 0).addBox(-6.0F, -5.0F, -11.0F, 12.0F, 11.0F, 11.0F, new CubeDeformation(0.0F))
		.texOffs(176, 10).addBox(-6.5F, -5.5F, -11.5F, 13.0F, 7.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(214, 10).addBox(-5.5F, -5.5F, -17.5F, 11.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(105, -17).addBox(0.0F, 3.0F, -17.0F, 0.0F, 9.0F, 17.0F, new CubeDeformation(0.0F))
		.texOffs(94, 22).addBox(-5.0F, -5.0F, -21.0F, 10.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(94, 42).addBox(-5.0F, -14.0F, -4.0F, 10.0F, 9.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(6.0F, 1.0F, -5.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).mirror().addBox(-10.0F, 1.0F, -5.0F, 4.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 3.0F, -20.0F));

		Head.addOrReplaceChild("Head_r1", CubeListBuilder.create().texOffs(66, 55).addBox(-5.0F, -49.0F, -41.0F, 13.0F, 20.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 29.925F, 10.325F, -0.1571F, 0.0F, 0.0F));

		Head.addOrReplaceChild("Head_r2", CubeListBuilder.create().texOffs(0, 116).mirror().addBox(5.0F, -22.0F, -39.0F, 2.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(3.775F, 15.425F, 19.3F, 0.096F, 0.1222F, 0.0F));

		Head.addOrReplaceChild("Head_r3", CubeListBuilder.create().texOffs(0, 116).addBox(-7.0F, -22.0F, -39.0F, 2.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.775F, 15.425F, 19.3F, 0.096F, -0.1222F, 0.0F));

		Head.addOrReplaceChild("Head_r4", CubeListBuilder.create().texOffs(148, 58).addBox(-6.0F, -24.0F, -34.0F, 0.0F, 9.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0F, 9.9F, 19.175F, 0.0175F, 0.0F, 0.0F));

		Head.addOrReplaceChild("horn_exotic", CubeListBuilder.create().texOffs(129, 76).addBox(-2.5F, -19.0F, -3.0F, 5.0F, 21.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(117, 75).addBox(-2.5F, -19.0F, 3.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.0F, -18.75F, 0.0436F, 0.0F, 0.0F));

		Head.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(0, 6).addBox(-1.0F, -7.0F, -1.0F, 3.0F, 7.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(10, 8).addBox(-1.0F, -10.0F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(6.25F, -5.0F, -2.0F));

		Head.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(0, 6).mirror().addBox(-2.0F, -7.0F, -1.0F, 3.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(10, 8).mirror().addBox(-2.0F, -10.0F, 0.0F, 3.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-6.25F, -5.0F, -2.0F));

		Body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(53, 83).addBox(-4.0F, -4.0F, 0.0F, 8.0F, 9.0F, 13.0F, new CubeDeformation(0.0F))
		.texOffs(95, 87).addBox(0.0F, -4.0F, 0.0F, 0.0F, 12.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -6.0F, 18.0F));

		Crownoceros.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(95, 83).addBox(-4.0F, 0.0F, -4.0F, 8.0F, 11.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(92, 82).addBox(-1.0F, 7.0F, 5.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.5F, 13.0F, -13.0F));

		Crownoceros.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(95, 83).mirror().addBox(-4.0F, 0.0F, -4.0F, 8.0F, 11.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(92, 82).mirror().addBox(1.0F, 7.0F, 5.0F, 0.0F, 4.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(6.5F, 13.0F, -13.0F));

		Crownoceros.addOrReplaceChild("right_rear_leg", CubeListBuilder.create().texOffs(0, 90).mirror().addBox(-3.0F, -1.0F, -5.0F, 7.0F, 16.0F, 10.0F, new CubeDeformation(0.0F)).mirror(false)
		.texOffs(131, 62).addBox(-1.0F, 9.0F, 4.9F, 0.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, 9.0F, 15.0F));

		Crownoceros.addOrReplaceChild("left_rear_leg", CubeListBuilder.create().texOffs(0, 90).addBox(-4.0F, -1.0F, -5.0F, 7.0F, 16.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(131, 62).addBox(1.0F, 9.0F, 4.9F, 0.0F, 6.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, 9.0F, 15.0F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(CrownocerosEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		AdvancedKeyframeAnimations.animate(this, entity.idleAnimationState, CrownocerosAnimation.IDLE, ageInTicks);
		AdvancedKeyframeAnimations.animateWalk(this, entity.walkAnimationState, CrownocerosAnimation.WALK, ageInTicks, limbSwing, limbSwingAmount, 1.0F, 1.0F);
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