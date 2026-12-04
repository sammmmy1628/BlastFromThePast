package net.sammmmy1628.blastfromthepast.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.api.entity.CameraShakeEntity;
import net.sammmmy1628.blastfromthepast.entity.living.BurrelEntity;
import net.sammmmy1628.blastfromthepast.entity.living.ColdfishEntity;
import net.sammmmy1628.blastfromthepast.entity.living.CrownocerosEntity;
import net.sammmmy1628.blastfromthepast.entity.living.FrigidornisEntity;
import net.sammmmy1628.blastfromthepast.entity.living.FrostomperEntity;
import net.sammmmy1628.blastfromthepast.entity.living.GlacerosEntity;
import net.sammmmy1628.blastfromthepast.entity.living.MothroraEntity;
import net.sammmmy1628.blastfromthepast.entity.living.PsychoBearEntity;
import net.sammmmy1628.blastfromthepast.entity.living.SnowdoEntity;
import net.sammmmy1628.blastfromthepast.entity.living.SpeartoothTigerEntity;
import net.sammmmy1628.blastfromthepast.entity.projectile.ThrownSnowdoEgg;

public class BFTPEntities
{
	public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, BlastFromThePast.MOD_ID);

	public static final RegistryObject<EntityType<CameraShakeEntity>> CAMERA_SHAKE = registerEntity("camera_shake", EntityType.Builder.<CameraShakeEntity>of(CameraShakeEntity::new, MobCategory.MISC).sized(0.0F, 0.0F));

    public static final RegistryObject<EntityType<ThrownSnowdoEgg>> THROWN_SNOWDO_EGG = ENTITY_TYPES.register("thrown_snowdo_egg",
            () -> EntityType.Builder.<ThrownSnowdoEgg>of(ThrownSnowdoEgg::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(BlastFromThePast.location("thrown_snowdo_egg").toString()));

    public static final RegistryObject<EntityType<SnowdoEntity>> SNOWDO =
            ENTITY_TYPES.register("snowdo", () -> EntityType.Builder.of(SnowdoEntity::new, MobCategory.CREATURE)
                    .sized(1.0f, 1.0f)
                    .build(BlastFromThePast.location("snowdo").toString()));

    public static final RegistryObject<EntityType<BurrelEntity>> BURREL = registerEntity("burrel", createBuilder(BurrelEntity::new, MobCategory.CREATURE).sized(0.5F, 1.0F));
    public static final RegistryObject<EntityType<MothroraEntity>> MOTHRORA = registerEntity("mothrora", createBuilder(MothroraEntity::new, MobCategory.CREATURE).sized(0.5F, 0.3125F));
    public static final RegistryObject<EntityType<ColdfishEntity>> COLDFISH = registerEntity("coldfish", createBuilder(ColdfishEntity::new, MobCategory.CREATURE).sized(0.5625F, 0.375F));
    public static final RegistryObject<EntityType<FrigidornisEntity>> FRIGIDORNIS = registerEntity("frigidornis", createBuilder(FrigidornisEntity::new, MobCategory.CREATURE).sized(0.5F, 1.5F));
    public static final RegistryObject<EntityType<GlacerosEntity>> GLACEROS = registerEntity("glaceros", createBuilder(GlacerosEntity::new, MobCategory.CREATURE).sized(1.0F, 1.5F));
    public static final RegistryObject<EntityType<SpeartoothTigerEntity>> SPEARTOOTH_TIGER = registerEntity("speartooth_tiger", createBuilder(SpeartoothTigerEntity::new, MobCategory.CREATURE).sized(1.25F, 1.375F));
    public static final RegistryObject<EntityType<PsychoBearEntity>> PSYCHO_BEAR = registerEntity("psycho_bear", createBuilder(PsychoBearEntity::new, MobCategory.CREATURE).sized(2.125F, 2.375F));
    public static final RegistryObject<EntityType<CrownocerosEntity>> CROWNOCEROS = registerEntity("crownoceros", createBuilder(CrownocerosEntity::new, MobCategory.CREATURE).sized(2.5F, 2.625F));
    public static final RegistryObject<EntityType<FrostomperEntity>> FROSTOMPER = registerEntity("frostomper", createBuilder(FrostomperEntity::new, MobCategory.CREATURE).sized(3.0F, 4.375F));

	public static <T extends Entity> EntityType.Builder<T> createBuilder(EntityType.EntityFactory<T> factory, MobCategory category)
	{
		return EntityType.Builder.<T>of(factory, category);
	}
	
	public static <T extends Entity> RegistryObject<EntityType<T>> registerEntity(String name, EntityType.Builder<T> builder) 
	{
		return ENTITY_TYPES.register(name, () -> builder.build(BlastFromThePast.location(name).toString()));
	}
}
