package net.sammmmy1628.blastfromthepast.data;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.tags.EntityTypeTags;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.entity.BFTPEntities;
import net.sammmmy1628.blastfromthepast.tags.BFTPEntityTypeTags;

public class BFTPEntityTypeTagsProvider extends EntityTypeTagsProvider
{
	public BFTPEntityTypeTagsProvider(PackOutput output, CompletableFuture<Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper)
	{
		super(output, lookupProvider, BlastFromThePast.MOD_ID, existingFileHelper);
	}

	@Override
	protected void addTags(Provider pProvider)
	{
		//every entities that immune to spine damage from coldfish;
		this.tag(BFTPEntityTypeTags.COLDFISH_PREDATORS).add(BFTPEntities.FRIGIDORNIS.get(), BFTPEntities.PSYCHO_BEAR.get());
		
		//vanilla;
		this.tag(EntityTypeTags.FALL_DAMAGE_IMMUNE).add(BFTPEntities.MOTHRORA.get());
	}
}
