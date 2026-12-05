package net.sammmmy1628.blastfromthepast.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.entity.living.AbstractBFTPAnimal;

public abstract class AbstractBFTPAnimalRenderer<T extends AbstractBFTPAnimal> extends MobRenderer<T, HierarchicalModel<T>>
{
	protected final String name;
	protected final HierarchicalModel<T> adultModel;
	protected final HierarchicalModel<T> babyModel;
	
	public AbstractBFTPAnimalRenderer(Context pContext, String name, HierarchicalModel<T> pModel, HierarchicalModel<T> babyModel, float pShadowRadius)
	{
		super(pContext, pModel, pShadowRadius);
		this.name = name;
		this.adultModel = pModel;
		this.babyModel = babyModel;
	}
	
	@Override
	public void render(T pEntity, float pEntityYaw, float pPartialTicks, PoseStack pPoseStack, MultiBufferSource pBuffer, int pPackedLight)
	{
		this.model = pEntity.isBaby() ? this.babyModel : this.adultModel;
		super.render(pEntity, pEntityYaw, pPartialTicks, pPoseStack, pBuffer, pPackedLight);
	}
	
	@Override
	public ResourceLocation getTextureLocation(T pEntity) 
	{
		String path = "textures/entity/";
		String name = pEntity.isBaby() ? "baby_" + this.name : this.name;
		return BlastFromThePast.location(path + name + ".png");
	}
}
