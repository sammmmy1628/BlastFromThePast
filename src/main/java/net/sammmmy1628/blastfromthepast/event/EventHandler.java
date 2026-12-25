package net.sammmmy1628.blastfromthepast.event;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.block.entity.BFTPBlockEntities;
import net.sammmmy1628.blastfromthepast.data.BFTPBlockStateProvider;
import net.sammmmy1628.blastfromthepast.data.BFTPBlockTagsProvider;
import net.sammmmy1628.blastfromthepast.data.BFTPDatapackBuiltinEntriesProvider;
import net.sammmmy1628.blastfromthepast.data.BFTPEntityTypeTagsProvider;
import net.sammmmy1628.blastfromthepast.data.BFTPItemModelProvider;
import net.sammmmy1628.blastfromthepast.data.BFTPItemTagsProvider;
import net.sammmmy1628.blastfromthepast.data.BFTPLootTableProvider;
import net.sammmmy1628.blastfromthepast.data.BFTPRecipeProvider;
import net.sammmmy1628.blastfromthepast.entity.BFTPEntities;
import net.sammmmy1628.blastfromthepast.entity.living.BurrelEntity;
import net.sammmmy1628.blastfromthepast.entity.living.ColdfishEntity;
import net.sammmmy1628.blastfromthepast.entity.living.CrownocerosEntity;
import net.sammmmy1628.blastfromthepast.entity.living.FrigidornisEntity;
import net.sammmmy1628.blastfromthepast.entity.living.FrostomperEntity;
import net.sammmmy1628.blastfromthepast.entity.living.GlacerosEntity;
import net.sammmmy1628.blastfromthepast.entity.living.MothroraEntity;
import net.sammmmy1628.blastfromthepast.entity.living.PsychoBearEntity;
import net.sammmmy1628.blastfromthepast.entity.living.SnowdoEntity;
import net.sammmmy1628.blastfromthepast.entity.living.SpeartoothTigerEntity;

@Mod.EventBusSubscriber(modid = BlastFromThePast.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class EventHandler 
{
	@SubscribeEvent
	public static void onFMLCommonSetup(FMLCommonSetupEvent event)
	{
		event.enqueueWork(() -> 
		{
            BFTPBlockEntities.init();
		});
	}
	
    @SubscribeEvent
    public static void onEntityAttributeCreation(EntityAttributeCreationEvent event) 
    {
        event.put(BFTPEntities.SNOWDO.get(), SnowdoEntity.createAttributes().build());
        event.put(BFTPEntities.BURREL.get(), BurrelEntity.createAttributes().build());
        event.put(BFTPEntities.MOTHRORA.get(), MothroraEntity.createAttributes().build());
        event.put(BFTPEntities.COLDFISH.get(), ColdfishEntity.createAttributes().build());
        event.put(BFTPEntities.FRIGIDORNIS.get(), FrigidornisEntity.createAttributes().build());
        event.put(BFTPEntities.GLACEROS.get(), GlacerosEntity.createAttributes().build());
        event.put(BFTPEntities.SPEARTOOTH_TIGER.get(), SpeartoothTigerEntity.createAttributes().build());
        event.put(BFTPEntities.PSYCHO_BEAR.get(), PsychoBearEntity.createAttributes().build());
        event.put(BFTPEntities.CROWNOCEROS.get(), CrownocerosEntity.createAttributes().build());
        event.put(BFTPEntities.FROSTOMPER.get(), FrostomperEntity.createAttributes().build());
    }
    
    @SubscribeEvent
    public static void onSpawnPlacementRegister(SpawnPlacementRegisterEvent event)
    {
    	
    }
    
    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event)
    {
		DataGenerator generator = event.getGenerator();
		PackOutput output = generator.getPackOutput();
		CompletableFuture<HolderLookup.Provider> registries = event.getLookupProvider();
		ExistingFileHelper helper = event.getExistingFileHelper();

		boolean client = event.includeClient();
		boolean server = event.includeServer();

		//client;
		generator.addProvider(client, new BFTPBlockStateProvider(output, helper));
		generator.addProvider(client, new BFTPItemModelProvider(output, helper));
		
		//server;
		BFTPBlockTagsProvider blockTags = new BFTPBlockTagsProvider(output, registries, helper);
		generator.addProvider(server, blockTags);
		generator.addProvider(server, new BFTPItemTagsProvider(output, registries, blockTags.contentsGetter(), helper));
		generator.addProvider(server, new BFTPEntityTypeTagsProvider(output, registries, helper));
    	generator.addProvider(server, new BFTPDatapackBuiltinEntriesProvider(output, registries));
		generator.addProvider(server, new BFTPRecipeProvider(output));
		generator.addProvider(server, new BFTPLootTableProvider(output));
    }
}
