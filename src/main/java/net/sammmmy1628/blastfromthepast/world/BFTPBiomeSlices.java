package net.sammmmy1628.blastfromthepast.world;

import static net.sammmmy1628.blastfromthepast.world.BFTPBiomes.*;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import com.mojang.datafixers.util.Pair;
import com.teamabnormals.blueprint.common.world.modification.ModdedBiomeSlice;
import com.teamabnormals.blueprint.core.registry.BlueprintBiomes;
import com.teamabnormals.blueprint.core.registry.BlueprintDataPackRegistries;
import com.teamabnormals.blueprint.core.util.BiomeUtil.MultiNoiseModdedBiomeProvider;

import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.dimension.LevelStem;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;

//https://github.com/team-abnormals/environmental/blob/1.20.x/src/main/java/com/teamabnormals/environmental/core/data/server/modifiers/EnvironmentalBiomeSlices.java
public class BFTPBiomeSlices
{
	public static final ResourceKey<ModdedBiomeSlice> FROSTBITE_FOREST_SLICE = create("frostbite_forest");

	public static final ResourceKey<Biome> FROSTBITE_FOREST_AREA = BFTPBiomes.create("frostbite_forest_area");

	public static void bootstrap(BootstapContext<ModdedBiomeSlice> context)
	{
		List<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> entries = new ArrayList<>();
		BFTPBiomeBuilder builder = new BFTPBiomeBuilder();
		builder.addBiomes(entries::add);

		context.register(FROSTBITE_FOREST_SLICE, new ModdedBiomeSlice(10, MultiNoiseModdedBiomeProvider.builder().biomes(entries::forEach).area(FROSTBITE_FOREST_AREA, FROSTBITE_FOREST).build(), LevelStem.OVERWORLD));
	}

	public static ResourceKey<ModdedBiomeSlice> create(String name)
	{
		return ResourceKey.create(BlueprintDataPackRegistries.MODDED_BIOME_SLICES, ResourceLocation.fromNamespaceAndPath(BlastFromThePast.MOD_ID, name));
	}

