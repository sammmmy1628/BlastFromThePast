package net.sammmmy1628.blastfromthepast.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.sammmmy1628.blastfromthepast.entity.living.FrostomperEntity;
import net.sammmmy1628.blastfromthepast.entity.model.BabyFrostomperModel;
import net.sammmmy1628.blastfromthepast.entity.model.FrostomperModel;
import net.sammmmy1628.blastfromthepast.entity.renderer.layer.FrostomperBlockLayer;

public class FrostomperRenderer extends AbstractBFTPAnimalRenderer<FrostomperEntity>
{
	public FrostomperRenderer(Context pContext)
	{
		super(pContext, "frostomper", new FrostomperModel(pContext.bakeLayer(FrostomperModel.LAYER_LOCATION)), new BabyFrostomperModel(pContext.bakeLayer(BabyFrostomperModel.LAYER_LOCATION)), 1.5F);
		this.addLayer(new FrostomperBlockLayer(this));
	}
	
	@Override
	public void render(FrostomperEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) 
	{
		this.shadowRadius = pEntity.isBaby() ? 0.5F : 1.0F;
		super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
	}
}
