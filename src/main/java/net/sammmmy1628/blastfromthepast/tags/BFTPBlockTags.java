package net.sammmmy1628.blastfromthepast.tags;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;

public class BFTPBlockTags 
{
	public static final TagKey<Block> CEDAR_LOGS = create("cedar_logs");
	
	public static TagKey<Block> create(String name) 
	{
		return BlockTags.create(BlastFromThePast.location(name));
	}
}
