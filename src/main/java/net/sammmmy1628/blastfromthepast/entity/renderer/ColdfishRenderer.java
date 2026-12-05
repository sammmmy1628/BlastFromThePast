package net.sammmmy1628.blastfromthepast.entity.renderer;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.resources.ResourceLocation;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.entity.living.ColdfishEntity;
import net.sammmmy1628.blastfromthepast.entity.model.ColdfishModel;
import net.sammmmy1628.blastfromthepast.entity.model.ColdfryModel;

public class ColdfishRenderer extends AbstractBFTPAnimalRenderer<ColdfishEntity>
{
	public ColdfishRenderer(Context pContext)
	{
		super(pContext, "coldfish", new ColdfishModel(pContext.bakeLayer(ColdfishModel.LAYER_LOCATION)), new ColdfryModel(pContext.bakeLayer(ColdfryModel.LAYER_LOCATION)), 0.5F);
	}
	
	@Override
	public ResourceLocation getTextureLocation(ColdfishEntity pEntity)
	{
		//no variant for baby;
		if(pEntity.isBaby())
		{
			return BlastFromThePast.location("textures/entity/coldfry.png");
		}
		String name = "textures/entity/" + this.name;
		ColdfishEntity.Variant variant = pEntity.getVariant();
		return BlastFromThePast.location(name + "_" + variant.getName() + ".png");
	}
}