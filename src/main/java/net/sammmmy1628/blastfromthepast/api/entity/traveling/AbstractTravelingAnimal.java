package net.sammmmy1628.blastfromthepast.api.entity.traveling;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.fluids.FluidType;
import net.sammmmy1628.blastfromthepast.api.ai.control.AnimationLookControl;
import net.sammmmy1628.blastfromthepast.api.ai.control.AnimationMoveControl;
import net.sammmmy1628.blastfromthepast.api.entity.animatable.AbstractAnimatableAnimal;
import net.sammmmy1628.blastfromthepast.api.util.AnimalUtil;

public abstract class AbstractTravelingAnimal extends AbstractAnimatableAnimal implements ITraveling
{
	public AbstractTravelingAnimal(EntityType<? extends TamableAnimal> pEntityType, Level pLevel)
	{
		super(pEntityType, pLevel);
		this.moveControl = new AnimationMoveControl<>(this);
		this.lookControl = new AnimationLookControl<>(this);
	}
	
	@Override
	public void baseTick() 
	{
		int i = this.getAirSupply();
		super.baseTick();
		if(this.getTravelType() == TravelType.WATER)
		{
			AnimalUtil.handleAirSupply(this, i);
		}
	}
	
	@Override
	public boolean canBreatheUnderwater() 
	{
		return this.getTravelType() == TravelType.WATER;
	}

	@Override
	public MobType getMobType()
	{
		return this.getTravelType() == TravelType.WATER ? MobType.WATER : super.getMobType();
	}

	@Override
	public boolean checkSpawnObstruction(LevelReader pLevel)
	{
		if(this.getTravelType() == TravelType.WATER)
		{
			return pLevel.isUnobstructed(this);
		}
		return super.checkSpawnObstruction(pLevel);
	}
	
	@Override
	protected void checkFallDamage(double pY, boolean pOnGround, BlockState pState, BlockPos pPos)
	{
		if(this.getTravelType() != TravelType.AIR)
		{
			super.checkFallDamage(pY, pOnGround, pState, pPos);
		}
	}
	
	@Override
	protected void playStepSound(BlockPos pPos, BlockState pState) 
	{
		if(this.getTravelState() != TravelState.SWIM)
		{
			super.playStepSound(pPos, pState);
		}
	}
    
    @Override
    public boolean isPushedByFluid(FluidType type)
    {
		if(this.getTravelType() == TravelType.WATER)
		{
			return false;
		}
    	return super.isPushedByFluid(type);
    }
    
	@Override
	public boolean onClimbable()
	{
		if(this.getTravelType() == TravelType.AIR)
		{
			return false;
		}
		return super.onClimbable();
	}
}