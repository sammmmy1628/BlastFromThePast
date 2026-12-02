package net.sammmmy1628.blastfromthepast.entity.ai.goal;

import java.util.EnumSet;

import net.minecraft.world.entity.ai.goal.Goal;
import net.sammmmy1628.blastfromthepast.entity.AbstractBFTPAnimal;

public class AnimalDanceGoal extends Goal
{
	private final AbstractBFTPAnimal animal;
	
	public AnimalDanceGoal(AbstractBFTPAnimal animal)
	{
		this.animal = animal;
		this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.TARGET));
	}

	@Override
	public boolean canUse()
	{
		return this.animal.isJukebox() && this.animal.getLastHurtByMob() == null;
	}
	
	@Override
	public void stop()
	{
		this.animal.setJukebox(false);
	}
}
