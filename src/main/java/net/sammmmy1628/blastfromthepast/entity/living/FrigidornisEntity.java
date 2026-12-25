package net.sammmmy1628.blastfromthepast.entity.living;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import net.sammmmy1628.blastfromthepast.api.ai.navigation.NoSpinWaterBoundPathNavigation;
import net.sammmmy1628.blastfromthepast.api.animation.AdvancedAnimationState;
import net.sammmmy1628.blastfromthepast.api.util.AnimalUtil;
import net.sammmmy1628.blastfromthepast.api.util.CommonUtil;
import net.sammmmy1628.blastfromthepast.entity.ai.control.FrigidornisMoveControl;

public class FrigidornisEntity extends AbstractBFTPAnimal
{
	public final AnimationState idleBreakOneAnimationState = new AnimationState();
	public final AdvancedAnimationState swimStartAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState swimAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState swimEndAnimationState = new AdvancedAnimationState(this);
	
	//transient data;
	private int ambientTick;
	
	public FrigidornisEntity(EntityType<? extends TamableAnimal> pEntityType, Level pLevel)
	{
		super(pEntityType, pLevel);
		this.setPathfindingMalus(BlockPathTypes.WATER_BORDER, 0.0F);
		this.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
	}
	
    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
    			.add(Attributes.MAX_HEALTH, 14.0F)
    			.add(Attributes.ATTACK_DAMAGE, 8.0F)
    			.add(Attributes.FOLLOW_RANGE, 30.0F)
    			.add(Attributes.MOVEMENT_SPEED, 0.2F);
    }
    
    @Override
    protected void registerGoals()
    {
    	this.goalSelector.addGoal(10, new WaterAvoidingRandomStrollGoal(this, 1.0F));
    	this.goalSelector.addGoal(10, new RandomLookAroundGoal(this));
    	this.goalSelector.addGoal(0, new MeleeAttackGoal(this, 1.0F, true));
    	this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(this, ColdfishEntity.class, false));
    }
    
    @Override
    public void tick()
    {
    	super.tick();
    	//average heal;
    	if(this.tickCount % 100 == 0 && this.getHealth() < this.getMaxHealth())
    	{
    		this.heal(1.0F);
    	}
    	
    	if(this.getTarget() !=  null && this.getTarget().isAlive())
    	{
        	if(!this.isAnimationPlaying() && !this.isInWater())
        	{
        		this.jumpToWater();
        	}
    	}
    	
    	if(this.isAnimationPlaying(2))
    	{
    		//target is invalid or outside water;
        	if(this.getTarget() == null || !this.getTarget().isAlive() || !this.getTarget().isInWater())
        	{
        		//swim end;
        		//this.setAnimationState(3);
        		//this.setAnimationTick(10);
        		//reset control;
        		//this.switchControl(false);
        	}
    	}
    }
    
    @Override
    public void onAnimationTick()
    {
    	float threshold = 1.0E-1F;
    	this.idleAnimationState.animateWhen(!this.isAnimationPlaying() && !CommonUtil.isMoving(this, threshold), this.tickCount);
    	this.walkAnimationState.animateWhen(!this.isAnimationPlaying() && CommonUtil.isMoving(this, threshold), this.tickCount);
    	this.swimStartAnimationState.animateWhen(this.isAnimationPlaying(1), this.tickCount);
    	this.swimAnimationState.animateWhen(this.isAnimationPlaying(2), this.tickCount);
    	this.swimEndAnimationState.animateWhen(this.isAnimationPlaying(3), this.tickCount);
    	
    	//if idle is playing rn;
    	if(this.stateHolder.currentState() == this.idleAnimationState)
    	{
    		//1% per 10 seconds;
    		if(this.tickCount % 200 == 0 && this.random.nextFloat() <= 0.01F && !this.idleBreakOneAnimationState.isStarted())
    		{
    			this.idleBreakOneAnimationState.startIfStopped(this.tickCount);
    			this.ambientTick = CommonUtil.convertToTick(2.0F);
    		}
    	}
    	
    	//stop if tick is passed or idle isn't playing rn;
    	if(this.ambientTick-- <= 0 || this.stateHolder.currentState() != this.idleAnimationState)
    	{
    		this.idleBreakOneAnimationState.stop();
    		this.ambientTick = 0;
    	}
    }
    
    @Override
    public boolean onAnimationEnd(int state)
    {
    	//swim start;
    	if(state == 1)
    	{
    		this.setAnimationState(2);
    		this.setAnimationTick(20);
    		return false;
    	}
    	//swimming;
    	if(state == 2)
    	{
    		//prevent reset;
    		return false;
    	}
    	return super.onAnimationEnd(state);
    }
    
    @Override
    public boolean isAnimationPlaying()
    {
    	//ignore tick check for swimming;
    	if(this.getAnimationState() == 2)
    	{
    		return true;
    	}
    	return super.isAnimationPlaying();
    }
    
    @Override
    public void travel(Vec3 pTravelVector)
    {
    	//swimming;
    	if(this.isAnimationPlaying(2) && this.isInWater())
    	{
    		AnimalUtil.travel(this, pTravelVector, 0.2F);
    		return;
    	}
    	super.travel(pTravelVector);
    }
    
    @Override
    public AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent)
    {
    	//no baby cause no assets;
    	return null;
    }
    
    @Override
    public float getBabyMaxHealth()
    {
    	return 6.0F;
    }
    
    @Override
    public MoveType getMoveType()
    {
    	//swimming;
    	if(this.isAnimationPlaying(2))
    	{
    		return MoveType.WATER;
    	}
    	return super.getMoveType();
    }
    
    public void jumpToWater()
    {
    	//1 block forward;
    	Vec3 view = CommonUtil.getViewVector(this.position(), 0.0F, this.getYHeadRot(), 1.0F);
    	BlockPos blockPos = BlockPos.containing(view).below();
		//next pos is water;
    	if(!this.level.getFluidState(blockPos).isEmpty())
    	{
        	if(this.onGround())
        	{
        		//jump;
            	this.addDeltaMovement(new Vec3(0.0F, 0.3F, 0.0F));
        	}
        	else
        	{
        		//slightly above;
        		Vec3 motion = CommonUtil.getVectorToward(this.position(), view, 0.5F);
        		this.addDeltaMovement(motion);
        		//swimming start;
        		this.setAnimationState(1);
        		this.setAnimationTick(10);
        		//switch to swimming controls;
            	this.switchControl(true);
            	//stop navigation;
            	this.getNavigation().stop();
            	//sync rotation;
            	CommonUtil.syncBodyToHead(this);
        	}
    	}
    }
    
    public void switchControl(boolean isWater)
    {
    	//only server side;
    	if(!this.level.isClientSide)
    	{
        	if(isWater)
        	{
        		this.moveControl = new FrigidornisMoveControl(this, 85, 10, 0.1F, 0.1F);
        		this.lookControl = new SmoothSwimmingLookControl(this, 10);
        		this.navigation = new NoSpinWaterBoundPathNavigation(this, this.level);
        	}
        	else
        	{
        		this.moveControl = new MoveControl(this);
        		this.lookControl = new LookControl(this);
        		this.navigation = this.createNavigation(this.level);
        	}
    	}
    }
}