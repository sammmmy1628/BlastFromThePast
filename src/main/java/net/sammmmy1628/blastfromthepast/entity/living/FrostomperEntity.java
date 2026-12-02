package net.sammmmy1628.blastfromthepast.entity.living;

import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import net.sammmmy1628.blastfromthepast.api.ai.control.AnimationLookControl;
import net.sammmmy1628.blastfromthepast.api.ai.control.AnimationMoveControl;
import net.sammmmy1628.blastfromthepast.api.ai.goal.LookAtTargetGoal;
import net.sammmmy1628.blastfromthepast.api.ai.goal.MoveToTargetGoal;
import net.sammmmy1628.blastfromthepast.api.animation.AnimationEntries;
import net.sammmmy1628.blastfromthepast.api.animation.LerpingAnimationState;
import net.sammmmy1628.blastfromthepast.api.entity.AbstractAnimatableAnimal;
import net.sammmmy1628.blastfromthepast.api.entity.MoveProperty;
import net.sammmmy1628.blastfromthepast.api.entity.MoveProperty.MoveState;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.entity.AbstractBFTPAnimal;
import net.sammmmy1628.blastfromthepast.entity.BFTPEntities;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.AnimalDanceGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.AnimalEatBlockGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.AnimalFollowParentGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.BabyPanicGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.FrostomperChargeGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.FrostomperCrushGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.FrostomperFlingGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.FrostomperStompGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.navigation.NoSpinGroundPathNavigation;
import net.sammmmy1628.blastfromthepast.util.BFTPUtil;

public class FrostomperEntity extends AbstractBFTPAnimal
{
	public final LerpingAnimationState idleAnimationState = new LerpingAnimationState();
	public final LerpingAnimationState eatAnimationState = new LerpingAnimationState();
	public final LerpingAnimationState walkAnimationState = new LerpingAnimationState();
	public final LerpingAnimationState stompAnimationState = new LerpingAnimationState();
	public final LerpingAnimationState stomp2AnimationState = new LerpingAnimationState();
	public final LerpingAnimationState flingAnimationState = new LerpingAnimationState();
	public final LerpingAnimationState chargeAnimationState = new LerpingAnimationState();
	public final LerpingAnimationState crushAnimationState = new LerpingAnimationState();
	public final LerpingAnimationState danceAnimationState = new LerpingAnimationState();
	public final LerpingAnimationState earsAnimationState = new LerpingAnimationState();
	public final LerpingAnimationState tailAnimationState = new LerpingAnimationState();
	public final LerpingAnimationState trumpetAnimationState = new LerpingAnimationState();
	
	public AmbientType ambientType;
	public int ambientTick;
	
	public final AnimationEntries babyEntries = new AnimationEntries();
	
