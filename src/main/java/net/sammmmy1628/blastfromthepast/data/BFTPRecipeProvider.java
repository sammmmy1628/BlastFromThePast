package net.sammmmy1628.blastfromthepast.data;

import java.util.function.Consumer;

import com.teamabnormals.blueprint.core.data.server.BlueprintRecipeProvider;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.misc.BFTPBlockFamilies;
import net.sammmmy1628.blastfromthepast.tags.BFTPItemTags;

public class BFTPRecipeProvider extends BlueprintRecipeProvider
{
	public BFTPRecipeProvider(PackOutput output)
	{
		super(BlastFromThePast.MOD_ID, output);
	}
	
	@Override
	public void buildRecipes(Consumer<FinishedRecipe> consumer)
	{
		generateRecipes(consumer, BFTPBlockFamilies.CEDAR_PLANKS);
		planksFromLogs(consumer, BFTPBlocks.CEDAR_PLANKS.get(), BFTPItemTags.CEDAR_LOGS, 4);
		woodFromLogs(consumer, BFTPBlocks.CEDAR_WOOD.get(), BFTPBlocks.CEDAR_LOG.get());
		woodFromLogs(consumer, BFTPBlocks.STRIPPED_CEDAR_WOOD.get(), BFTPBlocks.STRIPPED_CEDAR_LOG.get());
		hangingSign(consumer, BFTPBlocks.CEDAR_HANGING_SIGN.get(), BFTPBlocks.STRIPPED_CEDAR_LOG.get());
	}
}
