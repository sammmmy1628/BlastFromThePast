package net.sammmmy1628.blastfromthepast.entity.living;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.sammmmy1628.blastfromthepast.api.entity.animatable.AbstractAnimatableCreature;
import net.sammmmy1628.blastfromthepast.api.util.AnimalUtil;

public class MothroraEntity extends AbstractAnimatableCreature
{
	public final AnimationState flyAnimationState = new AnimationState();
	
	public MothroraEntity(EntityType<? extends PathfinderMob> pEntityType, Level pLevel)
	{
		super(pEntityType, pLevel);
	}
	
    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
    			.add(Attributes.MAX_HEALTH, 2.0F)
    			.add(Attributes.MOVEMENT_SPEED, 0.3F);
    }
    
    @Override
    protected void registerGoals()
    {
    	
    }
    
    @Override
    public void onAnimationTick()
    {
    	this.flyAnimationState.startIfStopped(this.tickCount);
    }
    
    @Override
    public void travel(Vec3 pTravelVector)
    {
    	AnimalUtil.travel(this, pTravelVector, 0.1F);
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
}