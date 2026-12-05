package net.sammmmy1628.blastfromthepast.entity.living;

import java.util.function.IntFunction;

import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.VariantHolder;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;
import net.sammmmy1628.blastfromthepast.api.ai.navigation.NoSpinWaterBoundPathNavigation;
import net.sammmmy1628.blastfromthepast.api.animation.AdvancedAnimationState;
import net.sammmmy1628.blastfromthepast.api.util.AnimalUtil;
import net.sammmmy1628.blastfromthepast.tags.BFTPEntityTypeTags;

public class ColdfishEntity extends AbstractBFTPAnimal implements VariantHolder<ColdfishEntity.Variant>
{
	private static final EntityDataAccessor<Integer> VARIANT = SynchedEntityData.defineId(ColdfishEntity.class, EntityDataSerializers.INT);
	
	public final AdvancedAnimationState swimAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState flopAnimationState = new AdvancedAnimationState(this);
	
	public ColdfishEntity(EntityType<? extends TamableAnimal> pEntityType, Level pLevel)
	{
		super(pEntityType, pLevel);
		this.moveControl = new SmoothSwimmingMoveControl(this, 60, 20, 0.1F, 0.1F, false);
		this.lookControl = new SmoothSwimmingLookControl(this, 10);
	}
	
    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
    			.add(Attributes.MAX_HEALTH, 16.0F)
    			.add(Attributes.MOVEMENT_SPEED, 0.2F);
    }
    
    @Override
    protected void defineSynchedData()
    {
    	super.defineSynchedData();
    	this.entityData.define(VARIANT, 0);
    }
    
    @Override
    protected void registerGoals()
    {
    	this.goalSelector.addGoal(10, new RandomSwimmingGoal(this, 1.0F, 1));
    	this.goalSelector.addGoal(0, new AvoidEntityGoal<>(this, FrigidornisEntity.class, 8.0F, 1.0F, 1.0F));
    }
    
    @Override
    public void travel(Vec3 pTravelVector)
    {
    	if(this.isInWater())
    	{
        	AnimalUtil.travel(this, pTravelVector, 0.1F);
    	}
    	else
    	{
    		super.travel(pTravelVector);
    	}
    }
    
    @Override
    public void tick()
    {
    	super.tick();
		AnimalUtil.flop(this);
    }
    
    @Override
    public void onAnimationTick()
    {
    	this.swimAnimationState.animateWhen(this.isInWater(), this.tickCount);
    	this.flopAnimationState.animateWhen(!this.isInWater(), this.tickCount);
    }
    
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty, MobSpawnType pReason, SpawnGroupData pSpawnData, CompoundTag pDataTag)
    {
    	this.setVariant(ColdfishEntity.Variant.getRandomVariant(this.random));
    	return super.finalizeSpawn(pLevel, pDifficulty, pReason, pSpawnData, pDataTag);
    }
    
    @Override
    protected PathNavigation createNavigation(Level pLevel)
    {
    	return new NoSpinWaterBoundPathNavigation(this, pLevel);
    }
    
    @Override
    public float getBabyMaxHealth()
    {
    	return 3.0F;
    }
    
    @Override
    protected Component getTypeName()
    {
    	if(this.isBaby())
    	{
    		return Component.translatable("entity.blastfromthepast.coldfry");
    	}
    	return super.getTypeName();
    }
    
    @Override
    public boolean hurt(DamageSource pSource, float pAmount)
    {
    	Entity entity = pSource.getDirectEntity();
    	if(entity instanceof LivingEntity living)
    	{
    		//10% chance;
    		if(this.random.nextFloat() <= 0.1F)
    		{
    			//if mob isn't holding any kind of tool and not a predator of coldfish;
    			if(!living.getType().is(BFTPEntityTypeTags.COLDFISH_PREDATORS) && !living.isHolding(t -> t.is(Tags.Items.TOOLS)))
    			{
        			entity.hurt(this.damageSources().mobAttack(this), 1.0F);
    			}
    		}
    	}
    	return super.hurt(pSource, pAmount);
    }
    
    @Override
    public void addAdditionalSaveData(CompoundTag pCompound)
    {
    	super.addAdditionalSaveData(pCompound);
        pCompound.putInt("Variant", this.getVariant().getId());
    }
    
    @Override
    public void readAdditionalSaveData(CompoundTag pCompound)
    {
    	super.readAdditionalSaveData(pCompound);
        this.setVariant(ColdfishEntity.Variant.byId(pCompound.getInt("Variant")));
    }
    
    @Override
    public MoveType getMoveType()
    {
    	return MoveType.WATER;
    }
    
    @Override
	public ColdfishEntity.Variant getVariant()
	{
		return ColdfishEntity.Variant.byId(this.entityData.get(VARIANT));
	}

    @Override
	public void setVariant(ColdfishEntity.Variant pVariant)
	{
		this.entityData.set(VARIANT, pVariant.getId());
	}

    //copied from Axolotl;
	public static enum Variant implements StringRepresentable
	{
		RED(0, "red"),
		ORANGE(1, "orange"),
		YELLOW(2, "yellow"),
		GREEN(3, "green"),
		BLUE(4, "blue"),
		PURPLE(5, "purple");

		private static final IntFunction<ColdfishEntity.Variant> BY_ID = ByIdMap.continuous(ColdfishEntity.Variant::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
		private final int id;
		private final String name;

		private Variant(int pId, String pName)
		{
			this.id = pId;
			this.name = pName;
		}

		public int getId()
		{
			return this.id;
		}

		public String getName()
		{
			return this.name;
		}

		public String getSerializedName()
		{
			return this.name;
		}

		public static ColdfishEntity.Variant byId(int pId)
		{
			return BY_ID.apply(pId);
		}
		
		public static ColdfishEntity.Variant getRandomVariant(RandomSource random)
		{
			return Util.getRandom(ColdfishEntity.Variant.values(), random);
		}
	}
}