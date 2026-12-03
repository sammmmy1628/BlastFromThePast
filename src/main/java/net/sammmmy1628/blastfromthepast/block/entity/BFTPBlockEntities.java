package net.sammmmy1628.blastfromthepast.block.entity;

import com.google.common.collect.ImmutableSet;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.mixin.BlockEntityTypeAccessor;

public class BFTPBlockEntities
{
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, BlastFromThePast.MOD_ID);
    
    public static void init()
    {
        ImmutableSet.Builder<Block> signs = new ImmutableSet.Builder<>();
        ImmutableSet.Builder<Block> hangingSigns = new ImmutableSet.Builder<>();
        signs.addAll(((BlockEntityTypeAccessor) BlockEntityType.SIGN).bftp$getValidBlocks());
        hangingSigns.addAll(((BlockEntityTypeAccessor) BlockEntityType.HANGING_SIGN).bftp$getValidBlocks());
        
        for(RegistryObject<Block> object : BFTPBlocks.BLOCKS.getEntries())
        {
        	Block block = object.get();
        	if(block instanceof StandingSignBlock || block instanceof WallSignBlock)
        	{
        		signs.add(block);
        	}
        	else if(block instanceof CeilingHangingSignBlock || block instanceof WallHangingSignBlock)
        	{
        		hangingSigns.add(block);
        	}
        }
        
        ((BlockEntityTypeAccessor) BlockEntityType.SIGN).bftp$setValidBlocks(signs.build());
        ((BlockEntityTypeAccessor) BlockEntityType.HANGING_SIGN).bftp$setValidBlocks(hangingSigns.build());
    }
}
