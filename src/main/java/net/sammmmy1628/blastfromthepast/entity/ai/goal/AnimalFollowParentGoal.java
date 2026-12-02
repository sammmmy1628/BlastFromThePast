package net.sammmmy1628.blastfromthepast.entity.ai.goal;

import java.util.EnumSet;

import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.animal.Animal;

public class AnimalFollowParentGoal extends FollowParentGoal
{
	public AnimalFollowParentGoal(Animal pAnimal, double pSpeedModifier)
	{
		super(pAnimal, pSpeedModifier);
		//idk why vanilla one doesn't have flag;
		this.setFlags(EnumSet.of(Flag.MOVE));
	}
}
