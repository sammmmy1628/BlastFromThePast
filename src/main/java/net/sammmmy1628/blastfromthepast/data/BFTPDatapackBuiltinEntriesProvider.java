package net.sammmmy1628.blastfromthepast.data;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

import com.teamabnormals.blueprint.core.registry.BlueprintDataPackRegistries;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.world.BFTPBiomeSlices;
import net.sammmmy1628.blastfromthepast.world.BFTPBiomes;
import net.sammmmy1628.blastfromthepast.world.BFTPConfiguredFeatures;
import net.sammmmy1628.blastfromthepast.world.BFTPPlacedFeatures;

public class BFTPDatapackBuiltinEntriesProvider extends DatapackBuiltinEntriesProvider
{
	public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
			.add(Registries.BIOME, BFTPBiomes::bootstrap)
			.add(Registries.CONFIGURED_FEATURE, BFTPConfiguredFeatures::bootstrap)
			.add(Registries.PLACED_FEATURE, BFTPPlacedFeatures::bootstrap)
			.add(BlueprintDataPackRegistries.MODDED_BIOME_SLICES, BFTPBiomeSlices::bootstrap);

	public BFTPDatapackBuiltinEntriesProvider(PackOutput output, CompletableFuture<Provider> provider)
	{
		super(output, provider, BUILDER, Set.of(BlastFromThePast.MOD_ID));
	}
}
