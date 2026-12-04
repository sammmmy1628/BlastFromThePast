package net.sammmmy1628.blastfromthepast.block;

import java.util.function.Supplier;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.TallGrassBlock;
import net.minecraft.world.level.block.state.BlockState;

public class PlantBlock extends TallGrassBlock
{
	protected final Supplier<Block> supplier;
	protected final boolean isBonemealable;
	
	//not bonemealable;
	public PlantBlock(Properties pProperties)
	{
		this(pProperties, null, false);
	}
	
	public PlantBlock(Properties pProperties, Supplier<Block> supplier)
	{
		this(pProperties, supplier, true);
	}

	public PlantBlock(Properties pProperties, Supplier<Block> supplier, boolean isBonemealable)
	{
		super(pProperties);
		this.supplier = supplier;
		this.isBonemealable = isBonemealable;
	}
	
	@Override
	public boolean isValidBonemealTarget(LevelReader pLevel, BlockPos pPos, BlockState pState, boolean pIsClient)
	{
		return this.isBonemealable;
	}

	//modified version of super method;
	@Override
	public void performBonemeal(ServerLevel pLevel, RandomSource pRandom, BlockPos pPos, BlockState pState)
	{
		if(this.supplier != null)
		{
			Block doublePlantblock = this.supplier.get();
			BlockState blockState = doublePlantblock.defaultBlockState();
			if(blockState.canSurvive(pLevel, pPos) && pLevel.isEmptyBlock(pPos.above()))
			{
				DoublePlantBlock.placeAt(pLevel, blockState, pPos, 2);
			}
		}
	}
}
