package net.sammmmy1628.blastfromthepast.entity.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.sammmmy1628.blastfromthepast.entity.living.PsychoBearEntity;
import net.sammmmy1628.blastfromthepast.entity.model.BabyPsychoBearModel;
import net.sammmmy1628.blastfromthepast.entity.model.PsychoBearModel;

public class PsychoBearRenderer extends AbstractBFTPAnimalRenderer<PsychoBearEntity>
{
	public PsychoBearRenderer(Context pContext)
	{
		super(pContext, "psycho_bear", new PsychoBearModel(pContext.bakeLayer(PsychoBearModel.LAYER_LOCATION)), new BabyPsychoBearModel(pContext.bakeLayer(BabyPsychoBearModel.LAYER_LOCATION)), 0.5F);
	}
}
