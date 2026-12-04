package net.sammmmy1628.blastfromthepast.world;

import javax.annotation.Nullable;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.AmbientMoodSettings;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.entity.BFTPEntities;

//https://github.com/ZigyTheBird/BlastFromThePast/blob/1.20.1/src/main/java/team/recrafted/blastfromthepast/init/BFTPBiomes.java
public class BFTPBiomes
{
	public static final ResourceKey<Biome> FROSTBITE_FOREST = create("frostbite_forest");
	public static final ResourceKey<Biome> FROSTBITE_RIVER = create("frostbite_river");

	public static final int FROSTBITE_WATER_COLOR = 0x85BAC6;
	public static final int FROSTBITE_WATER_FOG_COLOR = 0x85BAC6;
	public static final int FROSTBITE_GRASS_COLOR = 0x5B8E77;
	public static final int FROSBITE_FOLIAGE_COLOR = 0x5B8E77;

	public static void bootstrap(BootstapContext<Biome> context)
	{
		HolderGetter<PlacedFeature> holdergetter = context.lookup(Registries.PLACED_FEATURE);
		HolderGetter<ConfiguredWorldCarver<?>> worldCarvers = context.lookup(Registries.CONFIGURED_CARVER);
		context.register(FROSTBITE_FOREST, frostbiteForest(holdergetter, worldCarvers));
		context.register(FROSTBITE_RIVER, frostbiteRiver(holdergetter, worldCarvers));
	}

