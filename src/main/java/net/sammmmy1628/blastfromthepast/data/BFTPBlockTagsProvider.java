package net.sammmmy1628.blastfromthepast.data;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.misc.BFTPBlockFamilies;
import net.sammmmy1628.blastfromthepast.tags.BFTPBlockTags;

public class BFTPBlockTagsProvider extends BlockTagsProvider
{
	public BFTPBlockTagsProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper)
	{
		super(output, lookupProvider, BlastFromThePast.MOD_ID, existingFileHelper);
	}

	@Override
	protected void addTags(Provider pProvider)
	{
		this.tag(BFTPBlockTags.CEDAR_LOGS).add(BFTPBlocks.CEDAR_LOG.get(), BFTPBlocks.CEDAR_WOOD.get(), BFTPBlocks.STRIPPED_CEDAR_LOG.get(), BFTPBlocks.STRIPPED_CEDAR_WOOD.get());
		
		this.addFamily(BlockTags.MINEABLE_WITH_AXE, BFTPBlockFamilies.CEDAR_PLANKS);
		this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(BFTPBlocks.PERMAFROST.get());
	}
	
	public void addFamily(TagKey<Block> tag, BlockFamily family)
	{
		family.getVariants().values().forEach(t -> 
		{
			this.tag(tag).add(t);
		});
	}
}
