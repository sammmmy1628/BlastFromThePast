package net.sammmmy1628.blastfromthepast.entity.ai.goal;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.sammmmy1628.blastfromthepast.api.ai.goal.AbstractAnimationGoal;
import net.sammmmy1628.blastfromthepast.api.util.CommonUtil;
import net.sammmmy1628.blastfromthepast.entity.living.FrostomperEntity;

public class FrostomperFlingGoal extends AbstractAnimationGoal<FrostomperEntity>
{
	public FrostomperFlingGoal(FrostomperEntity mob) 
	{
		super(mob);
	}
	
	@Override
	public void start()
	{
		super.start();
		this.mob.setAnimationState(3);
	}
	
	@Override
	public boolean canUse() 
	{
		if(this.mob.isBaby())
		{
			return false;
		}
		return super.canUse() && this.mob.distanceTo(this.mob.getTarget()) <= 3.0F;
	}
	
	@Override
	public void run() 
	{
		if(this.mob.getTarget() != null && this.mob.distanceTo(this.mob.getTarget()) <= 3.0F)
		{
			Entity target = this.mob.getTarget();
			if(this.mob.doHurtTarget(target))
			{
				Vec3 motion = CommonUtil.getVectorTowards(this.mob.position(), target.position(), 2.5F);
				target.setDeltaMovement(motion.x, 0.8F, motion.z);
				target.hurtMarked = true;
			}
		}
	}

	@Override
	public int getDuration()
	{
		return 15;
	}
	
	@Override
	public int getDelay() 
	{
		return 8;
	}

	@Override
	public int getInterval() 
	{
		return 20;
	}
}
