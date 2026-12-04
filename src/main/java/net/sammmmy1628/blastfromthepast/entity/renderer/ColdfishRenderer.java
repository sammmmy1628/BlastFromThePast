package net.sammmmy1628.blastfromthepast.entity.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.sammmmy1628.blastfromthepast.entity.living.ColdfishEntity;
import net.sammmmy1628.blastfromthepast.entity.model.ColdfishModel;
import net.sammmmy1628.blastfromthepast.entity.model.ColdfryModel;

public class ColdfishRenderer extends AbstractBFTPAnimalRenderer<ColdfishEntity>
{
	public ColdfishRenderer(Context pContext)
	{
		super(pContext, "coldfish", new ColdfishModel(pContext.bakeLayer(ColdfishModel.LAYER_LOCATION)), new ColdfryModel(pContext.bakeLayer(ColdfryModel.LAYER_LOCATION)), 0.5F);
	}
}