	@SuppressWarnings("unchecked")
	private static final class BFTPBiomeBuilder
	{
		private final Climate.Parameter FULL_RANGE = Climate.Parameter.span(-1.0F, 1.0F);
		private final Climate.Parameter[] temperatures = new Climate.Parameter[] { Climate.Parameter.span(-1.0F, -0.45F), Climate.Parameter.span(-0.45F, -0.15F), Climate.Parameter.span(-0.15F, 0.2F), Climate.Parameter.span(0.2F, 0.55F), Climate.Parameter.span(0.55F, 1.0F) };
		private final Climate.Parameter[] humidities = new Climate.Parameter[] { Climate.Parameter.span(-1.0F, -0.35F), Climate.Parameter.span(-0.35F, -0.1F), Climate.Parameter.span(-0.1F, 0.1F), Climate.Parameter.span(0.1F, 0.3F), Climate.Parameter.span(0.3F, 1.0F) };
		private final Climate.Parameter[] erosions = new Climate.Parameter[] { Climate.Parameter.span(-1.0F, -0.78F), Climate.Parameter.span(-0.78F, -0.375F), Climate.Parameter.span(-0.375F, -0.2225F), Climate.Parameter.span(-0.2225F, 0.05F), Climate.Parameter.span(0.05F, 0.45F), Climate.Parameter.span(0.45F, 0.55F), Climate.Parameter.span(0.55F, 1.0F) };
		private final Climate.Parameter FROZEN_RANGE = this.temperatures[0];
		private final Climate.Parameter UNFROZEN_RANGE = Climate.Parameter.span(this.temperatures[1], this.temperatures[4]);
		private final Climate.Parameter mushroomFieldsContinentalness = Climate.Parameter.span(-1.2F, -1.05F);
		private final Climate.Parameter deepOceanContinentalness = Climate.Parameter.span(-1.05F, -0.455F);
		private final Climate.Parameter oceanContinentalness = Climate.Parameter.span(-0.455F, -0.19F);
		private final Climate.Parameter coastContinentalness = Climate.Parameter.span(-0.19F, -0.11F);
		private final Climate.Parameter inlandContinentalness = Climate.Parameter.span(-0.11F, 0.55F);
		private final Climate.Parameter nearInlandContinentalness = Climate.Parameter.span(-0.11F, 0.03F);
		private final Climate.Parameter midInlandContinentalness = Climate.Parameter.span(0.03F, 0.3F);
		private final Climate.Parameter farInlandContinentalness = Climate.Parameter.span(0.3F, 1.0F);
		private final ResourceKey<Biome> VANILLA = BlueprintBiomes.ORIGINAL_SOURCE_MARKER;
		private final ResourceKey<Biome>[][] OCEANS = new ResourceKey[][] { { this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA }, { this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA } };
		private final ResourceKey<Biome>[][] MIDDLE_BIOMES = new ResourceKey[][] { { this.VANILLA, this.VANILLA, this.VANILLA, FROSTBITE_FOREST_AREA, this.VANILLA }, { this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA }, { this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA },
				{ this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA }, { this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA } };
		private final ResourceKey<Biome>[][] MIDDLE_BIOMES_VARIANT = new ResourceKey[][] { { this.VANILLA, null, FROSTBITE_FOREST_AREA, null, null }, { null, null, null, null, this.VANILLA }, { null, null, null, null, null }, { null, null, null, null, null }, { null, null, null, null, null } };
		private final ResourceKey<Biome>[][] PLATEAU_BIOMES = new ResourceKey[][] { { this.VANILLA, this.VANILLA, this.VANILLA, FROSTBITE_FOREST_AREA, FROSTBITE_FOREST_AREA }, { this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA }, { this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA },
				{ this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA }, { this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA } };
		private final ResourceKey<Biome>[][] PLATEAU_BIOMES_VARIANT = new ResourceKey[][] { { null, null, null, null, null }, { null, null, null, this.VANILLA, null }, { null, null, this.VANILLA, this.VANILLA, null }, { null, null, null, null, null }, { null, null, null, null, null } };
		private final ResourceKey<Biome>[][] SHATTERED_BIOMES = new ResourceKey[][] { { this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA }, { this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA }, { this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA, this.VANILLA }, { null, null, null, null, null },
				{ null, null, null, null, null } };

		protected void addBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pKey)
		{
			this.addOffCoastBiomes(pKey);
			this.addInlandBiomes(pKey);
			this.addUndergroundBiomes(pKey);
		}

