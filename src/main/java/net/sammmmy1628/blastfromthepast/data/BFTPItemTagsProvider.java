package net.sammmmy1628.blastfromthepast.data;

import java.util.concurrent.CompletableFuture;

import com.teamabnormals.blueprint.core.data.server.tags.BlueprintItemTagsProvider;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.tags.BFTPBlockTags;
import net.sammmmy1628.blastfromthepast.tags.BFTPItemTags;

public class BFTPItemTagsProvider extends BlueprintItemTagsProvider
{
	public BFTPItemTagsProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, CompletableFuture<TagLookup<Block>> tagLookup, ExistingFileHelper fileHelper)
	{
		super(BlastFromThePast.MOD_ID, output, lookupProvider, tagLookup, fileHelper);
	}
	
	@Override
	protected void addTags(Provider pProvider)
	{
		this.copy(BFTPBlockTags.CEDAR_LOGS, BFTPItemTags.CEDAR_LOGS);
	}
}
