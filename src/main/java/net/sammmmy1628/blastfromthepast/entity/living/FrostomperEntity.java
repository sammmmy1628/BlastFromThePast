package net.sammmmy1628.blastfromthepast.entity.living;

import net.minecraft.Util;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.sammmmy1628.blastfromthepast.api.ai.goal.LookAtTargetGoal;
import net.sammmmy1628.blastfromthepast.api.ai.goal.MoveToTargetGoal;
import net.sammmmy1628.blastfromthepast.api.ai.navigation.NoSpinGroundPathNavigation;
import net.sammmmy1628.blastfromthepast.api.animation.AdvancedAnimationState;
import net.sammmmy1628.blastfromthepast.api.util.CommonUtil;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.entity.BFTPEntities;
import net.sammmmy1628.blastfromthepast.entity.ai.control.FrostomperMoveControl;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.AnimalEatBlockGoal;

public class FrostomperEntity extends AbstractBFTPAnimal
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
	
	public FrostomperEntity(EntityType<? extends TamableAnimal> pEntityType, Level pLevel) 
	{
		super(pEntityType, pLevel);
		this.moveControl = new FrostomperMoveControl(this);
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
    	this.goalSelector.addGoal(9, new MoveToTargetGoal<>(this));
    	this.goalSelector.addGoal(9, new LookAtTargetGoal<>(this));
    	this.goalSelector.addGoal(10, new AnimalEatBlockGoal(this, t -> t.is(BFTPBlocks.GELIMELON.get()), 20, 1.2F));
    	/*this.goalSelector.addGoal(12, new RandomLookAroundGoal(this));
    	this.goalSelector.addGoal(0, new FrostomperStompGoal(this));
    	this.goalSelector.addGoal(0, new FrostomperFlingGoal(this));
    	this.goalSelector.addGoal(0, new FrostomperCrushGoal(this));
    	this.goalSelector.addGoal(8, new FrostomperChargeGoal(this));
        this.goalSelector.addGoal(7, new AnimalFollowParentGoal(this, 1.0D));
        this.goalSelector.addGoal(8, new BabyPanicGoal(this, 1.2D));*/
    	this.targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());
    }
    
    @Override
    public void tick()
    {
    	super.tick();
    	//same amount with Tremorsaurus from Alex's Caves
    	if(this.tickCount % 100 == 0 && this.getHealth() < this.getMaxHealth())
    	{
    		this.heal(2.0F);
    	}
    }
    
    @Override
    public void onAnimationTick()
    {
    	float threshold = 1.0E-5F;
		this.idleAnimationState.animateWhen(!this.isAnimationPlaying() && !CommonUtil.isMoving(this, threshold), this.tickCount);
		this.walkAnimationState.animateWhen(!this.isAnimationPlaying() && CommonUtil.isMoving(this, threshold), this.tickCount);
		
		/*this.stompAnimationState.animateWhen(this.isAnimationPlaying(1), this.tickCount);
		this.stomp2AnimationState.animateWhen(this.isAnimationPlaying(2), this.tickCount);
		this.flingAnimationState.animateWhen(this.isAnimationPlaying(3), this.tickCount);
		this.chargeAnimationState.animateWhen(this.isAnimationPlaying(4), this.tickCount);
		this.crushAnimationState.animateWhen(this.isAnimationPlaying(5), this.tickCount);
		this.eatAnimationState.animateWhen(this.isAnimationPlaying(6), this.tickCount);
		//this.danceAnimationState.animateWhen(this.isJukebox(), this.tickCount);
		this.earsAnimationState.animateWhen(this.getAnimationState() == 0 && this.ambientType == AmbientType.EARS && !this.walkAnimation.isMoving(), this.tickCount);
		this.tailAnimationState.animateWhen(this.getAnimationState() == 0 && this.ambientType == AmbientType.TAIL && !this.walkAnimation.isMoving(), this.tickCount);
		this.trumpetAnimationState.animateWhen(this.getAnimationState() == 0 && this.ambientType == AmbientType.TRUMPET && !this.walkAnimation.isMoving(), this.tickCount);*/
    }
    
    @Override
    public boolean canMoveToTarget() 
    {
    	return super.canMoveToTarget() && !this.isBaby();
    }
    
    @Override
    public boolean canLookAtTarget()
    {
    	return super.canLookAtTarget() && !this.isBaby();
    }
    
    @Override
    protected PathNavigation createNavigation(Level pLevel)
    {
    	return new NoSpinGroundPathNavigation(this, pLevel);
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
		FrostomperEntity baby = BFTPEntities.FROSTOMPER.get().create(pLevel);
		baby.getAttribute(Attributes.MAX_HEALTH).setBaseValue(30.0F);
		baby.setHealth(baby.getMaxHealth());
		return baby;
	}
    
    @Override
    public InteractionResult mobInteract(Player pPlayer, InteractionHand pHand)
    {
    	return super.mobInteract(pPlayer, pHand);
    }
	
	@Override
	public boolean isAlliedTo(Entity pEntity) 
	{
		return super.isAlliedTo(pEntity) || pEntity instanceof FrostomperEntity;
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
