package net.sammmmy1628.blastfromthepast.api.ai.control;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.sammmmy1628.blastfromthepast.api.entity.traveling.ITraveling;
import net.sammmmy1628.blastfromthepast.api.entity.traveling.ITraveling.TravelState;

public class AnimationMoveControl<T extends Mob & ITraveling> extends MoveControl
{
	protected final T mob;
	protected boolean hoversInPlace;
	protected float inWaterSpeedModifier = 1.0F;
	protected float outsideWaterSpeedModifier = 1.0F;
	protected boolean applyGravity;

	public AnimationMoveControl(T pMob)
	{
		super(pMob);
		this.mob = pMob;
	}

	@Override
	public void tick()
	{
		TravelState state = this.mob.getTravelState();
		float turnX = this.mob.getTurnX(state);
		float turnY = this.mob.getTurnY(state);
		if(state == TravelState.SWIM)
		{
			this.tickSwim(turnX, turnY);
			return;
		}
		if(state == TravelState.FLY)
		{
			this.tickFly(turnX, turnY);
			return;
		}
		this.tickWalk(turnY);
	}

	//copied from SmoothSwimmingMoveControl;
	public void tickSwim(float turnX, float turnY)
	{
		if(this.applyGravity && this.mob.isInWater())
		{
			this.mob.setDeltaMovement(this.mob.getDeltaMovement().add(0.0D, 0.005D, 0.0D));
		}

		if(this.operation == MoveControl.Operation.MOVE_TO && !this.mob.getNavigation().isDone())
		{
			double d0 = this.wantedX - this.mob.getX();
			double d1 = this.wantedY - this.mob.getY();
			double d2 = this.wantedZ - this.mob.getZ();
			double d3 = d0 * d0 + d1 * d1 + d2 * d2;
			if(d3 < 2.5000003E-7F)
			{
				this.mob.setZza(0.0F);
			}
			else
			{
				float f = (float) (Mth.atan2(d2, d0) * (180.0F / Math.PI)) - 90.0F;
				this.mob.setYRot(this.rotlerp(this.mob.getYRot(), f, turnY));
				this.mob.yBodyRot = this.mob.getYRot();
				this.mob.yHeadRot = this.mob.getYRot();
				float f1 = (float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED));
				if(this.mob.isInWater())
				{
					this.mob.setSpeed(f1 * this.inWaterSpeedModifier);
					double d4 = Math.sqrt(d0 * d0 + d2 * d2);
					if(Math.abs(d1) > 1.0E-5F || Math.abs(d4) > 1.0E-5F)
					{
						float f3 = -((float) (Mth.atan2(d1, d4) * (180.0F / Math.PI)));
						f3 = Mth.clamp(Mth.wrapDegrees(f3), (-turnX), turnX);
						this.mob.setXRot(this.rotlerp(this.mob.getXRot(), f3, 5.0F));
					}

					float f6 = Mth.cos(this.mob.getXRot() * ((float) Math.PI / 180.0F));
					float f4 = Mth.sin(this.mob.getXRot() * ((float) Math.PI / 180.0F));
					this.mob.zza = f6 * f1;
					this.mob.yya = -f4 * f1;
				}
				else
				{
					float f5 = Math.abs(Mth.wrapDegrees(this.mob.getYRot() - f));
					float f2 = getTurningSpeedFactor(f5);
					this.mob.setSpeed(f1 * this.outsideWaterSpeedModifier * f2);
				}

			}
		}
		else
		{
			this.mob.setSpeed(0.0F);
			this.mob.setXxa(0.0F);
			this.mob.setYya(0.0F);
			this.mob.setZza(0.0F);
		}
	}

	//copied from FlyingMoveControl;
	public void tickFly(float turnX, float turnY)
	{
		if(this.operation == MoveControl.Operation.MOVE_TO)
		{
			this.operation = MoveControl.Operation.WAIT;
			this.mob.setNoGravity(true);
			double d0 = this.wantedX - this.mob.getX();
			double d1 = this.wantedY - this.mob.getY();
			double d2 = this.wantedZ - this.mob.getZ();
			double d3 = d0 * d0 + d1 * d1 + d2 * d2;
			if(d3 < 2.5000003E-7F)
			{
				this.mob.setYya(0.0F);
				this.mob.setZza(0.0F);
				return;
			}

			float f = (float) (Mth.atan2(d2, d0) * (180.0F / Math.PI)) - 90.0F;
			this.mob.setYRot(this.rotlerp(this.mob.getYRot(), f, turnY));
			float f1;
			if(this.mob.onGround())
			{
				f1 = (float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED));
			}
			else
			{
				f1 = (float) (this.speedModifier * this.mob.getAttributeValue(Attributes.FLYING_SPEED));
			}

			this.mob.setSpeed(f1);
			double d4 = Math.sqrt(d0 * d0 + d2 * d2);
			if(Math.abs(d1) > 1.0E-5F || Math.abs(d4) > 1.0E-5F)
			{
				float f2 = (float) (-(Mth.atan2(d1, d4) * 180.0F / Math.PI));
				this.mob.setXRot(this.rotlerp(this.mob.getXRot(), f2, turnX));
				this.mob.setYya(d1 > 0.0D ? f1 : -f1);
			}
		}
		else
		{
			if(!this.hoversInPlace)
			{
				this.mob.setNoGravity(false);
			}

			this.mob.setYya(0.0F);
			this.mob.setZza(0.0F);
		}
	}

	//copy of super method, but changed fixed 90.0F in rotlerp;
	public void tickWalk(float turnY)
	{
		if(this.operation == MoveControl.Operation.STRAFE)
		{
			float f = (float) this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED);
			float f1 = (float) this.speedModifier * f;
			float f2 = this.strafeForwards;
			float f3 = this.strafeRight;
			float f4 = Mth.sqrt(f2 * f2 + f3 * f3);
			if(f4 < 1.0F)
			{
				f4 = 1.0F;
			}

			f4 = f1 / f4;
			f2 *= f4;
			f3 *= f4;
			float f5 = Mth.sin(this.mob.getYRot() * ((float) Math.PI / 180.0F));
			float f6 = Mth.cos(this.mob.getYRot() * ((float) Math.PI / 180.0F));
			float f7 = f2 * f6 - f3 * f5;
			float f8 = f3 * f6 + f2 * f5;
			if(!this.isWalkable(f7, f8))
			{
				this.strafeForwards = 1.0F;
				this.strafeRight = 0.0F;
			}

			this.mob.setSpeed(f1);
			this.mob.setZza(this.strafeForwards);
			this.mob.setXxa(this.strafeRight);
			this.operation = MoveControl.Operation.WAIT;
		}
		else if(this.operation == MoveControl.Operation.MOVE_TO)
		{
			this.operation = MoveControl.Operation.WAIT;
			double d0 = this.wantedX - this.mob.getX();
			double d1 = this.wantedZ - this.mob.getZ();
			double d2 = this.wantedY - this.mob.getY();
			double d3 = d0 * d0 + d2 * d2 + d1 * d1;
			if(d3 < 2.5000003E-7F)
			{
				this.mob.setZza(0.0F);
				return;
			}

			float f9 = (float) (Mth.atan2(d1, d0) * (180.0F / Math.PI)) - 90.0F;
			this.mob.setYRot(this.rotlerp(this.mob.getYRot(), f9, turnY));
			this.mob.setSpeed((float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
			BlockPos blockPos = this.mob.blockPosition();
			BlockState blockstate = this.mob.level.getBlockState(blockPos);
			VoxelShape voxelShape = blockstate.getCollisionShape(this.mob.level, blockPos);
			if(d2 > this.mob.getStepHeight() && d0 * d0 + d1 * d1 < Math.max(1.0F, this.mob.getBbWidth()) || !voxelShape.isEmpty() && this.mob.getY() < voxelShape.max(Direction.Axis.Y) + blockPos.getY() && !blockstate.is(BlockTags.DOORS) && !blockstate.is(BlockTags.FENCES))
			{
				this.mob.getJumpControl().jump();
				this.operation = MoveControl.Operation.JUMPING;
			}
		}
		else if(this.operation == MoveControl.Operation.JUMPING)
		{
			this.mob.setSpeed((float) (this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
			if(this.mob.onGround())
			{
				this.operation = MoveControl.Operation.WAIT;
			}
		}
		else
		{
			this.mob.setZza(0.0F);
		}
	}
	
	public void hoversInPlace(boolean hoversInPlace)
	{
		this.hoversInPlace = hoversInPlace;
	}
	
	public void inWaterSpeedModifier(float inWaterSpeedModifier)
	{
		this.inWaterSpeedModifier = inWaterSpeedModifier;
	}
	
	public void outsideWaterSpeedModifier(float outsideWaterSpeedModifier)
	{
		this.outsideWaterSpeedModifier = outsideWaterSpeedModifier;
	}
	
	public void applyGravity(boolean applyGravity)
	{
		this.applyGravity = applyGravity;
	}

	protected boolean isWalkable(float pRelativeX, float pRelativeZ)
	{
		PathNavigation pathNavigation = this.mob.getNavigation();
		if(pathNavigation != null)
		{
			NodeEvaluator nodeEvaluator = pathNavigation.getNodeEvaluator();
			if(nodeEvaluator != null && nodeEvaluator.getBlockPathType(this.mob.level, Mth.floor(this.mob.getX() + pRelativeX), this.mob.getBlockY(), Mth.floor(this.mob.getZ() + pRelativeZ)) != BlockPathTypes.WALKABLE)
			{
				return false;
			}
		}
		return true;
	}

	protected static float getTurningSpeedFactor(float value)
	{
		return 1.0F - Mth.clamp((value - 10.0F) / 50.0F, 0.0F, 1.0F);
	}
}