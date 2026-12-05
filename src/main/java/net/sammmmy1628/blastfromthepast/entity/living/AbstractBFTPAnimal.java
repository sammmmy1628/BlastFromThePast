package net.sammmmy1628.blastfromthepast.entity.living;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.fluids.FluidType;
import net.sammmmy1628.blastfromthepast.api.ai.navigation.NoSpinGroundPathNavigation;
import net.sammmmy1628.blastfromthepast.api.animation.AdvancedAnimationState;
import net.sammmmy1628.blastfromthepast.api.entity.animatable.AbstractAnimatableAnimal;
import net.sammmmy1628.blastfromthepast.api.util.AnimalUtil;

public abstract class AbstractBFTPAnimal extends AbstractAnimatableAnimal
{
	private static final EntityDataAccessor<Integer> COMMAND = SynchedEntityData.defineId(AbstractBFTPAnimal.class, EntityDataSerializers.INT);

	public final AdvancedAnimationState idleAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState walkAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState eatAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState sleepAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState danceAnimationState = new AdvancedAnimationState(this);
	
	//transient data;
	public BlockPos wanted = BlockPos.ZERO;
	
	public AbstractBFTPAnimal(EntityType<? extends TamableAnimal> pEntityType, Level pLevel)
	{
		super(pEntityType, pLevel);
	}
	
	@Override
	protected void defineSynchedData()
	{
		super.defineSynchedData();
		//0 = wander, 1 = sit, 2 = follow;
		this.entityData.define(COMMAND, 0);
	}

	@Override
	public void baseTick()
	{
		int i = this.getAirSupply();
		super.baseTick();
		if(this.getMoveType() == MoveType.WATER)
		{
			AnimalUtil.handleAirSupply(this, i);
		}
	}
	
	@Override
	public AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent)
	{
		AgeableMob baby = (AgeableMob) this.getType().create(pLevel);
		baby.getAttribute(Attributes.MAX_HEALTH).setBaseValue(this.getBabyMaxHealth());
		baby.setHealth(baby.getMaxHealth());
		return baby;
	}
    
    @Override
    public boolean canMoveToTarget() 
    {
    	return !this.isBaby();
    }
    
    @Override
    public boolean canLookAtTarget()
    {
    	return !this.isBaby();
    }
    
    @Override
    protected PathNavigation createNavigation(Level pLevel)
    {
    	return new NoSpinGroundPathNavigation(this, pLevel);
    }
    
    @Override
    public boolean isAlliedTo(Entity pEntity)
    {
    	return super.isAlliedTo(pEntity) || pEntity.getType() == this.getType();
    }
	
	@Override
	protected void doPush(Entity pEntity)
	{
		if(pEntity.getType() != this.getType())
		{
			super.doPush(pEntity);
		}
	}

	@Override
	public boolean canBreatheUnderwater()
	{
		return this.getMoveType() == MoveType.WATER;
	}

	@Override
	public MobType getMobType()
	{
		return this.getMoveType() == MoveType.WATER ? MobType.WATER : super.getMobType();
	}

	@Override
	public boolean checkSpawnObstruction(LevelReader pLevel)
	{
		if(this.getMoveType() == MoveType.WATER)
		{
			return pLevel.isUnobstructed(this);
		}
		return super.checkSpawnObstruction(pLevel);
	}

	@Override
	protected void checkFallDamage(double pY, boolean pOnGround, BlockState pState, BlockPos pPos)
	{
		if(this.getMoveType() != MoveType.AIR)
		{
			super.checkFallDamage(pY, pOnGround, pState, pPos);
		}
	}

	@Override
	protected void playStepSound(BlockPos pPos, BlockState pState)
	{
		if(this.getMoveType() != MoveType.WATER)
		{
			super.playStepSound(pPos, pState);
		}
	}

	@Override
	public boolean isPushedByFluid(FluidType type)
	{
		if(this.getMoveType() == MoveType.WATER)
		{
			return false;
		}
		return super.isPushedByFluid(type);
	}

	@Override
	public boolean onClimbable()
	{
		if(this.getMoveType() == MoveType.AIR)
		{
			return false;
		}
		return super.onClimbable();
	}
	
	@Override
	public void addAdditionalSaveData(CompoundTag pCompound)
	{
		super.addAdditionalSaveData(pCompound);
		pCompound.putInt("Command", this.getCommand());
	}
	
	@Override
	public void readAdditionalSaveData(CompoundTag pCompound)
	{
		super.readAdditionalSaveData(pCompound);
		this.setCommand(pCompound.getInt("Command"));
	}
	
	public abstract float getBabyMaxHealth();
	
    public void onJukeboxStart()
	{
    	this.setAnimationState(-1);
    	this.setAnimationTick(1);
	}
    
    public void onJukeboxStop()
	{
    	this.setAnimationState(0);
	}
	
	public void onEat(BlockPos pos)
	{
		this.wanted = pos;
	}
	
	public void switchCommand()
	{
		this.setCommand((this.getCommand() + 1) % 3);
		if(this.getOwner() instanceof Player player)
		{
			player.displayClientMessage(Component.translatable("entity.blastfromthepast.all.command_" + this.getCommand(), this.getName().getString()), true);
		}
	}
	
	public void setCommand(int command)
	{
		this.entityData.set(COMMAND, command);
	}
	
	public int getCommand()
	{
		return this.entityData.get(COMMAND);
	}
	
	public MoveType getMoveType()
	{
		return MoveType.LAND;
	}
	
	public static enum MoveType
	{
		LAND,
		WATER,
		AIR
	}
}