	public FrostomperEntity(EntityType<? extends AbstractAnimatableAnimal> pEntityType, Level pLevel) 
	{
		super(pEntityType, pLevel);
		this.babyEntries.addWalkEntry(this.walkAnimationState, 1.5F);
		this.babyEntries.addExtraEntry(this.tailAnimationState);
		this.babyEntries.addExtraEntry(this.trumpetAnimationState);
		this.babyEntries.addExtraEntry(this.danceAnimationState);
		
		this.animationEntries.addWalkEntry(this.walkAnimationState, 2.5F);
		this.animationEntries.addExtraEntry(this.stompAnimationState);
		this.animationEntries.addExtraEntry(this.stomp2AnimationState);
		this.animationEntries.addExtraEntry(this.flingAnimationState);
		this.animationEntries.addExtraEntry(this.chargeAnimationState);
		this.animationEntries.addExtraEntry(this.crushAnimationState);
		this.animationEntries.addExtraEntry(this.danceAnimationState);
		this.animationEntries.addExtraEntry(this.earsAnimationState);
		this.animationEntries.addExtraEntry(this.tailAnimationState);
		this.animationEntries.addExtraEntry(this.trumpetAnimationState);
		this.animationEntries.addExtraEntry(this.eatAnimationState);
		
		this.modelPartPos.addPos("trunk4", Vec3.ZERO);
	}
	
    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
    			.add(Attributes.MAX_HEALTH, 300.0F)
    			.add(Attributes.KNOCKBACK_RESISTANCE, 1.0F)
    			.add(Attributes.ATTACK_DAMAGE, 6.0F)
    			.add(Attributes.MOVEMENT_SPEED, 0.15F)
    			.add(Attributes.FOLLOW_RANGE, 40.0F);
    }
	
    @Override
    protected void registerGoals() 
    {
    	this.goalSelector.addGoal(0, new FrostomperStompGoal(this));
    	this.goalSelector.addGoal(0, new FrostomperFlingGoal(this));
    	this.goalSelector.addGoal(0, new FrostomperCrushGoal(this));
    	this.goalSelector.addGoal(8, new FrostomperChargeGoal(this));
    	this.goalSelector.addGoal(10, new AnimalEatBlockGoal(this, t -> t.is(BFTPBlocks.GELIMELON_BLOCK.get()), 10, 1.2F));
    	this.goalSelector.addGoal(1, new AnimalDanceGoal(this));
        this.goalSelector.addGoal(7, new AnimalFollowParentGoal(this, 1.0D));
        this.goalSelector.addGoal(8, new BabyPanicGoal(this, 1.2D));
    	this.goalSelector.addGoal(9, new MoveToTargetGoal<>(this));
    	this.goalSelector.addGoal(9, new LookAtTargetGoal<>(this));
    	this.goalSelector.addGoal(11, this.randomStrollGoal);
    	this.goalSelector.addGoal(12, new RandomLookAroundGoal(this));
    	this.targetSelector.addGoal(1, new AnimalDanceGoal(this));
    	this.targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());
    }
    
    @Override
    public void tick()
    {
    	super.tick();
    	if(this.level.isClientSide)
    	{
    		this.idleAnimationState.updateWhen(this.getAnimationState() == 0 && this.ambientType == null && !this.isJukebox(), this.tickCount);
    		this.walkAnimationState.updateWhen(true, this.tickCount);
    		this.stompAnimationState.updateWhen(this.isAnimationPlaying(1), this.tickCount);
    		this.stomp2AnimationState.updateWhen(this.isAnimationPlaying(2), this.tickCount);
    		this.flingAnimationState.updateWhen(this.isAnimationPlaying(3), this.tickCount);
    		this.chargeAnimationState.updateWhen(this.isAnimationPlaying(4), this.tickCount);
    		this.crushAnimationState.updateWhen(this.isAnimationPlaying(5), this.tickCount);
    		this.eatAnimationState.updateWhen(this.isAnimationPlaying(6), this.tickCount);
    		this.danceAnimationState.updateWhen(this.isJukebox(), this.tickCount);
    		this.earsAnimationState.updateWhen(this.getAnimationState() == 0 && this.ambientType == AmbientType.EARS && !this.walkAnimation.isMoving(), this.tickCount);
    		this.tailAnimationState.updateWhen(this.getAnimationState() == 0 && this.ambientType == AmbientType.TAIL && !this.walkAnimation.isMoving(), this.tickCount);
    		this.trumpetAnimationState.updateWhen(this.getAnimationState() == 0 && this.ambientType == AmbientType.TRUMPET && !this.walkAnimation.isMoving(), this.tickCount);
    	}
		if(this.ambientType != null)
		{
			this.ambientTick--;
			if(this.ambientTick <= 0)
			{
				this.ambientType = null;
				this.ambientTick = 0;
			}
		}
    }
    
    @Override
    public MoveProperty createMoveProperty()
    {
    	return new MoveProperty.Builder().bodyTurnY(60).turn(MoveState.WALK, 0.0F, 60.0F).build();
    }
    
	@Override
	public void playAmbientSound()
	{
		super.playAmbientSound();
		if(this.onGround() && !this.isAnimationPlaying() && !this.isJukebox())
		{
			AmbientType type = AmbientType.getRandom(this.random);
			this.ambientType = type;
			this.ambientTick = type.tick;
		}
	}
	
	@Override
	public void switchControl(MoveState state)
	{
		this.moveControl = new AnimationMoveControl<>(this);
		this.lookControl = new AnimationLookControl<>(this);
		this.navigation = new NoSpinGroundPathNavigation(this, this.level, 0.25F);
	}
	
	@Override
	public void onEat(BlockPos pos)
	{
		Vec3 trunk = this.modelPartPos.getPos("trunk4");
		BlockPos trunkPos = BlockPos.containing(trunk);
		if(pos.distSqr(trunkPos) <= 2.5F)
		{
			if(ForgeEventFactory.getMobGriefingEvent(this.level, this))
			{
				this.level.destroyBlock(pos, false);
			}
			this.setAnimationState(6);
			this.setAnimationTick(20);
			this.getNavigation().stop();
		}
	}
    
    @Override
    public boolean canMove() 
    {
    	return super.canMove() && !this.isBaby();
    }
    
    @Override
    public boolean canLook()
    {
    	return super.canLook() && !this.isBaby();
    }
    
    @Override
    protected void updateWalkAnimation(float pPartialTick) 
    {
        float f = Math.min(pPartialTick * 8.0F, 1.0F);
        this.walkAnimation.update(f, 0.4F);
    }

	@Override
	public AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) 
	{
		if(!this.isBaby())
		{
			FrostomperEntity baby = BFTPEntities.FROSTOMPER.get().create(pLevel);
			baby.getAttribute(Attributes.MAX_HEALTH).setBaseValue(30.0F);
			baby.setHealth(baby.getMaxHealth());
			baby.property = new MoveProperty.Builder().build();
			return baby;
		}
		return null;
	}
	
	@Override
	public void finalizeSpawnChildFromBreeding(ServerLevel pLevel, Animal pAnimal, AgeableMob pBaby) 
	{
		pBaby.getAttribute(Attributes.MAX_HEALTH).setBaseValue(30.0F);
		pBaby.setHealth(pBaby.getMaxHealth());
		super.finalizeSpawnChildFromBreeding(pLevel, pAnimal, pBaby);
	}
	
	@Override
	public boolean isAlliedTo(Entity pEntity) 
	{
		if(pEntity instanceof FrostomperEntity)
		{
			return true;
		}
		return super.isAlliedTo(pEntity);
	}
	
	@Override
	protected void doPush(Entity pEntity)
	{
		if(pEntity instanceof FrostomperEntity)
		{
			return;
		}
		super.doPush(pEntity);
	}
	
	public int getDirectionalStompAnimation(LivingEntity target)
	{
		double dx = target.getX() - this.getX();
		double dz = target.getZ() - this.getZ();
		float yaw = (float) Math.toRadians(this.getYRot());
		double localSide = Math.cos(yaw) * dx + Math.sin(yaw) * dz;
		return localSide >= 0.0D ? 2 : 1;
	}

	public Vec3 getLegPos(int animationState)
	{
		double left = 0.0D;
		double forwards = 0.0D;
		if(animationState == 1)
		{
			left = -0.5D;
			forwards = 1.0D;
		}
		else if(animationState == 2)
		{
			left = 0.5D;
			forwards = 1.0D;
		}
		else if(animationState == 5)
		{
			forwards = 1.0D;
		}
		return BFTPUtil.getViewVector(this.position(), 0.0F, this.getYRot(), left, 0.0D, forwards);
	}
	
	public static enum AmbientType
	{
		EARS(21),
		TAIL(25),
		TRUMPET(30);
		
		int tick;
		
		private AmbientType(int tick) 
		{
			this.tick = tick;
		}
		
		public static AmbientType getRandom(RandomSource random)
		{
			return Util.getRandom(AmbientType.values(), random);
		}
	}
}
