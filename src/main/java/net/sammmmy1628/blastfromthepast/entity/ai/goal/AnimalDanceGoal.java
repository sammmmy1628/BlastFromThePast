package net.sammmmy1628.blastfromthepast.entity.ai.goal;

import java.util.EnumSet;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.JukeboxBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.sammmmy1628.blastfromthepast.entity.living.AbstractBFTPAnimal;

//basically copy of SnowdoDanceGoal
public class AnimalDanceGoal extends Goal
{
	protected final AbstractBFTPAnimal animal;
	protected BlockPos jukeboxPos;

	public AnimalDanceGoal(AbstractBFTPAnimal animal)
	{
		this.animal = animal;
		//prevent moving from other goals;
		this.setFlags(EnumSet.of(Flag.MOVE, Flag.JUMP, Flag.LOOK));
	}

	@Override
	public boolean canUse()
	{
		//optimization;
		if(this.animal.tickCount % 20 != 0)
		{
			return false;
		}
		//baby or passenger don't dance;
		if(this.animal.isPassenger() || this.animal.isBaby())
		{
			return false;
		}
		this.jukeboxPos = this.findJukebox();
		return this.jukeboxPos != null;
	}

	@Override
	public boolean canContinueToUse()
	{
		return this.jukeboxPos != null && this.isJukeboxPlaying(this.jukeboxPos) && this.animal.distanceToSqr(this.jukeboxPos.getX() + 0.5, this.jukeboxPos.getY() + 0.5, this.jukeboxPos.getZ() + 0.5) < 16.0D;
	}

	@Override
	public void start()
	{
		//just in case animal need different behavior;
		this.animal.onJukeboxStart();
		this.animal.getNavigation().stop();
	}

	@Override
	public void stop()
	{
		//just in case animal need different behavior;
		this.animal.onJukeboxStop();
		this.jukeboxPos = null;
	}

	@Override
	public void tick()
	{
		if(this.jukeboxPos != null)
		{
			//keep reset animation tick;
			this.animal.onJukeboxStart();
			//keep look jukebox;
			this.animal.getLookControl().setLookAt(this.jukeboxPos.getX() + 0.5, this.jukeboxPos.getY() + 1.0, this.jukeboxPos.getZ() + 0.5);
		}
	}

	private BlockPos findJukebox()
	{
		BlockPos blockPos = this.animal.blockPosition();
		//vanilla's setRecordPlayingNearby is inflate(3.0D), which is 3 block in all direction;
		for(BlockPos pos : BlockPos.betweenClosed(blockPos.offset(-3, -3, -3), blockPos.offset(3, 3, 3)))
		{
			if(this.isJukeboxPlaying(pos))
			{
				return pos.immutable();
			}
		}
		return null;
	}

	private boolean isJukeboxPlaying(BlockPos pos)
	{
		BlockState state = this.animal.level.getBlockState(pos);
		return state.is(Blocks.JUKEBOX) && state.getValue(JukeboxBlock.HAS_RECORD);
	}
}
