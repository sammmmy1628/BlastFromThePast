package net.sammmmy1628.blastfromthepast.entity.living;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.level.Level;
import net.sammmmy1628.blastfromthepast.api.util.CommonUtil;

public class FrigidornisEntity extends AbstractBFTPAnimal
{
	public final AnimationState idleBreakOneAnimationState = new AnimationState();
	
	//transient data;
	private int ambientTick;
	
	public FrigidornisEntity(EntityType<? extends TamableAnimal> pEntityType, Level pLevel)
	{
		super(pEntityType, pLevel);
	}
	
    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
    			.add(Attributes.MAX_HEALTH, 14.0F)
    			.add(Attributes.MOVEMENT_SPEED, 0.2F);
    }
    
    @Override
    protected void registerGoals()
    {
    	this.goalSelector.addGoal(10, new WaterAvoidingRandomStrollGoal(this, 1.0F));
    	this.goalSelector.addGoal(10, new RandomLookAroundGoal(this));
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
    }
    
    @Override
    public void onAnimationTick()
    {
    	float threshold = 1.0E-1F;
    	this.idleAnimationState.animateWhen(!this.isAnimationPlaying() && !CommonUtil.isMoving(this, threshold), this.tickCount);
    	this.walkAnimationState.animateWhen(!this.isAnimationPlaying() && CommonUtil.isMoving(this, threshold), this.tickCount);
    	
    	//if idle is playing rn;
    	if(this.stateHolder.currentState() == this.idleAnimationState)
    	{
    		//1% per 10 seconds;
    		if(this.tickCount % 200 == 0 && this.random.nextFloat() <= 0.01F && !this.idleBreakOneAnimationState.isStarted())
    		{
    			this.idleBreakOneAnimationState.startIfStopped(this.tickCount);
    			this.ambientTick = this.convertToTick(2.0F);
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
}