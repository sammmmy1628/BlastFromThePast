package net.sammmmy1628.blastfromthepast.entity.ai.control;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.sammmmy1628.blastfromthepast.entity.living.BurrelEntity;

public class BurrelMoveControl extends MoveControl
{
	public BurrelMoveControl(Mob pMob)
	{
		super(pMob);
	}

	@Override
	public void tick()
	{
		if(this.mob instanceof BurrelEntity burrel)
		{
			BlockPos log = burrel.findCedarLog();
			if(log != null)
			{
				float speed = (float) this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED);
				
				double x = log.getX() - this.mob.getX();
				//double y = log.getY() - this.mob.getY();
				double z = log.getZ() - this.mob.getZ();
				//horizontal length;
				double length = x * x + z * z;

				float yRot = (float) (Mth.atan2(z + 0.5F, x + 0.5F) * (180.0F / Math.PI)) - 90.0F;
				this.mob.setYRot(this.rotlerp(this.mob.getYRot(), yRot, 90.0F));
				
				if(length < 1.82F && this.mob.horizontalCollision)
				{
					this.mob.setZza(0.0F);
					this.mob.setYya(1.0F);
				}
				else
				{
					this.mob.setSpeed(speed);
				}
			}
		}
		//super.tick();
	}
}
