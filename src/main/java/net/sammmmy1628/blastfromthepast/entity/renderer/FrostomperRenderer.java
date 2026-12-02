package net.sammmmy1628.blastfromthepast.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.api.client.ModelPartChain;
import net.sammmmy1628.blastfromthepast.entity.living.FrostomperEntity;
import net.sammmmy1628.blastfromthepast.entity.model.BabyFrostomperModel;
import net.sammmmy1628.blastfromthepast.entity.model.FrostomperModel;
import net.sammmmy1628.blastfromthepast.entity.renderer.layer.FrostomperBlockLayer;

public class FrostomperRenderer extends MobRenderer<FrostomperEntity, HierarchicalModel<FrostomperEntity>>
{
	private final HierarchicalModel<FrostomperEntity> adultModel;
	private final HierarchicalModel<FrostomperEntity> babyModel;
	
	public FrostomperRenderer(Context pContext)
	{
		super(pContext, new FrostomperModel(pContext.bakeLayer(FrostomperModel.LAYER_LOCATION)), 1.5F);
		this.addLayer(new FrostomperBlockLayer(this));
		this.adultModel = this.model;
		this.babyModel = new BabyFrostomperModel(pContext.bakeLayer(BabyFrostomperModel.LAYER_LOCATION));
	}
	
	@Override
	public void render(FrostomperEntity pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight) 
	{
		if(pEntity.isBaby())
		{
			this.shadowRadius = 0.5F;
			this.model = this.babyModel;
		}
		else 
		{
			this.shadowRadius = 1.5F;
			this.model = this.adultModel;
		}
		super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
		ModelPartChain.setPos(pEntity, this.model.root());
	}

	@Override
	public ResourceLocation getTextureLocation(FrostomperEntity pEntity) 
	{
		if(pEntity.isBaby())
		{
			return ResourceLocation.fromNamespaceAndPath(BlastFromThePast.MODID, "textures/entity/baby_frostomper.png");
		}
		return ResourceLocation.fromNamespaceAndPath(BlastFromThePast.MODID, "textures/entity/frostomper.png");
	}
}
