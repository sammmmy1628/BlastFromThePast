package net.sammmmy1628.blastfromthepast.event;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup.Provider;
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
import net.sammmmy1628.blastfromthepast.data.BFTPDatapackBuiltinEntriesProvider;
import net.sammmmy1628.blastfromthepast.entity.BFTPEntities;
import net.sammmmy1628.blastfromthepast.entity.living.FrostomperEntity;
import net.sammmmy1628.blastfromthepast.entity.living.SnowdoEntity;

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
		CompletableFuture<Provider> provider = event.getLookupProvider();
		ExistingFileHelper helper = event.getExistingFileHelper();

		boolean server = event.includeServer();
		boolean client = event.includeClient();
		
    	generator.addProvider(server, new BFTPDatapackBuiltinEntriesProvider(output, provider));
		generator.addProvider(client, new BFTPBlockStateProvider(output, helper));
    }
}