		private void addOffCoastBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pConsumer)
		{
			this.addSurfaceBiome(pConsumer, this.FULL_RANGE, this.FULL_RANGE, this.mushroomFieldsContinentalness, this.FULL_RANGE, this.FULL_RANGE, 0.0F, this.VANILLA);

			for(int i = 0; i < this.temperatures.length; ++i)
			{
				Climate.Parameter climate$parameter = this.temperatures[i];
				this.addSurfaceBiome(pConsumer, climate$parameter, this.FULL_RANGE, this.deepOceanContinentalness, this.FULL_RANGE, this.FULL_RANGE, 0.0F, this.OCEANS[0][i]);
				this.addSurfaceBiome(pConsumer, climate$parameter, this.FULL_RANGE, this.oceanContinentalness, this.FULL_RANGE, this.FULL_RANGE, 0.0F, this.OCEANS[1][i]);
			}

		}

		private void addInlandBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pConsumer)
		{
			this.addMidSlice(pConsumer, Climate.Parameter.span(-1.0F, -0.93333334F));
			this.addHighSlice(pConsumer, Climate.Parameter.span(-0.93333334F, -0.7666667F));
			this.addPeaks(pConsumer, Climate.Parameter.span(-0.7666667F, -0.56666666F));
			this.addHighSlice(pConsumer, Climate.Parameter.span(-0.56666666F, -0.4F));
			this.addMidSlice(pConsumer, Climate.Parameter.span(-0.4F, -0.26666668F));
			this.addLowSlice(pConsumer, Climate.Parameter.span(-0.26666668F, -0.05F));
			this.addValleys(pConsumer, Climate.Parameter.span(-0.05F, 0.05F));
			this.addLowSlice(pConsumer, Climate.Parameter.span(0.05F, 0.26666668F));
			this.addMidSlice(pConsumer, Climate.Parameter.span(0.26666668F, 0.4F));
			this.addHighSlice(pConsumer, Climate.Parameter.span(0.4F, 0.56666666F));
			this.addPeaks(pConsumer, Climate.Parameter.span(0.56666666F, 0.7666667F));
			this.addHighSlice(pConsumer, Climate.Parameter.span(0.7666667F, 0.93333334F));
			this.addMidSlice(pConsumer, Climate.Parameter.span(0.93333334F, 1.0F));
		}

		private void addPeaks(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pConsumer, Climate.Parameter pParam)
		{
			for(int i = 0; i < this.temperatures.length; ++i)
			{
				Climate.Parameter climate$parameter = this.temperatures[i];

				for(int j = 0; j < this.humidities.length; ++j)
				{
					Climate.Parameter climate$parameter1 = this.humidities[j];
					ResourceKey<Biome> resourcekey = this.pickMiddleBiome(i, j, pParam);
					ResourceKey<Biome> resourcekey1 = this.pickMiddleBiomeOrBadlandsIfHot(i, j, pParam);
					ResourceKey<Biome> resourcekey2 = this.pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(i, j, pParam);
					ResourceKey<Biome> resourcekey3 = this.pickPlateauBiome(i, j, pParam);
					ResourceKey<Biome> resourcekey4 = this.pickShatteredBiome(i, j, pParam);
					ResourceKey<Biome> resourcekey5 = this.maybePickWindsweptSavannaBiome(i, j, pParam, resourcekey4);
					ResourceKey<Biome> resourcekey6 = this.pickPeakBiome(i, j, pParam);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.coastContinentalness, this.farInlandContinentalness), this.erosions[0], pParam, 0.0F, resourcekey6);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), this.erosions[1], pParam, 0.0F, resourcekey2);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosions[1], pParam, 0.0F, resourcekey6);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), Climate.Parameter.span(this.erosions[2], this.erosions[3]), pParam, 0.0F, resourcekey);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosions[2], pParam, 0.0F, resourcekey3);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.midInlandContinentalness, this.erosions[3], pParam, 0.0F, resourcekey1);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.farInlandContinentalness, this.erosions[3], pParam, 0.0F, resourcekey3);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.coastContinentalness, this.farInlandContinentalness), this.erosions[4], pParam, 0.0F, resourcekey);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), this.erosions[5], pParam, 0.0F, resourcekey5);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosions[5], pParam, 0.0F, resourcekey4);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.coastContinentalness, this.farInlandContinentalness), this.erosions[6], pParam, 0.0F, resourcekey);
				}
			}

		}

		private void addHighSlice(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pConsumer, Climate.Parameter pParam)
		{
			for(int i = 0; i < this.temperatures.length; ++i)
			{
				Climate.Parameter climate$parameter = this.temperatures[i];

				for(int j = 0; j < this.humidities.length; ++j)
				{
					Climate.Parameter climate$parameter1 = this.humidities[j];
					ResourceKey<Biome> resourcekey = this.pickMiddleBiome(i, j, pParam);
					ResourceKey<Biome> resourcekey1 = this.pickMiddleBiomeOrBadlandsIfHot(i, j, pParam);
					ResourceKey<Biome> resourcekey2 = this.pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(i, j, pParam);
					ResourceKey<Biome> resourcekey3 = this.pickPlateauBiome(i, j, pParam);
					ResourceKey<Biome> resourcekey4 = this.pickShatteredBiome(i, j, pParam);
					ResourceKey<Biome> resourcekey5 = this.maybePickWindsweptSavannaBiome(i, j, pParam, resourcekey);
					ResourceKey<Biome> resourcekey6 = this.pickSlopeBiome(i, j, pParam);
					ResourceKey<Biome> resourcekey7 = this.pickPeakBiome(i, j, pParam);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.coastContinentalness, Climate.Parameter.span(this.erosions[0], this.erosions[1]), pParam, 0.0F, resourcekey);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.nearInlandContinentalness, this.erosions[0], pParam, 0.0F, resourcekey6);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosions[0], pParam, 0.0F, resourcekey7);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.nearInlandContinentalness, this.erosions[1], pParam, 0.0F, resourcekey2);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosions[1], pParam, 0.0F, resourcekey6);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), Climate.Parameter.span(this.erosions[2], this.erosions[3]), pParam, 0.0F, resourcekey);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosions[2], pParam, 0.0F, resourcekey3);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.midInlandContinentalness, this.erosions[3], pParam, 0.0F, resourcekey1);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.farInlandContinentalness, this.erosions[3], pParam, 0.0F, resourcekey3);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.coastContinentalness, this.farInlandContinentalness), this.erosions[4], pParam, 0.0F, resourcekey);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), this.erosions[5], pParam, 0.0F, resourcekey5);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosions[5], pParam, 0.0F, resourcekey4);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.coastContinentalness, this.farInlandContinentalness), this.erosions[6], pParam, 0.0F, resourcekey);
				}
			}

		}

		private void addMidSlice(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pConsumer, Climate.Parameter pParam)
		{
			this.addSurfaceBiome(pConsumer, this.FULL_RANGE, this.FULL_RANGE, this.coastContinentalness, Climate.Parameter.span(this.erosions[0], this.erosions[2]), pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, Climate.Parameter.span(this.temperatures[1], this.temperatures[2]), this.FULL_RANGE, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosions[6], pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, Climate.Parameter.span(this.temperatures[3], this.temperatures[4]), this.FULL_RANGE, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosions[6], pParam, 0.0F, this.VANILLA);

			for(int i = 0; i < this.temperatures.length; ++i)
			{
				Climate.Parameter climate$parameter = this.temperatures[i];

				for(int j = 0; j < this.humidities.length; ++j)
				{
					Climate.Parameter climate$parameter1 = this.humidities[j];
					ResourceKey<Biome> resourcekey = this.pickMiddleBiome(i, j, pParam);
					ResourceKey<Biome> resourcekey1 = this.pickMiddleBiomeOrBadlandsIfHot(i, j, pParam);
					ResourceKey<Biome> resourcekey2 = this.pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(i, j, pParam);
					ResourceKey<Biome> resourcekey3 = this.pickShatteredBiome(i, j, pParam);
					ResourceKey<Biome> resourcekey4 = this.pickPlateauBiome(i, j, pParam);
					ResourceKey<Biome> resourcekey5 = this.pickBeachBiome(i, j);
					ResourceKey<Biome> resourcekey6 = this.maybePickWindsweptSavannaBiome(i, j, pParam, resourcekey);
					ResourceKey<Biome> resourcekey7 = this.pickShatteredCoastBiome(i, j, pParam);
					ResourceKey<Biome> resourcekey8 = this.pickSlopeBiome(i, j, pParam);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosions[0], pParam, 0.0F, resourcekey8);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.nearInlandContinentalness, this.midInlandContinentalness), this.erosions[1], pParam, 0.0F, resourcekey2);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.farInlandContinentalness, this.erosions[1], pParam, 0.0F, i == 0 ? resourcekey8 : resourcekey4);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.nearInlandContinentalness, this.erosions[2], pParam, 0.0F, resourcekey);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.midInlandContinentalness, this.erosions[2], pParam, 0.0F, resourcekey1);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.farInlandContinentalness, this.erosions[2], pParam, 0.0F, resourcekey4);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.coastContinentalness, this.nearInlandContinentalness), this.erosions[3], pParam, 0.0F, resourcekey);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosions[3], pParam, 0.0F, resourcekey1);
					if(pParam.max() < 0L)
					{
						this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.coastContinentalness, this.erosions[4], pParam, 0.0F, resourcekey5);
						this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosions[4], pParam, 0.0F, resourcekey);
					}
					else
					{
						this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.coastContinentalness, this.farInlandContinentalness), this.erosions[4], pParam, 0.0F, resourcekey);
					}

					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.coastContinentalness, this.erosions[5], pParam, 0.0F, resourcekey7);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.nearInlandContinentalness, this.erosions[5], pParam, 0.0F, resourcekey6);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosions[5], pParam, 0.0F, resourcekey3);
					if(pParam.max() < 0L)
					{
						this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.coastContinentalness, this.erosions[6], pParam, 0.0F, resourcekey5);
					}
					else
					{
						this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.coastContinentalness, this.erosions[6], pParam, 0.0F, resourcekey);
					}

					if(i == 0)
					{
						this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosions[6], pParam, 0.0F, resourcekey);
					}
				}
			}

		}

		private void addLowSlice(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pConsumer, Climate.Parameter pParam)
		{
			this.addSurfaceBiome(pConsumer, this.FULL_RANGE, this.FULL_RANGE, this.coastContinentalness, Climate.Parameter.span(this.erosions[0], this.erosions[2]), pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, Climate.Parameter.span(this.temperatures[1], this.temperatures[2]), this.FULL_RANGE, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosions[6], pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, Climate.Parameter.span(this.temperatures[3], this.temperatures[4]), this.FULL_RANGE, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosions[6], pParam, 0.0F, this.VANILLA);

			for(int i = 0; i < this.temperatures.length; ++i)
			{
				Climate.Parameter climate$parameter = this.temperatures[i];

				for(int j = 0; j < this.humidities.length; ++j)
				{
					Climate.Parameter climate$parameter1 = this.humidities[j];
					ResourceKey<Biome> resourcekey = this.pickMiddleBiome(i, j, pParam);
					ResourceKey<Biome> resourcekey1 = this.pickMiddleBiomeOrBadlandsIfHot(i, j, pParam);
					ResourceKey<Biome> resourcekey2 = this.pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(i, j, pParam);
					ResourceKey<Biome> resourcekey3 = this.pickBeachBiome(i, j);
					ResourceKey<Biome> resourcekey4 = this.maybePickWindsweptSavannaBiome(i, j, pParam, resourcekey);
					ResourceKey<Biome> resourcekey5 = this.pickShatteredCoastBiome(i, j, pParam);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.nearInlandContinentalness, Climate.Parameter.span(this.erosions[0], this.erosions[1]), pParam, 0.0F, resourcekey1);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), Climate.Parameter.span(this.erosions[0], this.erosions[1]), pParam, 0.0F, resourcekey2);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.nearInlandContinentalness, Climate.Parameter.span(this.erosions[2], this.erosions[3]), pParam, 0.0F, resourcekey);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), Climate.Parameter.span(this.erosions[2], this.erosions[3]), pParam, 0.0F, resourcekey1);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.coastContinentalness, Climate.Parameter.span(this.erosions[3], this.erosions[4]), pParam, 0.0F, resourcekey3);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosions[4], pParam, 0.0F, resourcekey);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.coastContinentalness, this.erosions[5], pParam, 0.0F, resourcekey5);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.nearInlandContinentalness, this.erosions[5], pParam, 0.0F, resourcekey4);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), this.erosions[5], pParam, 0.0F, resourcekey);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, this.coastContinentalness, this.erosions[6], pParam, 0.0F, resourcekey3);
					if(i == 0)
					{
						this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.nearInlandContinentalness, this.farInlandContinentalness), this.erosions[6], pParam, 0.0F, resourcekey);
					}
				}
			}

		}

		private void addValleys(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pConsumer, Climate.Parameter pParam)
		{
			this.addSurfaceBiome(pConsumer, this.FROZEN_RANGE, this.FULL_RANGE, this.coastContinentalness, Climate.Parameter.span(this.erosions[0], this.erosions[1]), pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, this.UNFROZEN_RANGE, this.FULL_RANGE, this.coastContinentalness, Climate.Parameter.span(this.erosions[0], this.erosions[1]), pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, this.FROZEN_RANGE, this.FULL_RANGE, this.nearInlandContinentalness, Climate.Parameter.span(this.erosions[0], this.erosions[1]), pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, this.UNFROZEN_RANGE, this.FULL_RANGE, this.nearInlandContinentalness, Climate.Parameter.span(this.erosions[0], this.erosions[1]), pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, this.FROZEN_RANGE, this.FULL_RANGE, Climate.Parameter.span(this.coastContinentalness, this.farInlandContinentalness), Climate.Parameter.span(this.erosions[2], this.erosions[5]), pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, this.UNFROZEN_RANGE, this.FULL_RANGE, Climate.Parameter.span(this.coastContinentalness, this.farInlandContinentalness), Climate.Parameter.span(this.erosions[2], this.erosions[5]), pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, this.FROZEN_RANGE, this.FULL_RANGE, this.coastContinentalness, this.erosions[6], pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, this.UNFROZEN_RANGE, this.FULL_RANGE, this.coastContinentalness, this.erosions[6], pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, Climate.Parameter.span(this.temperatures[1], this.temperatures[2]), this.FULL_RANGE, Climate.Parameter.span(this.inlandContinentalness, this.farInlandContinentalness), this.erosions[6], pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, Climate.Parameter.span(this.temperatures[3], this.temperatures[4]), this.FULL_RANGE, Climate.Parameter.span(this.inlandContinentalness, this.farInlandContinentalness), this.erosions[6], pParam, 0.0F, this.VANILLA);
			this.addSurfaceBiome(pConsumer, this.FROZEN_RANGE, this.FULL_RANGE, Climate.Parameter.span(this.inlandContinentalness, this.farInlandContinentalness), this.erosions[6], pParam, 0.0F, this.VANILLA);

			for(int i = 0; i < this.temperatures.length; ++i)
			{
				Climate.Parameter climate$parameter = this.temperatures[i];

				for(int j = 0; j < this.humidities.length; ++j)
				{
					Climate.Parameter climate$parameter1 = this.humidities[j];
					ResourceKey<Biome> resourcekey = this.pickMiddleBiomeOrBadlandsIfHot(i, j, pParam);
					this.addSurfaceBiome(pConsumer, climate$parameter, climate$parameter1, Climate.Parameter.span(this.midInlandContinentalness, this.farInlandContinentalness), Climate.Parameter.span(this.erosions[0], this.erosions[1]), pParam, 0.0F, resourcekey);
				}
			}

		}

		private void addUndergroundBiomes(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pConsume)
		{
			this.addUndergroundBiome(pConsume, this.FULL_RANGE, this.FULL_RANGE, Climate.Parameter.span(0.8F, 1.0F), this.FULL_RANGE, this.FULL_RANGE, 0.0F, this.VANILLA);
			this.addUndergroundBiome(pConsume, this.FULL_RANGE, Climate.Parameter.span(0.7F, 1.0F), this.FULL_RANGE, this.FULL_RANGE, this.FULL_RANGE, 0.0F, this.VANILLA);
		}

		private ResourceKey<Biome> pickMiddleBiome(int pTemperature, int pHumidity, Climate.Parameter pParam)
		{
			if(pParam.max() < 0L)
			{
				return this.MIDDLE_BIOMES[pTemperature][pHumidity];
			}
			else
			{
				ResourceKey<Biome> resourcekey = this.MIDDLE_BIOMES_VARIANT[pTemperature][pHumidity];
				return resourcekey == null ? this.MIDDLE_BIOMES[pTemperature][pHumidity] : resourcekey;
			}
		}

		private ResourceKey<Biome> pickMiddleBiomeOrBadlandsIfHot(int pTemperature, int pHumidity, Climate.Parameter pParam)
		{
			return pTemperature == 4 ? this.pickBadlandsBiome(pHumidity, pParam) : this.pickMiddleBiome(pTemperature, pHumidity, pParam);
		}

		private ResourceKey<Biome> pickMiddleBiomeOrBadlandsIfHotOrSlopeIfCold(int pTemperature, int pHumidity, Climate.Parameter pParam)
		{
			return pTemperature == 0 ? this.pickSlopeBiome(pTemperature, pHumidity, pParam) : this.pickMiddleBiomeOrBadlandsIfHot(pTemperature, pHumidity, pParam);
		}

		private ResourceKey<Biome> maybePickWindsweptSavannaBiome(int pTemperature, int pHumidity, Climate.Parameter pParam, ResourceKey<Biome> pKey)
		{
			return pTemperature > 1 && pHumidity < 4 && pParam.max() >= 0L ? this.VANILLA : pKey;
		}

		private ResourceKey<Biome> pickShatteredCoastBiome(int pTemperature, int pHumidity, Climate.Parameter pParam)
		{
			ResourceKey<Biome> resourcekey = pParam.max() >= 0L ? this.pickMiddleBiome(pTemperature, pHumidity, pParam) : this.pickBeachBiome(pTemperature, pHumidity);
			return this.maybePickWindsweptSavannaBiome(pTemperature, pHumidity, pParam, resourcekey);
		}

		private ResourceKey<Biome> pickBeachBiome(int pTemperature, int pHumidity)
		{
			return this.VANILLA;
		}

		private ResourceKey<Biome> pickBadlandsBiome(int pHumidity, Climate.Parameter pParam)
		{
			return this.VANILLA;
		}

		private ResourceKey<Biome> pickPlateauBiome(int pTemperature, int pHumidity, Climate.Parameter pParam)
		{
			if(pParam.max() >= 0L)
			{
				ResourceKey<Biome> resourcekey = this.PLATEAU_BIOMES_VARIANT[pTemperature][pHumidity];
				if(resourcekey != null)
				{
					return resourcekey;
				}
			}

			return this.PLATEAU_BIOMES[pTemperature][pHumidity];
		}

		private ResourceKey<Biome> pickPeakBiome(int pTemperature, int pHumidity, Climate.Parameter pParam)
		{
			return this.VANILLA;
		}

		private ResourceKey<Biome> pickSlopeBiome(int pTemperature, int pHumidity, Climate.Parameter pParam)
		{
			return this.VANILLA;
		}

		private ResourceKey<Biome> pickShatteredBiome(int pTemperature, int pHumidity, Climate.Parameter pParam)
		{
			ResourceKey<Biome> resourcekey = this.SHATTERED_BIOMES[pTemperature][pHumidity];
			return resourcekey == null ? this.pickMiddleBiome(pTemperature, pHumidity, pParam) : resourcekey;
		}

		private void addSurfaceBiome(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pConsumer, Climate.Parameter pTemperature, Climate.Parameter pHumidity, Climate.Parameter pContinentalness, Climate.Parameter pErosion, Climate.Parameter pDepth, float pWeirdness, ResourceKey<Biome> pKey)
		{
			pConsumer.accept(Pair.of(Climate.parameters(pTemperature, pHumidity, pContinentalness, pErosion, Climate.Parameter.point(0.0F), pDepth, pWeirdness), pKey));
			pConsumer.accept(Pair.of(Climate.parameters(pTemperature, pHumidity, pContinentalness, pErosion, Climate.Parameter.point(1.0F), pDepth, pWeirdness), pKey));
		}

		private void addUndergroundBiome(Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> pConsumer, Climate.Parameter pTemperature, Climate.Parameter pHumidity, Climate.Parameter pContinentalness, Climate.Parameter pErosion, Climate.Parameter pDepth, float pWeirdness, ResourceKey<Biome> pKey)
		{
			pConsumer.accept(Pair.of(Climate.parameters(pTemperature, pHumidity, pContinentalness, pErosion, Climate.Parameter.span(0.2F, 0.9F), pDepth, pWeirdness), pKey));
		}
	}

}