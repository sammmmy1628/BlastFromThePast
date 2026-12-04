package net.sammmmy1628.blastfromthepast.entity.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.sammmmy1628.blastfromthepast.entity.living.CrownocerosEntity;
import net.sammmmy1628.blastfromthepast.entity.model.BabyCrownocerosModel;
import net.sammmmy1628.blastfromthepast.entity.model.BabyPsychoBearModel;
import net.sammmmy1628.blastfromthepast.entity.model.CrownocerosModel;
import net.sammmmy1628.blastfromthepast.entity.model.PsychoBearModel;

public class CrownocerosRenderer extends AbstractBFTPAnimalRenderer<CrownocerosEntity>
{
	public CrownocerosRenderer(Context pContext)
	{
		super(pContext, "crownoceros", new CrownocerosModel(pContext.bakeLayer(PsychoBearModel.LAYER_LOCATION)), new BabyCrownocerosModel(pContext.bakeLayer(BabyPsychoBearModel.LAYER_LOCATION)), 0.5F);
	}
}
