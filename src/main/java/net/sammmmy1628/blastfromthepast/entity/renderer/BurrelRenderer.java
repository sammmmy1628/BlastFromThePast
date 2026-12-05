package net.sammmmy1628.blastfromthepast.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.sammmmy1628.blastfromthepast.entity.living.BurrelEntity;
import net.sammmmy1628.blastfromthepast.entity.model.BabyBurrelModel;
import net.sammmmy1628.blastfromthepast.entity.model.BurrelModel;

public class BurrelRenderer extends AbstractBFTPAnimalRenderer<BurrelEntity>
{
	public BurrelRenderer(Context pContext)
	{
		super(pContext, "burrel", new BurrelModel(pContext.bakeLayer(BurrelModel.LAYER_LOCATION)), new BabyBurrelModel(pContext.bakeLayer(BabyBurrelModel.LAYER_LOCATION)), 0.3F);
	}
	
	@Override
	protected void setupRotations(BurrelEntity pEntityLiving, PoseStack pPoseStack, float pAgeInTicks, float pRotationYaw, float pPartialTicks)
	{
		super.setupRotations(pEntityLiving, pPoseStack, pAgeInTicks, pRotationYaw, pPartialTicks);
		
		BlockPos log = pEntityLiving.findCedarLog();
		if(log != null)
		{
			double x = log.getX() - pEntityLiving.getX();
			double z = log.getZ() - pEntityLiving.getZ();
			float yRot = (float) (Mth.atan2(z + 0.5F, x + 0.5F) * (180.0F / Math.PI)) - 90.0F;
			pPoseStack.mulPose(Axis.XP.rotationDegrees(yRot));
			pPoseStack.translate(0.0F, -0.25F, -0.5F);
		}
	}
	
	@Override
	public void render(BurrelEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight)
	{
		this.shadowRadius = pEntity.isBaby() ? 0.5F : 0.3F;
		super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
	}
}
