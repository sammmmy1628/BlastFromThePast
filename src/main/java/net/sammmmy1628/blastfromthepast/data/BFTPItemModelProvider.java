package net.sammmmy1628.blastfromthepast.data;

import com.teamabnormals.blueprint.core.data.client.BlueprintItemModelProvider;

import net.minecraft.data.PackOutput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.item.BFTPItems;

public class BFTPItemModelProvider extends BlueprintItemModelProvider
{
	public BFTPItemModelProvider(PackOutput output, ExistingFileHelper helper)
	{
		super(output, BlastFromThePast.MOD_ID, helper);
	}

	@Override
	protected void registerModels()
	{
		this.item(BFTPBlocks.CEDAR_CONE, "generated");
		for(RegistryObject<Item> item : BFTPItems.ITEMS.getEntries()) 
		{
			if(item.get() instanceof SpawnEggItem spawnEgg)
			{
				this.withExistingParent(name(spawnEgg), "item/template_spawn_egg");
			}
			else if(!(item.get() instanceof BlockItem))
			{
				this.item(item, "generated");
			}
		}
	}
}
