package net.sammmmy1628.blastfromthepast.entity.ai.goal;

import java.util.EnumSet;
import java.util.function.Predicate;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.block.Block;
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
	
	public AnimalEatBlockGoal(AbstractBFTPAnimal animal, Block block, int range, double speedModifier)
	{
		this(animal, state -> state.is(block), range, speedModifier);
	}

	public AnimalEatBlockGoal(AbstractBFTPAnimal animal, Predicate<BlockState> predicate, int range, double speedModifier)
	{
		this.animal = animal;
		this.predicate = predicate;
		this.range = range;
		this.speedModifier = speedModifier;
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
		this.wanted = this.getWantedPos(this.range);
		return this.wanted != null && !this.animal.isBaby();
	}

	@Override
	public void tick()
	{
		this.animal.onEat(this.wanted);
	}
	
	@Override
	public void stop()
	{
		this.wanted = BlockPos.ZERO;
		this.animal.getNavigation().stop();
	}

	protected BlockPos getWantedPos(int range)
	{
		try(BulkSectionAccess access = new BulkSectionAccess(this.animal.level))
		{
			RandomSource random = this.animal.getRandom();
			BlockPos blockPos = this.animal.blockPosition();
			for(BlockPos pos : BlockPos.betweenClosed(blockPos.offset(-range, random.nextInt(2) - random.nextInt(2), -range), blockPos.offset(range, random.nextInt(2) - random.nextInt(2), range)))
			{
				BlockState blockState = access.getBlockState(pos);
				if(this.predicate.test(blockState))
				{
					return pos.immutable();
				}
			}
		}
		return null;
	}
}