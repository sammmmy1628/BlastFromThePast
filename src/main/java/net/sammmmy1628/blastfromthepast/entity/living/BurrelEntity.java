package net.sammmmy1628.blastfromthepast.entity.living;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.sammmmy1628.blastfromthepast.api.util.AnimalUtil;
import net.sammmmy1628.blastfromthepast.api.util.CommonUtil;
import net.sammmmy1628.blastfromthepast.entity.ai.control.BurrelMoveControl;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.AnimalDanceGoal;
import net.sammmmy1628.blastfromthepast.tags.BFTPBlockTags;

public class BurrelEntity extends AbstractBFTPAnimal
{
	public final AnimationState lookAnimationState = new AnimationState();
	
	//transient data;
	private int ambientTick;
	
	public BurrelEntity(EntityType<? extends TamableAnimal> pEntityType, Level pLevel)
	{
		super(pEntityType, pLevel);
		this.moveControl = new BurrelMoveControl(this);
	}
	
    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
    			.add(Attributes.MAX_HEALTH, 6.0F)
    			.add(Attributes.MOVEMENT_SPEED, 0.3F);
    }
    
    @Override
    protected void registerGoals()
    {
    	this.goalSelector.addGoal(0, new AnimalDanceGoal(this));
    	//this.goalSelector.addGoal(10, new WaterAvoidingRandomStrollGoal(this, 1.0F));
    	//this.goalSelector.addGoal(10, new RandomLookAroundGoal(this));
    }
    
    @Override
    public void tick()
    {
    	super.tick();
    	//slow heal;
    	if(this.tickCount % 200 == 0 && this.getHealth() < this.getMaxHealth())
    	{
    		this.heal(1.0F);
    	}
    }
    
    @Override
    public void onAnimationTick()
    {
    	float threshold = 1.0E-1F;
    	this.idleAnimationState.animateWhen(!this.isAnimationPlaying() && !CommonUtil.isMoving(this, threshold), this.tickCount);
    	this.walkAnimationState.animateWhen(!this.isAnimationPlaying() && CommonUtil.isMoving(this, threshold), this.tickCount);
    	this.danceAnimationState.animateWhen(this.isAnimationPlaying(-1), this.tickCount);
    	this.eatAnimationState.animateWhen(this.isAnimationPlaying(-2), this.tickCount);
    	this.sleepAnimationState.animateWhen(this.isAnimationPlaying(-3), this.tickCount);
    	
    	//if idle is playing rn;
    	if(this.stateHolder.currentState() == this.idleAnimationState)
    	{
    		//1% per 10 seconds;
    		if(this.tickCount % 200 == 0 && this.random.nextFloat() <= 0.01F && !this.lookAnimationState.isStarted())
    		{
    			this.lookAnimationState.startIfStopped(this.tickCount);
    			this.ambientTick = CommonUtil.convertToTick(2.0F);
    		}
    	}
    	
    	//stop if tick is passed or idle isn't playing rn;
    	if(this.ambientTick-- <= 0 || this.stateHolder.currentState() != this.idleAnimationState)
    	{
    		this.lookAnimationState.stop();
    		this.ambientTick = 0;
    	}
    }
    
    @Override
    public void travel(Vec3 pTravelVector)
    {
		BlockPos log = this.findCedarLog();
		if(log != null && this.horizontalCollision)
		{
			AnimalUtil.travel(this, pTravelVector, 0.1F);
			return;
		}
    	super.travel(pTravelVector);
    }
    
    @Override
    public float getBabyMaxHealth()
    {
    	return 3.0F;
    }
    
    public BlockPos findCedarLog()
    {
		BlockPos blockPos = this.blockPosition();
		for(BlockPos pos : BlockPos.betweenClosed(blockPos.offset(-5, 0, -5), blockPos.offset(5, 1, 5)))
		{
			if(this.level.getBlockState(pos).is(BFTPBlockTags.CEDAR_LOGS))
			{
				return pos.immutable();
			}
		}
		return null;
    }
}
