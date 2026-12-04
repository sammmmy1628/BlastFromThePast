package net.sammmmy1628.blastfromthepast.world;

import java.util.List;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.BlockPileConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLeavesDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.world.foliageplacer.CedarFoliagePlacer;

public class BFTPConfiguredFeatures
{
	public static final ResourceKey<ConfiguredFeature<?, ?>> CEDAR_TREE = create("cedar_tree");
	public static final ResourceKey<ConfiguredFeature<?, ?>> PERMAFROST_BOULDERS = create("permafrost_boulders");

	public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context)
	{
		FeatureUtils.register(context, CEDAR_TREE, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(BlockStateProvider.simple(BFTPBlocks.CEDAR_LOG.get()), new StraightTrunkPlacer(11, 5, 0), BlockStateProvider.simple(BFTPBlocks.CEDAR_LEAVES.get().defaultBlockState()), new CedarFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0)), new TwoLayersFeatureSize(1, 0, 2)).decorators(List.of(new AttachedToLeavesDecorator(0.14F, 0, 0, BlockStateProvider.simple(BFTPBlocks.CEDAR_CONE.get().defaultBlockState()), 1, List.of(Direction.DOWN)))).build());
		FeatureUtils.register(context, PERMAFROST_BOULDERS, BFTPFeatures.BOULDER.get(), new BlockPileConfiguration(BlockStateProvider.simple(BFTPBlocks.PERMAFROST.get())));
	}

	public static ResourceKey<ConfiguredFeature<?, ?>> create(String name)
	{
		return ResourceKey.create(Registries.CONFIGURED_FEATURE, BlastFromThePast.location(name));
	}
}
