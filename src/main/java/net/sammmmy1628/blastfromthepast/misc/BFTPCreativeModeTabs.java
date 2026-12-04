package net.sammmmy1628.blastfromthepast.misc;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.item.BFTPItems;

public class BFTPCreativeModeTabs 
{
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BlastFromThePast.MOD_ID);

    public static final RegistryObject<CreativeModeTab> BLAST_FROM_THE_PAST = CREATIVE_MODE_TABS.register(BlastFromThePast.MOD_ID, () -> CreativeModeTab.builder()
    		.title(Component.translatable("itemGroup.blastfromthepast"))
    		.icon(() -> new ItemStack(BFTPBlocks.CEDAR_LOG.get()))
    		.displayItems((enabledFeatures, output) -> 
    		{
    			for(RegistryObject<Item> item : BFTPItems.ITEMS.getEntries())
    			{
    				output.accept(item.get());
    			}
    		}).build());
}
