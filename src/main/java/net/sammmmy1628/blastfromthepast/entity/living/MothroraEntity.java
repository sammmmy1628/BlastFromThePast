package net.sammmmy1628.blastfromthepast.entity.living;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.sammmmy1628.blastfromthepast.api.ai.navigation.AdvancedFlyingPathNavigation;
import net.sammmmy1628.blastfromthepast.api.entity.animatable.AbstractAnimatableCreature;
import net.sammmmy1628.blastfromthepast.api.util.CommonUtil;
import net.sammmmy1628.blastfromthepast.entity.ai.goal.MothroraRandomFlyingGoal;

public class MothroraEntity extends AbstractAnimatableCreature
{
	public final AnimationState flyAnimationState = new AnimationState();
	
	public MothroraEntity(EntityType<? extends PathfinderMob> pEntityType, Level pLevel)
	{
		super(pEntityType, pLevel);
		this.moveControl = new FlyingMoveControl(this, 10, true);
		this.lookControl = new MothroraLookControl(this);
	}
	
    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
    			.add(Attributes.MAX_HEALTH, 2.0F)
    			.add(Attributes.FLYING_SPEED, 0.3F);
    }
    
    @Override
    protected void registerGoals()
    {
    	this.goalSelector.addGoal(0, new MothroraRandomFlyingGoal(this, 1.0F));
    }
    
    @Override
    protected PathNavigation createNavigation(Level pLevel)
    {
    	return new AdvancedFlyingPathNavigation(this, pLevel);
    }
    
    @Override
    public void onAnimationTick()
    {
    	this.flyAnimationState.startIfStopped(this.tickCount);
    }
    
    @Override
    public void travel(Vec3 pTravelVector)
    {
    	CommonUtil.travel(this, pTravelVector, 0.1F);
    }
    
	@Override
	protected void checkFallDamage(double pY, boolean pOnGround, BlockState pState, BlockPos pPos)
	{
		
	}
	
	@Override
	public boolean onClimbable()
	{
		return false;
	}
	
	public static class MothroraLookControl extends LookControl
	{
		public MothroraLookControl(Mob pMob)
		{
			super(pMob);
		}
		
		@Override
		protected boolean resetXRotOnTick()
		{
			return false;
		}
	}
}