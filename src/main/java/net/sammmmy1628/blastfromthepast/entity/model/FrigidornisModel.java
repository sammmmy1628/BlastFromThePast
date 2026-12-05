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
import net.sammmmy1628.blastfromthepast.entity.animation.FrigidornisAnimation;
import net.sammmmy1628.blastfromthepast.entity.living.FrigidornisEntity;

public class FrigidornisModel extends HierarchicalModel<FrigidornisEntity>
{
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(BlastFromThePast.location("frigidornis"), "main");

	public final ModelPart root;
	public final ModelPart goofy_ahh_penguin;
	public final ModelPart body;
	public final ModelPart right_wing;
	public final ModelPart left_wing;
	public final ModelPart neck;
	public final ModelPart head;
	public final ModelPart jaw;
	public final ModelPart tail;
	public final ModelPart right_leg;
	public final ModelPart right_foot;
	public final ModelPart left_leg;
	public final ModelPart left_foot;

	public FrigidornisModel(ModelPart root)
	{
		this.root = root.getChild("root");
		this.goofy_ahh_penguin = this.root.getChild("goofy_ahh_penguin");
		this.body = this.goofy_ahh_penguin.getChild("body");
		this.right_wing = this.body.getChild("right_wing");
		this.left_wing = this.body.getChild("left_wing");
		this.neck = this.body.getChild("neck");
		this.head = this.neck.getChild("head");
		this.jaw = this.head.getChild("jaw");
		this.tail = this.body.getChild("tail");
		this.right_leg = this.goofy_ahh_penguin.getChild("right_leg");
		this.right_foot = this.right_leg.getChild("right_foot");
		this.left_leg = this.goofy_ahh_penguin.getChild("left_leg");
		this.left_foot = this.left_leg.getChild("left_foot");
	}

	public static LayerDefinition createBodyLayer()
	{
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition goofy_ahh_penguin = root.addOrReplaceChild("goofy_ahh_penguin", CubeListBuilder.create(), PartPose.offset(0.0F, -11.0F, 0.0F));

		PartDefinition body = goofy_ahh_penguin.addOrReplaceChild("body", CubeListBuilder.create().texOffs(35, 27).addBox(-1.5F, -3.75F, -4.5F, 3.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 1.0F));

		body.addOrReplaceChild("body_r1", CubeListBuilder.create().texOffs(0, 9).addBox(-1.0F, -6.0F, -3.5F, 7.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, -4.0F, 0.0F, 0.2094F, 0.0F, 0.0F));

		PartDefinition right_wing = body.addOrReplaceChild("right_wing", CubeListBuilder.create(), PartPose.offset(-3.5F, -8.7F, 0.0F));

		right_wing.addOrReplaceChild("right_wing_r1", CubeListBuilder.create().texOffs(0, 35).addBox(0.9757F, -0.184F, -3.623F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 0.0F, 0.5098F, -0.0172F, 0.0811F));

		PartDefinition left_wing = body.addOrReplaceChild("left_wing", CubeListBuilder.create(), PartPose.offset(3.5F, -8.7F, 0.0F));

		left_wing.addOrReplaceChild("left_wing_r1", CubeListBuilder.create().texOffs(0, 35).mirror().addBox(-0.9757F, -0.184F, -3.623F, 0.0F, 8.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.0F, 0.0F, 0.0F, 0.5098F, 0.0172F, -0.0811F));

		PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(0, 25).addBox(-3.0F, -2.0F, -5.0F, 6.0F, 5.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(24, 35).addBox(-1.5F, -8.0F, -3.0F, 3.0F, 6.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -8.0F, 0.0F));

		PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create().texOffs(34, 0).addBox(-2.0F, -3.0F, -3.5F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.0F))
		.texOffs(10, 35).addBox(1.0F, -5.0F, -2.5F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(22, 25).addBox(-1.0F, -3.0F, -12.5F, 2.0F, 1.0F, 9.0F, new CubeDeformation(0.0F))
		.texOffs(10, 35).mirror().addBox(-2.0F, -5.0F, -2.5F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, -8.0F, -1.5F));

		head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(26, 9).addBox(-1.0F, 0.0F, -8.0F, 2.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -2.0F, -3.5F));

		body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, 0.0F, 0.0F, 8.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.75F, 3.25F));

		PartDefinition right_leg = goofy_ahh_penguin.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(36, 37).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-2.5F, 4.0F, 2.0F));

		right_leg.addOrReplaceChild("right_foot", CubeListBuilder.create().texOffs(26, 18).mirror().addBox(-1.5F, 0.0F, -3.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 7.0F, 0.0F));

		PartDefinition left_leg = goofy_ahh_penguin.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(36, 37).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, 4.0F, 2.0F));

		left_leg.addOrReplaceChild("left_foot", CubeListBuilder.create().texOffs(26, 18).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 7.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(FrigidornisEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch)
	{
		this.root().getAllParts().forEach(ModelPart::resetPose);
		AdvancedKeyframeAnimations.animate(this, entity.idleAnimationState, FrigidornisAnimation.IDLE, ageInTicks);
		AdvancedKeyframeAnimations.animate(this, entity.swimStartAnimationState, FrigidornisAnimation.SWIM_START, ageInTicks);
		AdvancedKeyframeAnimations.animate(this, entity.swimAnimationState, FrigidornisAnimation.SWIM, ageInTicks);
		AdvancedKeyframeAnimations.animate(this, entity.swimEndAnimationState, FrigidornisAnimation.SWIM_END, ageInTicks);
		
		AdvancedKeyframeAnimations.animateWalk(this, entity.walkAnimationState, FrigidornisAnimation.WALK, ageInTicks, limbSwing, limbSwingAmount, 3.5F, 3.5F);
		//overlayed one;
		this.animate(entity.idleBreakOneAnimationState, FrigidornisAnimation.IDLE_BREAK_ONE, ageInTicks);
		
		//swimming;
		if(entity.isAnimationPlaying(2))
		{
			ClientUtil.animateHead(this.root, netHeadYaw, headPitch);
		}
		//ClientUtil.animateHead(this.head, netHeadYaw, headPitch);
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