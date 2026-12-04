package net.sammmmy1628.blastfromthepast.entity.living;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.sammmmy1628.blastfromthepast.api.animation.AdvancedAnimationState;
import net.sammmmy1628.blastfromthepast.api.entity.animatable.AbstractAnimatableCreature;

public class MothroraEntity extends AbstractAnimatableCreature
{
	public final AdvancedAnimationState flyAnimationState = new AdvancedAnimationState(this);
	
	public MothroraEntity(EntityType<? extends TamableAnimal> pEntityType, Level pLevel)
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
    	this.flyAnimationState.animateWhen(true, this.tickCount);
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