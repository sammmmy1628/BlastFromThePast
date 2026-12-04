package net.sammmmy1628.blastfromthepast.misc;

import net.minecraft.data.BlockFamily;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;

public class BFTPBlockFamilies
{
	public static final BlockFamily CEDAR_PLANKS = new BlockFamily.Builder(BFTPBlocks.CEDAR_PLANKS.get()).button(BFTPBlocks.CEDAR_BUTTON.get()).fence(BFTPBlocks.CEDAR_FENCE.get()).fenceGate(BFTPBlocks.CEDAR_FENCE_GATE.get()).pressurePlate(BFTPBlocks.CEDAR_PRESSURE_PLATE.get()).sign(BFTPBlocks.CEDAR_SIGN.get(), BFTPBlocks.CEDAR_WALL_SIGN.get()).slab(BFTPBlocks.CEDAR_SLAB.get()).stairs(BFTPBlocks.CEDAR_STAIRS.get()).door(BFTPBlocks.CEDAR_DOOR.get()).trapdoor(BFTPBlocks.CEDAR_TRAPDOOR.get()).recipeGroupPrefix("wooden").recipeUnlockedBy("has_planks").getFamily();
}
