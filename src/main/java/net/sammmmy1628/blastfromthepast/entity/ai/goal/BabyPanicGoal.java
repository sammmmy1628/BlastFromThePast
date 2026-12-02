package net.sammmmy1628.blastfromthepast.entity.ai.goal;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.PanicGoal;

public class BabyPanicGoal extends PanicGoal
{
	public BabyPanicGoal(PathfinderMob pMob, double pSpeedModifier)
	{
		super(pMob, pSpeedModifier);
	}
	
	@Override
	public boolean canUse()
	{
		return super.canUse() && this.mob.isBaby();
	}
}
