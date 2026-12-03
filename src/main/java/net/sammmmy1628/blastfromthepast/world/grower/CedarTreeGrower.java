package net.sammmmy1628.blastfromthepast.world.grower;

import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class CedarTreeGrower extends AbstractTreeGrower
{
	//TODO https://github.com/ZigyTheBird/BlastFromThePast/blob/1.20.1/src/main/java/team/recrafted/blastfromthepast/worldgen/feature/CedarFoliagePlacer.java
	@Override
	protected ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource pRandom, boolean pHasFlowers)
	{
		return TreeFeatures.SPRUCE;
	}
}
