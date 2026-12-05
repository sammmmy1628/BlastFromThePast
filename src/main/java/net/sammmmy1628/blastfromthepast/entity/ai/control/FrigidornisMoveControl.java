package net.sammmmy1628.blastfromthepast.entity.ai.control;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.sammmmy1628.blastfromthepast.entity.living.FrigidornisEntity;

public class FrigidornisMoveControl extends SmoothSwimmingMoveControl
{
	public FrigidornisMoveControl(Mob pMob, int pMaxTurnX, int pMaxTurnY, float pInWaterSpeedModifier, float pOutsideWaterSpeedModifier)
	{
		super(pMob, pMaxTurnX, pMaxTurnY, pInWaterSpeedModifier, pOutsideWaterSpeedModifier, false);
	}

	@Override
	public void tick()
	{
		if(this.mob instanceof FrigidornisEntity frigidornis)
		{
			LivingEntity target = frigidornis.getTarget();
        	if(target != null && target.isAlive() && target.isInWater())
        	{
				float speed = (float) this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED);
				
                double x = target.getX() - this.mob.getX();
                double y = target.getY() - this.mob.getY();
                double z = target.getZ() - this.mob.getZ();
				double length = x * x + y * y + z * z;
				double horizontalLength = Math.sqrt(x * x + z * z);

				float yRot = (float) (Mth.atan2(z, x) * (180.0F / Math.PI)) - 90.0F;
                float xRot = (float) (-Mth.atan2(y, horizontalLength) * (180.0F / Math.PI));
                
				this.mob.setYRot(this.rotlerp(this.mob.getYRot(), yRot, 90.0F));
				this.mob.setYHeadRot(this.mob.getYRot());
				this.mob.setYBodyRot(this.mob.getYRot());
                this.mob.setXRot(this.rotlerp(this.mob.getXRot(), xRot, 5.0F));
				
                System.out.println(length);
                
				if(length < 0.05F)
				{
					this.mob.setSpeed(0.0F);
				}
				else
				{
					//float cos = Mth.sin((float) (this.mob.getXRot() * (Math.PI / 180.0F)));
					float sin = Mth.sin((float) (this.mob.getXRot() * (Math.PI / 180.0F)));
					//zza;
					this.mob.setSpeed(speed);
					this.mob.setYya(-sin * speed);
				}
                return;
        	}
    		super.tick();
		}
	}
}
