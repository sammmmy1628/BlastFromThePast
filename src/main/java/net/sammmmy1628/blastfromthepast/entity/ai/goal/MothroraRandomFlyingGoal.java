package net.sammmmy1628.blastfromthepast.entity.ai.goal;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;

public class MothroraRandomFlyingGoal extends WaterAvoidingRandomFlyingGoal
{
	public MothroraRandomFlyingGoal(PathfinderMob mob, double speedModifier)
	{
		super(mob, speedModifier);
		//always flying;
		this.setInterval(1);
	}
}
