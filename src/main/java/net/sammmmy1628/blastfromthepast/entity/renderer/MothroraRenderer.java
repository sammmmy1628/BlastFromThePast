package net.sammmmy1628.blastfromthepast.entity.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.entity.living.MothroraEntity;
import net.sammmmy1628.blastfromthepast.entity.model.MothroraModel;

public class MothroraRenderer extends MobRenderer<MothroraEntity, MothroraModel>
{
	public MothroraRenderer(Context pContext)
	{
		super(pContext, new MothroraModel(pContext.bakeLayer(MothroraModel.LAYER_LOCATION)), 0.0F);
	}

	@Override
	public ResourceLocation getTextureLocation(MothroraEntity pEntity)
	{
		return BlastFromThePast.location("textures/entity/mothrora.png");
	}
}
