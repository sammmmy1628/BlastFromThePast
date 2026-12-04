package net.sammmmy1628.blastfromthepast.entity.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.sammmmy1628.blastfromthepast.entity.living.CrownocerosEntity;
import net.sammmmy1628.blastfromthepast.entity.model.BabyCrownocerosModel;
import net.sammmmy1628.blastfromthepast.entity.model.CrownocerosModel;

public class CrownocerosRenderer extends AbstractBFTPAnimalRenderer<CrownocerosEntity>
{
	public CrownocerosRenderer(Context pContext)
	{
		super(pContext, "crownoceros", new CrownocerosModel(pContext.bakeLayer(CrownocerosModel.LAYER_LOCATION)), new BabyCrownocerosModel(pContext.bakeLayer(BabyCrownocerosModel.LAYER_LOCATION)), 0.5F);
	}
}
