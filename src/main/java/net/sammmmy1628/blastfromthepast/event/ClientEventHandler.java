package net.sammmmy1628.blastfromthepast.event;

import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.api.client.renderer.NoneRenderer;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.entity.BFTPEntities;
import net.sammmmy1628.blastfromthepast.entity.model.BabyFrostomperModel;
import net.sammmmy1628.blastfromthepast.entity.model.BabySnowdoModel;
import net.sammmmy1628.blastfromthepast.entity.model.FrostomperModel;
import net.sammmmy1628.blastfromthepast.entity.model.SnowdoModel;
import net.sammmmy1628.blastfromthepast.entity.renderer.FrostomperRenderer;
import net.sammmmy1628.blastfromthepast.entity.renderer.SnowdoRenderer;

@Mod.EventBusSubscriber(modid = BlastFromThePast.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEventHandler 
{
    @SuppressWarnings("removal")
	@SubscribeEvent
    public static void onFMLClientSetup(FMLClientSetupEvent event)
    {
    	event.enqueueWork(() -> 
    	{
            ItemBlockRenderTypes.setRenderLayer(BFTPBlocks.GELIMELON_STEM.get(), RenderType.cutout());
    	});
    }
    
	@SubscribeEvent
	public static void onRegisterBlockColorHandlers(RegisterColorHandlersEvent.Block event)
	{
		event.register((pState, pLevel, pPos, pTintIndex) -> 
		{
			return pLevel != null && pPos != null ? BiomeColors.getAverageGrassColor(pLevel, pPos) : GrassColor.getDefaultColor();
		}, BFTPBlocks.GLACIAL_GRASS.get());
		event.register((pState, pLevel, pPos, pTintIndex) ->
		{
			return pState != null && pLevel != null ? BiomeColors.getAverageGrassColor(pLevel, pState.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER ? pPos.below() : pPos) : GrassColor.getDefaultColor();
		}, BFTPBlocks.TALL_GLACIAL_GRASS.get());
	}
    
    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        event.registerLayerDefinition(SnowdoModel.LAYER_LOCATION, SnowdoModel::createBodyLayer);
        event.registerLayerDefinition(BabySnowdoModel.LAYER_LOCATION, BabySnowdoModel::createBodyLayer);
        event.registerLayerDefinition(FrostomperModel.LAYER_LOCATION, FrostomperModel::createBodyLayer);
        event.registerLayerDefinition(BabyFrostomperModel.LAYER_LOCATION, BabyFrostomperModel::createBodyLayer);
    }
    
    @SubscribeEvent
    public static void onRegisterEntityRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
    	event.registerEntityRenderer(BFTPEntities.CAMERA_SHAKE.get(), NoneRenderer::new);
        event.registerEntityRenderer(BFTPEntities.SNOWDO.get(), SnowdoRenderer::new);
        event.registerEntityRenderer(BFTPEntities.THROWN_SNOWDO_EGG.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(BFTPEntities.FROSTOMPER.get(), FrostomperRenderer::new);
    }
}
