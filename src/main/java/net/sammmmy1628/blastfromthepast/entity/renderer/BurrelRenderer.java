package net.sammmmy1628.blastfromthepast.entity.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.sammmmy1628.blastfromthepast.entity.living.BurrelEntity;
import net.sammmmy1628.blastfromthepast.entity.model.BabyBurrelModel;
import net.sammmmy1628.blastfromthepast.entity.model.BurrelModel;

public class BurrelRenderer extends AbstractBFTPAnimalRenderer<BurrelEntity>
{
	public BurrelRenderer(Context pContext)
	{
		super(pContext, "burrel", new BurrelModel(pContext.bakeLayer(BurrelModel.LAYER_LOCATION)), new BabyBurrelModel(pContext.bakeLayer(BabyBurrelModel.LAYER_LOCATION)), 0.5F);
	}
}
