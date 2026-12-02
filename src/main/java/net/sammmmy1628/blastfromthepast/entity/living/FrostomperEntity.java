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
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import net.sammmmy1628.blastfromthepast.api.ai.goal.LookAtTargetGoal;
import net.sammmmy1628.blastfromthepast.api.ai.goal.MoveToTargetGoal;
import net.sammmmy1628.blastfromthepast.api.animation.AdvancedAnimationState;
import net.sammmmy1628.blastfromthepast.api.entity.animatable.AbstractAnimatableAnimal;
import net.sammmmy1628.blastfromthepast.api.entity.traveling.AbstractTravelingAnimal;
import net.sammmmy1628.blastfromthepast.api.util.CommonUtil;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.entity.BFTPEntities;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.AnimalDanceGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.AnimalEatBlockGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.AnimalFollowParentGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.BabyPanicGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.FrostomperChargeGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.FrostomperCrushGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.FrostomperFlingGoal;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.FrostomperStompGoal;

public class FrostomperEntity extends AbstractTravelingAnimal
{
	public final AdvancedAnimationState idleAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState eatAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState walkAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState stompAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState stomp2AnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState flingAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState chargeAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState crushAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState danceAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState earsAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState tailAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState trumpetAnimationState = new AdvancedAnimationState(this);
	
	public AmbientType ambientType;
	public int ambientTick;
	
	public FrostomperEntity(EntityType<? extends AbstractAnimatableAnimal> pEntityType, Level pLevel) 
	{
		super(pEntityType, pLevel);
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
    }
    
    @Override
    public void onAnimationTick()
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
			return baby;
		}
		return null;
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
		return CommonUtil.getViewVector(this.position(), 0.0F, this.getYRot(), left, 0.0D, forwards);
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
