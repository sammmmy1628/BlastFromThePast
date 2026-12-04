package net.sammmmy1628.blastfromthepast;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig.Type;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.block.entity.BFTPBlockEntities;
import net.sammmmy1628.blastfromthepast.config.BFTPConfig;
import net.sammmmy1628.blastfromthepast.entity.BFTPEntities;
import net.sammmmy1628.blastfromthepast.item.BFTPItems;
import net.sammmmy1628.blastfromthepast.misc.BFTPCreativeModeTabs;
import net.sammmmy1628.blastfromthepast.network.BFTPNetwork;
import net.sammmmy1628.blastfromthepast.sound.BFTPSounds;
import net.sammmmy1628.blastfromthepast.world.BFTPFeatures;
import net.sammmmy1628.blastfromthepast.world.BFTPFoliagePlacerTypes;

@Mod(BlastFromThePast.MOD_ID)
public class BlastFromThePast
{
	public static final String MOD_ID = "blastfromthepast";
	
	public BlastFromThePast(FMLJavaModLoadingContext ctx) 
	{
		IEventBus bus = ctx.getModEventBus();

		BFTPItems.ITEMS.register(bus);
		BFTPEntities.ENTITY_TYPES.register(bus);
		BFTPBlocks.BLOCKS.register(bus);
		BFTPBlockEntities.BLOCK_ENTITY_TYPES.register(bus);
		BFTPCreativeModeTabs.CREATIVE_MODE_TABS.register(bus);
		BFTPSounds.SOUNDS.register(bus);
    	BFTPFeatures.FEATURES.register(bus);
    	BFTPFoliagePlacerTypes.FOLIAGE_PLACER_TYPES.register(bus);
		
		BFTPNetwork.registerMessages();
		ctx.registerConfig(Type.COMMON, BFTPConfig.CONFIG_SPEC, "blastfromthepast.toml");
	}
	
	public static ResourceLocation location(String path)
	{
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
