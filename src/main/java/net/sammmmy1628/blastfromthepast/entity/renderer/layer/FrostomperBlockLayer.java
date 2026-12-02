package net.sammmmy1628.blastfromthepast.entity.renderer.layer;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraftforge.client.model.data.ModelData;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.entity.living.FrostomperEntity;
import net.sammmmy1628.blastfromthepast.entity.model.FrostomperModel;

public class FrostomperBlockLayer extends RenderLayer<FrostomperEntity, HierarchicalModel<FrostomperEntity>>
{
	private final BlockRenderDispatcher blockRenderer = Minecraft.getInstance().getBlockRenderer();
	
	public FrostomperBlockLayer(RenderLayerParent<FrostomperEntity, HierarchicalModel<FrostomperEntity>> pRenderer)
	{
		super(pRenderer);
	}

	@Override
	public void render(PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight, FrostomperEntity pLivingEntity, float pLimbSwing, float pLimbSwingAmount, float pPartialTick, float pAgeInTicks, float pNetHeadYaw, float pHeadPitch)
	{
		if(this.getParentModel() instanceof FrostomperModel model && pLivingEntity.isAnimationPlaying(6))
		{
			//0.6 sec = 12 tick;
			//20 (total anim tick) - 12;
			if(pLivingEntity.getAnimationTick() <= 8)
			{
				return;
			}
			pPoseStack.pushPose();
			model.root.translateAndRotate(pPoseStack);
			model.frostomper.translateAndRotate(pPoseStack);
			model.body.translateAndRotate(pPoseStack);
			model.head.translateAndRotate(pPoseStack);
			model.trunk.translateAndRotate(pPoseStack);
			model.trunk2.translateAndRotate(pPoseStack);
			model.trunk3.translateAndRotate(pPoseStack);
			model.trunk4.translateAndRotate(pPoseStack);
			pPoseStack.translate(-0.5F, -0.5F, 0.5F);
			this.blockRenderer.renderSingleBlock(BFTPBlocks.GELIMELON_BLOCK.get().defaultBlockState(), pPoseStack, pBuffer, pPackedLight, OverlayTexture.NO_OVERLAY, ModelData.EMPTY, null);
			pPoseStack.popPose();
		}
	}
}
