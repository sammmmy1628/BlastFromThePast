package net.sammmmy1628.blastfromthepast.api.ai.goal;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.util.AirAndWaterRandomPos;
import net.minecraft.world.entity.ai.util.HoverRandomPos;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3;
import net.sammmmy1628.blastfromthepast.api.entity.traveling.ITraveling;
import net.sammmmy1628.blastfromthepast.api.entity.traveling.ITraveling.TravelState;

public class AnimationRandomStrollGoal<T extends PathfinderMob & ITraveling> extends RandomStrollGoal
{
	protected final T mob;
	protected double speedModifier;
	
	public AnimationRandomStrollGoal(T pMob, double pSpeedModifier, int pInterval, boolean pCheckNoActionTime)
	{
		super(pMob, pSpeedModifier, pInterval, pCheckNoActionTime);
		this.speedModifier = pSpeedModifier;
		this.mob = pMob;
	}
	
	@Override
	public void start() 
	{
		this.mob.getNavigation().moveTo(this.wantedX, this.wantedY, this.wantedZ, this.speedModifier);
	}
	
	@Override
	protected Vec3 getPosition()
	{
		TravelState state = this.mob.getTravelState();
		int radiusX = this.mob.getRadiusX(state);
		int radiusY = this.mob.getRadiusY(state);
		if(state == TravelState.SWIM)
		{
			//copied from RandomSwimmingGoal;
			return BehaviorUtils.getRandomSwimmablePos(this.mob, radiusX, radiusY);
		}
		if(state == TravelState.FLY)
		{
			//copied from WaterAvoidingRandomFlyingGoal;
			Vec3 view = this.mob.getViewVector(0.0F);
			Vec3 randomPos = HoverRandomPos.getPos(this.mob, radiusX, radiusY, view.x, view.z, (float) (Math.PI / 2.0F), 3, 1);
			return randomPos != null ? randomPos : AirAndWaterRandomPos.getPos(this.mob, radiusX, radiusY, -2, view.x, view.z, (Math.PI / 2.0F));
		}
		//copied from WaterAvoidingRandomStrollGoal;
		if(this.mob.isInWaterOrBubble())
		{
			Vec3 vec3 = LandRandomPos.getPos(this.mob, radiusX, radiusY);
			return vec3 == null ? super.getPosition() : vec3;
		}
		else
		{
			return this.mob.getRandom().nextFloat() >= 0.001F ? LandRandomPos.getPos(this.mob, radiusX, radiusY) : super.getPosition();
		}
	}
	
	public void setSpeedModifier(double speedModifier)
	{
		this.speedModifier = speedModifier;
	}
}
