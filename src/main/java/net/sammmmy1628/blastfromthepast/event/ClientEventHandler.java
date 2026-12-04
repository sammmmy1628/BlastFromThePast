package net.sammmmy1628.blastfromthepast.event;

import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.api.client.renderer.NoneRenderer;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.entity.BFTPEntities;
import net.sammmmy1628.blastfromthepast.entity.model.BabyBurrelModel;
import net.sammmmy1628.blastfromthepast.entity.model.BabyCrownocerosModel;
import net.sammmmy1628.blastfromthepast.entity.model.BabyFrostomperModel;
import net.sammmmy1628.blastfromthepast.entity.model.BabyGlacerosModel;
import net.sammmmy1628.blastfromthepast.entity.model.BabyPsychoBearModel;
import net.sammmmy1628.blastfromthepast.entity.model.BabySnowdoModel;
import net.sammmmy1628.blastfromthepast.entity.model.BabySpeartoothTigerModel;
import net.sammmmy1628.blastfromthepast.entity.model.BurrelModel;
import net.sammmmy1628.blastfromthepast.entity.model.ColdfishModel;
import net.sammmmy1628.blastfromthepast.entity.model.ColdfryModel;
import net.sammmmy1628.blastfromthepast.entity.model.CrownocerosModel;
import net.sammmmy1628.blastfromthepast.entity.model.FrigidornisModel;
import net.sammmmy1628.blastfromthepast.entity.model.FrostomperModel;
import net.sammmmy1628.blastfromthepast.entity.model.GlacerosModel;
import net.sammmmy1628.blastfromthepast.entity.model.MothroraModel;
import net.sammmmy1628.blastfromthepast.entity.model.PsychoBearModel;
import net.sammmmy1628.blastfromthepast.entity.model.SnowdoModel;
import net.sammmmy1628.blastfromthepast.entity.model.SpeartoothTigerModel;
import net.sammmmy1628.blastfromthepast.entity.renderer.BurrelRenderer;
import net.sammmmy1628.blastfromthepast.entity.renderer.ColdfishRenderer;
import net.sammmmy1628.blastfromthepast.entity.renderer.CrownocerosRenderer;
import net.sammmmy1628.blastfromthepast.entity.renderer.FrigidornisRenderer;
import net.sammmmy1628.blastfromthepast.entity.renderer.FrostomperRenderer;
import net.sammmmy1628.blastfromthepast.entity.renderer.GlacerosRenderer;
import net.sammmmy1628.blastfromthepast.entity.renderer.MothroraRenderer;
import net.sammmmy1628.blastfromthepast.entity.renderer.PsychoBearRenderer;
import net.sammmmy1628.blastfromthepast.entity.renderer.SnowdoRenderer;
import net.sammmmy1628.blastfromthepast.entity.renderer.SpeartoothTigerRenderer;

@Mod.EventBusSubscriber(modid = BlastFromThePast.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEventHandler 
{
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
        event.registerLayerDefinition(BurrelModel.LAYER_LOCATION, BurrelModel::createBodyLayer);
        event.registerLayerDefinition(BabyBurrelModel.LAYER_LOCATION, BabyBurrelModel::createBodyLayer);
        event.registerLayerDefinition(MothroraModel.LAYER_LOCATION, MothroraModel::createBodyLayer);
        event.registerLayerDefinition(SnowdoModel.LAYER_LOCATION, SnowdoModel::createBodyLayer);
        event.registerLayerDefinition(BabySnowdoModel.LAYER_LOCATION, BabySnowdoModel::createBodyLayer);
        event.registerLayerDefinition(ColdfishModel.LAYER_LOCATION, ColdfishModel::createBodyLayer);
        event.registerLayerDefinition(ColdfryModel.LAYER_LOCATION, ColdfryModel::createBodyLayer);
        event.registerLayerDefinition(FrigidornisModel.LAYER_LOCATION, FrigidornisModel::createBodyLayer);
        event.registerLayerDefinition(GlacerosModel.LAYER_LOCATION, GlacerosModel::createBodyLayer);
        event.registerLayerDefinition(BabyGlacerosModel.LAYER_LOCATION, BabyGlacerosModel::createBodyLayer);
        event.registerLayerDefinition(SpeartoothTigerModel.LAYER_LOCATION, SpeartoothTigerModel::createBodyLayer);
        event.registerLayerDefinition(BabySpeartoothTigerModel.LAYER_LOCATION, BabySpeartoothTigerModel::createBodyLayer);
        event.registerLayerDefinition(PsychoBearModel.LAYER_LOCATION, PsychoBearModel::createBodyLayer);
        event.registerLayerDefinition(BabyPsychoBearModel.LAYER_LOCATION, BabyPsychoBearModel::createBodyLayer);
        event.registerLayerDefinition(CrownocerosModel.LAYER_LOCATION, CrownocerosModel::createBodyLayer);
        event.registerLayerDefinition(BabyCrownocerosModel.LAYER_LOCATION, BabyCrownocerosModel::createBodyLayer);
        event.registerLayerDefinition(FrostomperModel.LAYER_LOCATION, FrostomperModel::createBodyLayer);
        event.registerLayerDefinition(BabyFrostomperModel.LAYER_LOCATION, BabyFrostomperModel::createBodyLayer);
    }
    
    @SubscribeEvent
    public static void onRegisterEntityRenderers(EntityRenderersEvent.RegisterRenderers event)
    {
    	event.registerEntityRenderer(BFTPEntities.CAMERA_SHAKE.get(), NoneRenderer::new);
        event.registerEntityRenderer(BFTPEntities.SNOWDO.get(), SnowdoRenderer::new);
        event.registerEntityRenderer(BFTPEntities.THROWN_SNOWDO_EGG.get(), ThrownItemRenderer::new);
        event.registerEntityRenderer(BFTPEntities.BURREL.get(), BurrelRenderer::new);
        event.registerEntityRenderer(BFTPEntities.MOTHRORA.get(), MothroraRenderer::new);
        event.registerEntityRenderer(BFTPEntities.COLDFISH.get(), ColdfishRenderer::new);
        event.registerEntityRenderer(BFTPEntities.FRIGIDORNIS.get(), FrigidornisRenderer::new);
        event.registerEntityRenderer(BFTPEntities.GLACEROS.get(), GlacerosRenderer::new);
        event.registerEntityRenderer(BFTPEntities.SPEARTOOTH_TIGER.get(), SpeartoothTigerRenderer::new);
        event.registerEntityRenderer(BFTPEntities.PSYCHO_BEAR.get(), PsychoBearRenderer::new);
        event.registerEntityRenderer(BFTPEntities.CROWNOCEROS.get(), CrownocerosRenderer::new);
        event.registerEntityRenderer(BFTPEntities.FROSTOMPER.get(), FrostomperRenderer::new);
    }
}
