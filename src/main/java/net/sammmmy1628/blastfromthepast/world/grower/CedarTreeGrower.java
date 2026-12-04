package net.sammmmy1628.blastfromthepast.world.grower;

import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.sammmmy1628.blastfromthepast.world.BFTPConfiguredFeatures;

public class CedarTreeGrower extends AbstractTreeGrower
{
	@Override
	protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource pRandom, boolean pHasFlowers)
	{
		return BFTPConfiguredFeatures.CEDAR_TREE;
	}
}
