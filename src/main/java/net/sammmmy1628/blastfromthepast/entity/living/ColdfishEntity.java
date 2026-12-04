package net.sammmmy1628.blastfromthepast.entity.living;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.sammmmy1628.blastfromthepast.api.animation.AdvancedAnimationState;

public class ColdfishEntity extends AbstractBFTPAnimal
{
	public final AdvancedAnimationState swimAnimationState = new AdvancedAnimationState(this);
	public final AdvancedAnimationState flopAnimationState = new AdvancedAnimationState(this);
	
	public ColdfishEntity(EntityType<? extends TamableAnimal> pEntityType, Level pLevel)
	{
		super(pEntityType, pLevel);
	}
	
    public static AttributeSupplier.Builder createAttributes()
    {
        return Mob.createMobAttributes()
    			.add(Attributes.MAX_HEALTH, 16.0F)
    			.add(Attributes.MOVEMENT_SPEED, 0.3F);
    }
    
    @Override
    protected void registerGoals()
    {
    	
    }
    
    @Override
    public void onAnimationTick()
    {
    	
    }
    
    @Override
    public float getBabyMaxHealth()
    {
    	return 3.0F;
    }
    
    @Override
    public MoveType getMoveType()
    {
    	return MoveType.WATER;
    }
}