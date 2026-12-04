package net.sammmmy1628.blastfromthepast.world;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.world.foliageplacer.CedarFoliagePlacer;

public class BFTPFoliagePlacerTypes
{
	public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACER_TYPES = DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, BlastFromThePast.MOD_ID);

	public static final RegistryObject<FoliagePlacerType<CedarFoliagePlacer>> CEDAR_FOLIAGE_PLACER = FOLIAGE_PLACER_TYPES.register("cedar_foliage_placer", () -> new FoliagePlacerType<>(CedarFoliagePlacer.CODEC.codec()));
}
