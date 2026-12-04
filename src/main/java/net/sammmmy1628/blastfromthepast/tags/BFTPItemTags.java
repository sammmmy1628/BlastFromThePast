package net.sammmmy1628.blastfromthepast.tags;

import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;

public class BFTPItemTags 
{
	public static final TagKey<Item> CEDAR_LOGS = create("cedar_logs");
	
	public static TagKey<Item> create(String name) 
	{
		return ItemTags.create(BlastFromThePast.location(name));
	}
}
