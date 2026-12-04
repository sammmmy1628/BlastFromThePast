package net.sammmmy1628.blastfromthepast.entity.ai.goal;

import java.util.EnumSet;
import java.util.function.Predicate;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.BulkSectionAccess;
import net.sammmmy1628.blastfromthepast.entity.living.AbstractBFTPAnimal;

public class AnimalEatBlockGoal extends Goal
{
	private final AbstractBFTPAnimal animal;
	private final Predicate<BlockState> predicate;
	private final int range;
	private final double speedModifier;

	private BlockPos wanted = BlockPos.ZERO;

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
		this.animal.getNavigation().moveTo(this.wanted.getX(), this.wanted.getY(), this.wanted.getZ(), this.speedModifier);
	}

	@Override
	public boolean canUse()
	{
		if(this.animal.getTarget() != null && this.animal.getTarget().isAlive())
		{
			return false;
		}
		return this.getWantedPos(this.range) && !this.animal.isBaby();
	}

	@Override
	public void tick()
	{
		this.animal.onEat(this.wanted);
	}

	@Override
	public boolean requiresUpdateEveryTick()
	{
		return true;
	}

	protected boolean getWantedPos(int range)
	{
		try(BulkSectionAccess access = new BulkSectionAccess(this.animal.level))
		{
			for(int x = -range; x < range; x++)
			{
				for(int z = -range; z < range; z++)
				{
					BlockPos blockPos = this.animal.blockPosition().offset(x, this.animal.getRandom().nextInt(2) - this.animal.getRandom().nextInt(2), z);
					BlockState blockState = access.getBlockState(blockPos);
					if(this.predicate.test(blockState))
					{
						this.wanted = blockPos;
						return true;
					}
				}
			}
		}
		this.wanted = BlockPos.ZERO;
		this.animal.getNavigation().stop();
		return false;
	}
}