package net.sammmmy1628.blastfromthepast.entity.ai.control;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.entity.living.AbstractBFTPAnimal;

public class FrostomperMoveControl extends MoveControl
{
	public FrostomperMoveControl(Mob pMob)
	{
		super(pMob);
	}

	@Override
	public void tick()
	{
		if(this.mob instanceof AbstractBFTPAnimal animal)
		{
			BlockPos wanted = animal.wanted;
			BlockHitResult blockHit = animal.level.clip(new ClipContext(this.mob.getEyePosition(), Vec3.atCenterOf(wanted), ClipContext.Block.COLLIDER, ClipContext.Fluid.ANY, animal));
			BlockPos blockPos = blockHit.getBlockPos();
			BlockState blockState = animal.level.getBlockState(blockPos);
			if(!wanted.equals(BlockPos.ZERO) && blockState.is(BFTPBlocks.GELIMELON.get()))
			{
				double x = wanted.getX() - this.mob.getX();
				double y = wanted.getY() - this.mob.getY();
				double z = wanted.getZ() - this.mob.getZ();

				double dist = Math.sqrt(x * x + y * y + z * z);
				
				System.out.println(dist);
				if(dist < 3.0F)
				{
					this.mob.setSpeed(0.0F);
					this.mob.getNavigation().stop();
					animal.wanted = BlockPos.ZERO;
				}
				else
				{
					this.mob.setSpeed((float)(this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
				}

				float yRot = (float) ((Mth.atan2(z + 0.5F, x + 0.5F) * (180.0F / Math.PI)) - 90.0F);
				this.mob.setYRot(this.rotlerp(this.mob.getYRot(), yRot, 90.0F));
			}
			else
			{
				System.out.println(blockState);
				super.tick();
			}
		}
	}
}
