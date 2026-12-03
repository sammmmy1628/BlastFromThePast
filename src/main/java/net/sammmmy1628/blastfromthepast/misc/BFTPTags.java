package net.sammmmy1628.blastfromthepast.misc;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;

public class BFTPTags 
{
	public static TagKey<Item> createItem(String name) 
	{
		return ItemTags.create(ResourceLocation.fromNamespaceAndPath(BlastFromThePast.MOD_ID, name));
	}
	
	public static TagKey<Block> createBlock(String name) 
	{
		return BlockTags.create(ResourceLocation.fromNamespaceAndPath(BlastFromThePast.MOD_ID, name));
	}
	
	public static TagKey<EntityType<?>> createEntityType(String name)
	{
		return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(BlastFromThePast.MOD_ID, name));
	}
}
