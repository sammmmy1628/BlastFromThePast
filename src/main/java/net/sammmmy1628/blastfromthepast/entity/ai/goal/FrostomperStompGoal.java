package net.sammmmy1628.blastfromthepast.entity.ai.goal;

import java.util.List;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.sammmmy1628.blastfromthepast.api.ai.goal.AbstractAnimationGoal;
import net.sammmmy1628.blastfromthepast.entity.living.FrostomperEntity;

public class FrostomperStompGoal extends AbstractAnimationGoal<FrostomperEntity>
{
	public FrostomperStompGoal(FrostomperEntity mob) 
	{
		super(mob);
	}
	
	@Override
	public void start()
	{
		super.start();
		this.mob.setAnimationState(this.mob.getDirectionalStompAnimation(this.mob.getTarget()));
	}
	
	@Override
	public boolean canUse() 
	{
		if(this.mob.isBaby())
		{
			return false;
		}
		return super.canUse() && this.mob.distanceTo(this.mob.getTarget()) <= 4.0F;
	}
	
	@Override
	public void run() 
	{
		this.mob.playSound(SoundEvents.GENERIC_EXPLODE, 2.0F, 1.0F);
		float size = 2.5F;
		List<LivingEntity> list = this.mob.level.getEntitiesOfClass(LivingEntity.class, new AABB(-size, 0.0F, -size, size, size, size).move(this.mob.getLegPos(this.mob.getAnimationState())), t -> t != this.mob && !t.isAlliedTo(this.mob));
		list.forEach(t -> 
		{
			if(this.mob.doHurtTarget(t))
			{
				t.addDeltaMovement(new Vec3(0, 0.2F, 0));
				t.hurtMarked = true;
			}
		});
	}

	@Override
	public int getDuration()
	{
		return 20;
	}
	
	@Override
	public int getDelay() 
	{
		return 14;
	}

	@Override
	public int getInterval() 
	{
		return 40;
	}
}
