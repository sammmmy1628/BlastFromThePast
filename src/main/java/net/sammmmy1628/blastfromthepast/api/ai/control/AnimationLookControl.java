package net.sammmmy1628.blastfromthepast.api.ai.control;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.LookControl;
import net.sammmmy1628.blastfromthepast.api.entity.traveling.ITraveling;

public class AnimationLookControl<T extends Mob & ITraveling> extends LookControl
{
	protected final T mob;
	
	public AnimationLookControl(T pMob) 
	{
		super(pMob);
		this.mob = pMob;
	}

	@Override
	protected boolean resetXRotOnTick() 
	{
		return this.mob.resetXRotOnTick();
	}
}
