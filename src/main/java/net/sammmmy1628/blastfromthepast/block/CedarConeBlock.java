package net.sammmmy1628.blastfromthepast.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CedarConeBlock extends Block {

	//total cone size = width 5, height 7;
	//position is 5.5 in both x z;
	//start from 5.5 and move toward 5 = 10.5;
    private static final VoxelShape SHAPE = Block.box(5.5, 0.0, 5.5, 10.5, 7.0, 10.5);

    public CedarConeBlock(Properties props) {
        super(props);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
}
