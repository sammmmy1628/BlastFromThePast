package net.sammmmy1628.blastfromthepast.world;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;

public class BFTPPlacedFeatures
{
	public static final ResourceKey<PlacedFeature> CEDAR_TREE = create("cedar_tree");
	public static final ResourceKey<PlacedFeature> PERMAFROST_BOULDERS = create("permafrost_boulders");

	public static void bootstrap(BootstapContext<PlacedFeature> context)
	{
		HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

		Holder<ConfiguredFeature<?, ?>> cedarTree = configuredFeatures.getOrThrow(BFTPConfiguredFeatures.CEDAR_TREE);
		PlacementUtils.register(context, CEDAR_TREE, cedarTree, VegetationPlacements.treePlacement(RarityFilter.onAverageOnceEvery(1), BFTPBlocks.CEDAR_CONE.get()));

		Holder<ConfiguredFeature<?, ?>> boulders = configuredFeatures.getOrThrow(BFTPConfiguredFeatures.PERMAFROST_BOULDERS);
		PlacementUtils.register(context, PERMAFROST_BOULDERS, boulders, RarityFilter.onAverageOnceEvery(3), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP_WORLD_SURFACE, BiomeFilter.biome());
	}

	public static ResourceKey<PlacedFeature> create(String name)
	{
		return ResourceKey.create(Registries.PLACED_FEATURE, BlastFromThePast.location(name));
	}
}
