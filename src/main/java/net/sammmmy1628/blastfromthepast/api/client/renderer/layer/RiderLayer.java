package net.sammmmy1628.blastfromthepast.api.client.renderer.layer;

import net.sammmmy1628.blastfromthepast.api.client.renderer.IRider;
import net.sammmmy1628.blastfromthepast.api.client.renderer.RiderRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class RiderLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M>
{
	public RiderLayer(RenderLayerParent<T, M> pRenderer) 
	{
		super(pRenderer);
	}

	@Override
	public void render(PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch)
	{
		if(entity.getFirstPassenger() != null)
		{
			Minecraft minecraft = Minecraft.getInstance();
			Entity passenger = entity.getFirstPassenger();
			EntityRenderer<? super Entity> entityRenderer = minecraft.getEntityRenderDispatcher().getRenderer(passenger);
			if(entity.isAlive() && !RiderRenderer.isFirstPersonPlayer(passenger))
			{
				RiderRenderer.release(passenger);
				poseStack.pushPose();
				if(entityRenderer instanceof IRider rider)
				{
					rider.transform(poseStack);
				}
	            poseStack.mulPose(Axis.XN.rotationDegrees(180.0F));
	            poseStack.mulPose(Axis.YN.rotationDegrees(360.0F - Mth.lerp(partialTicks, entity.yBodyRotO, entity.yBodyRot)));
				entityRenderer.render(passenger, 0, partialTicks, poseStack, bufferIn, packedLightIn);
				poseStack.popPose();
				RiderRenderer.block(passenger);
			}
		}
	}
}
