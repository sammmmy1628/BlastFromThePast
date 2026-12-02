package net.sammmmy1628.blastfromthepast.entity.ai.goal;

import java.util.EnumSet;
import java.util.function.Predicate;

import javax.annotation.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.sammmmy1628.blastfromthepast.entity.AbstractBFTPAnimal;

public class AnimalEatBlockGoal extends Goal
{
	private final AbstractBFTPAnimal animal;
	private final Predicate<BlockState> predicate;
	private final int range;
	private final double speedModifier;

	private double wantedX;
	private double wantedY;
	private double wantedZ;
	private BlockPos pos;

	public AnimalEatBlockGoal(AbstractBFTPAnimal animal, Predicate<BlockState> predicate, int range, double pSpeedModifier)
	{
		this.animal = animal;
		this.predicate = predicate;
		this.range = range;
		this.speedModifier = pSpeedModifier;
		this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
	}
	
	@Override
	public void start()
	{
		this.animal.setTarget(null);
		this.animal.getNavigation().moveTo(this.wantedX, this.wantedY, this.wantedZ, this.speedModifier);
	}

	@Override
	public boolean canUse()
	{
		return this.setWantedPos() && !this.animal.isBaby();
	}
	
	@Override
	public void tick()
	{
		if(this.pos != null)
		{
			this.animal.getLookControl().setLookAt(this.pos.getX(), this.pos.getY(), this.pos.getZ(), 30.0F, 180.0F);
			this.animal.onEat(this.pos);
		}
	}

	protected boolean setWantedPos()
	{
		Vec3 vec3 = this.getWantedPos(this.range);
		if(vec3 == null)
		{
			this.pos = null;
			this.animal.getNavigation().stop();
			return false;
		}
		else
		{
			this.wantedX = vec3.x;
			this.wantedY = vec3.y;
			this.wantedZ = vec3.z;
			return true;
		}
	}

	@Nullable
	protected Vec3 getWantedPos(int range)
	{
		BlockPos blockPos = this.animal.blockPosition();
		for(int x = -range; x < range; x++)
		{
			for(int z = -range; z < range; z++)
			{
				BlockPos pos = blockPos.offset(x, 0, z);
				if(this.predicate.test(this.animal.level.getBlockState(pos)))
				{
					this.pos = pos;
					return Vec3.atBottomCenterOf(pos);
				}
			}
		}
		return null;
	}
}