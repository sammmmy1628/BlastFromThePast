package net.sammmmy1628.blastfromthepast.entity.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.sammmmy1628.blastfromthepast.entity.living.GlacerosEntity;
import net.sammmmy1628.blastfromthepast.entity.model.BabyGlacerosModel;
import net.sammmmy1628.blastfromthepast.entity.model.GlacerosModel;

public class GlacerosRenderer extends AbstractBFTPAnimalRenderer<GlacerosEntity>
{
	public GlacerosRenderer(Context pContext)
	{
		super(pContext, "glaceros", new GlacerosModel(pContext.bakeLayer(GlacerosModel.LAYER_LOCATION)), new BabyGlacerosModel(pContext.bakeLayer(BabyGlacerosModel.LAYER_LOCATION)), 0.5F);
	}
}
