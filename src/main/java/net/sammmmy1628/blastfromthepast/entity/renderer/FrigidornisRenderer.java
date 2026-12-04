package net.sammmmy1628.blastfromthepast.entity.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.entity.living.FrigidornisEntity;
import net.sammmmy1628.blastfromthepast.entity.model.FrigidornisModel;

public class FrigidornisRenderer extends MobRenderer<FrigidornisEntity, FrigidornisModel>
{
	public FrigidornisRenderer(Context pContext)
	{
		super(pContext, new FrigidornisModel(pContext.bakeLayer(FrigidornisModel.LAYER_LOCATION)), 0.5F);
	}

	@Override
	public ResourceLocation getTextureLocation(FrigidornisEntity pEntity)
	{
		return BlastFromThePast.location("textures/entity/frigidornis.png");
	}
}
