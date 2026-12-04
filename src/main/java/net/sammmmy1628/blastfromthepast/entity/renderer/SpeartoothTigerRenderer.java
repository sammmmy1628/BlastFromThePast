package net.sammmmy1628.blastfromthepast.entity.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.sammmmy1628.blastfromthepast.entity.living.SpeartoothTigerEntity;
import net.sammmmy1628.blastfromthepast.entity.model.BabySpeartoothTigerModel;
import net.sammmmy1628.blastfromthepast.entity.model.SpeartoothTigerModel;

public class SpeartoothTigerRenderer extends AbstractBFTPAnimalRenderer<SpeartoothTigerEntity>
{
	public SpeartoothTigerRenderer(Context pContext)
	{
		super(pContext, "speartooth_tiger", new SpeartoothTigerModel(pContext.bakeLayer(SpeartoothTigerModel.LAYER_LOCATION)), new BabySpeartoothTigerModel(pContext.bakeLayer(BabySpeartoothTigerModel.LAYER_LOCATION)), 0.5F);
	}
}