	public static Biome frostbiteForest(HolderGetter<PlacedFeature> placedFeatures, HolderGetter<ConfiguredWorldCarver<?>> worldCarvers)
	{
		MobSpawnSettings.Builder mobspawnsettings$builder = new MobSpawnSettings.Builder();
		mobspawnsettings$builder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(BFTPEntities.BURREL.get(), 8, 1, 2)).addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(BFTPEntities.SNOWDO.get(), 8, 2, 5)).addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(BFTPEntities.GLACEROS.get(), 8, 3, 7)).addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(BFTPEntities.SPEARTOOTH_TIGER.get(), 8, 3, 6)).addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(BFTPEntities.PSYCHO_BEAR.get(), 8, 1, 1)).addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(BFTPEntities.FROSTOMPER.get(), 8, 1, 6));
		BiomeGenerationSettings.Builder biomeGenBuilder = new BiomeGenerationSettings.Builder(placedFeatures, worldCarvers);
		globalOverworldGeneration(biomeGenBuilder);
		BiomeDefaultFeatures.addFerns(biomeGenBuilder);
		BiomeDefaultFeatures.addDefaultOres(biomeGenBuilder);
		BiomeDefaultFeatures.addDefaultSoftDisks(biomeGenBuilder);
		addFrostbiteForestTrees(biomeGenBuilder);
		biomeGenBuilder.addFeature(GenerationStep.Decoration.SURFACE_STRUCTURES, BFTPPlacedFeatures.PERMAFROST_BOULDERS);
		BiomeDefaultFeatures.addTaigaGrass(biomeGenBuilder);
		BiomeDefaultFeatures.addDefaultExtraVegetation(biomeGenBuilder);
		BiomeDefaultFeatures.addSparseJungleMelons(biomeGenBuilder);

		return biome(true, -0.5F, 0.4F, FROSTBITE_WATER_COLOR, FROSTBITE_WATER_FOG_COLOR, FROSTBITE_GRASS_COLOR, FROSBITE_FOLIAGE_COLOR, mobspawnsettings$builder, biomeGenBuilder);
	}

	private static void addFrostbiteForestTrees(BiomeGenerationSettings.Builder biomegenerationsettings$builder)
	{
		biomegenerationsettings$builder.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, BFTPPlacedFeatures.CEDAR_TREE);
	}

	private static void globalOverworldGeneration(BiomeGenerationSettings.Builder generationSettings)
	{
		BiomeDefaultFeatures.addDefaultCarversAndLakes(generationSettings);
		BiomeDefaultFeatures.addDefaultCrystalFormations(generationSettings);
		BiomeDefaultFeatures.addDefaultMonsterRoom(generationSettings);
		BiomeDefaultFeatures.addDefaultUndergroundVariety(generationSettings);
		BiomeDefaultFeatures.addDefaultSprings(generationSettings);
		BiomeDefaultFeatures.addSurfaceFreezing(generationSettings);
	}

	private static Biome biome(boolean hasPrecipitation, float temperature, float downfall, int waterColor, int waterFogColor, @Nullable Integer grassColorOverride, @Nullable Integer foliageColorOverride, MobSpawnSettings.Builder mobSpawnSettings, BiomeGenerationSettings.Builder generationSettings)
	{
		BiomeSpecialEffects.Builder biomespecialeffects$builder = (new BiomeSpecialEffects.Builder()).waterColor(waterColor).waterFogColor(waterFogColor).fogColor(12638463).skyColor(calculateSkyColor(temperature)).ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS);
		if(grassColorOverride != null)
		{
			biomespecialeffects$builder.grassColorOverride(grassColorOverride);
		}

		if(foliageColorOverride != null)
		{
			biomespecialeffects$builder.foliageColorOverride(foliageColorOverride);
		}

		return (new Biome.BiomeBuilder()).hasPrecipitation(hasPrecipitation).temperature(temperature).downfall(downfall).specialEffects(biomespecialeffects$builder.build()).mobSpawnSettings(mobSpawnSettings.build()).generationSettings(generationSettings.build()).build();
	}

	protected static int calculateSkyColor(float temperature)
	{
		float skyColor = temperature / 3.0F;
		skyColor = Mth.clamp(skyColor, -1.0F, 1.0F);
		return Mth.hsvToRgb(0.62222224F - skyColor * 0.05F, 0.5F + skyColor * 0.1F, 1.0F);
	}

	public static Biome frostbiteRiver(HolderGetter<PlacedFeature> placedFeatures, HolderGetter<ConfiguredWorldCarver<?>> worldCarvers)
	{
		MobSpawnSettings.Builder mobspawnsettings$builder = new MobSpawnSettings.Builder();
		mobspawnsettings$builder.addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(BFTPEntities.BURREL.get(), 8, 1, 2)).addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(BFTPEntities.SNOWDO.get(), 8, 2, 5)).addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(BFTPEntities.GLACEROS.get(), 8, 3, 7)).addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(BFTPEntities.SPEARTOOTH_TIGER.get(), 8, 3, 6)).addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(BFTPEntities.PSYCHO_BEAR.get(), 8, 1, 1)).addSpawn(MobCategory.CREATURE, new MobSpawnSettings.SpawnerData(BFTPEntities.FROSTOMPER.get(), 8, 1, 6));
		BiomeGenerationSettings.Builder biomegenerationsettings$builder = new BiomeGenerationSettings.Builder(placedFeatures, worldCarvers);
		globalOverworldGeneration(biomegenerationsettings$builder);
		BiomeDefaultFeatures.addDefaultOres(biomegenerationsettings$builder);
		BiomeDefaultFeatures.addDefaultSoftDisks(biomegenerationsettings$builder);
		addFrostbiteForestTrees(biomegenerationsettings$builder);
		BiomeDefaultFeatures.addDefaultGrass(biomegenerationsettings$builder);
		BiomeDefaultFeatures.addDefaultMushrooms(biomegenerationsettings$builder);
		BiomeDefaultFeatures.addDefaultExtraVegetation(biomegenerationsettings$builder);

		return biome(true, -0.5F, 0.5F, FROSTBITE_WATER_COLOR, FROSTBITE_WATER_FOG_COLOR, FROSTBITE_GRASS_COLOR, FROSBITE_FOLIAGE_COLOR, mobspawnsettings$builder, biomegenerationsettings$builder);
	}

	public static ResourceKey<Biome> create(String name)
	{
		return ResourceKey.create(Registries.BIOME, BlastFromThePast.location(name));
	}
}
