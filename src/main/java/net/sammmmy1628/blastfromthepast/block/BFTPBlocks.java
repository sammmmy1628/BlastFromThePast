package net.sammmmy1628.blastfromthepast.block;

import com.google.common.base.Supplier;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.TallGrassBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockBehaviour.OffsetType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.item.BFTPItems;
import net.sammmmy1628.blastfromthepast.misc.BFTPWoodTypes;
import net.sammmmy1628.blastfromthepast.world.grower.CedarTreeGrower;

public class BFTPBlocks
{
	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, BlastFromThePast.MOD_ID);

	public static final RegistryObject<Block> CEDAR_LOG = registerBlockItem("cedar_log", () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD).strength(6.5f, 20).requiresCorrectToolForDrops().mapColor(MapColor.COLOR_RED)));
	public static final RegistryObject<Block> STRIPPED_CEDAR_LOG = registerBlockItem("stripped_cedar_log", () -> new ModFlammableRotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD).strength(6.5f, 20).requiresCorrectToolForDrops().mapColor(MapColor.COLOR_RED)));
	public static final RegistryObject<Block> CEDAR_PLANKS = registerBlockItem("cedar_planks", () -> new PlanksBlocks(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS)));
	public static final RegistryObject<Block> CEDAR_WOOD = registerBlockItem("cedar_wood", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WOOD)));
	public static final RegistryObject<Block> STRIPPED_CEDAR_WOOD = registerBlockItem("stripped_cedar_wood", () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.STRIPPED_OAK_WOOD)));
	
	public static final RegistryObject<Block> CEDAR_STAIRS = registerBlockItem("cedar_stairs", () -> new StairBlock(() -> BFTPBlocks.CEDAR_LOG.get().defaultBlockState(), BlockBehaviour.Properties.copy(Blocks.OAK_STAIRS)));
	public static final RegistryObject<Block> CEDAR_SLAB = registerBlockItem("cedar_slab", () -> new SlabBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SLAB)));
	public static final RegistryObject<Block> CEDAR_BUTTON = registerBlockItem("cedar_button", () -> new ButtonBlock(BlockBehaviour.Properties.copy(Blocks.OAK_BUTTON), BlockSetType.OAK, 20, true));
	public static final RegistryObject<Block> CEDAR_PRESSURE_PLATE = registerBlockItem("cedar_pressure_plate", () -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, BlockBehaviour.Properties.copy(Blocks.OAK_PRESSURE_PLATE), BlockSetType.OAK));
	public static final RegistryObject<Block> CEDAR_FENCE = registerBlockItem("cedar_fence", () -> new FenceBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE)));
	public static final RegistryObject<Block> CEDAR_FENCE_GATE = registerBlockItem("cedar_fence_gate", () -> new FenceGateBlock(BlockBehaviour.Properties.copy(Blocks.OAK_FENCE_GATE), SoundEvents.FENCE_GATE_OPEN, SoundEvents.FENCE_GATE_CLOSE));
	public static final RegistryObject<Block> CEDAR_DOOR = registerBlockItem("cedar_door", () -> new DoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_DOOR), BlockSetType.OAK));
	public static final RegistryObject<Block> CEDAR_TRAPDOOR = registerBlockItem("cedar_trapdoor", () -> new TrapDoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_TRAPDOOR), BlockSetType.OAK));

	public static final RegistryObject<Block> CEDAR_SIGN = BLOCKS.register("cedar_sign", () -> new StandingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SIGN), BFTPWoodTypes.CEDAR));
	public static final RegistryObject<Block> CEDAR_WALL_SIGN = BLOCKS.register("cedar_wall_sign", () -> new WallSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_SIGN).lootFrom(CEDAR_SIGN), BFTPWoodTypes.CEDAR));
	public static final RegistryObject<Block> CEDAR_HANGING_SIGN = BLOCKS.register("cedar_hanging_sign", () -> new CeilingHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_HANGING_SIGN), BFTPWoodTypes.CEDAR));
	public static final RegistryObject<Block> CEDAR_WALL_HANGING_SIGN = BLOCKS.register("cedar_wall_hanging_sign", () -> new WallHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_HANGING_SIGN).lootFrom(CEDAR_HANGING_SIGN), BFTPWoodTypes.CEDAR));

	public static final RegistryObject<Block> CEDAR_LEAVES = registerBlockItem("cedar_leaves", () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.SPRUCE_LEAVES)));
	public static final RegistryObject<Block> CEDAR_SAPLING = registerBlockItem("cedar_sapling", () -> new SaplingBlock(new CedarTreeGrower(), BlockBehaviour.Properties.copy(Blocks.SPRUCE_SAPLING)));
	
	public static final RegistryObject<Block> CEDAR_CONE = registerBlockItem("cedar_cone", () -> new CedarConeBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SLAB).strength(0.2F).sound(SoundType.GRASS).noOcclusion()));

	public static final RegistryObject<Block> GELIMELON = registerBlockItem("gelimelon", () -> new GelimelonBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GREEN).strength(1.0F).sound(SoundType.WOOD).pushReaction(PushReaction.DESTROY)));
	public static final RegistryObject<Block> GELIMELON_STEM = BLOCKS.register("gelimelon_stem", () -> new GelimelonStemBlock(BlockBehaviour.Properties.copy(Blocks.MELON_STEM).noCollission().instabreak().sound(SoundType.STEM)));

	public static final RegistryObject<Block> TALL_GLACIAL_GRASS = registerBlockItem("tall_glacial_grass", () -> new DoublePlantBlock(BlockBehaviour.Properties.copy(Blocks.TALL_GRASS).offsetType(OffsetType.NONE)));
	public static final RegistryObject<Block> GLACIAL_GRASS = registerBlockItem("glacial_grass", () -> new PlantBlock(BlockBehaviour.Properties.copy(Blocks.GRASS).offsetType(OffsetType.NONE), TALL_GLACIAL_GRASS));
	
	public static final RegistryObject<Block> GLACIAL_GRASS_BLOCK = registerBlockItem("glacial_grass_block", () -> new GrassBlock(BlockBehaviour.Properties.copy(Blocks.GRASS_BLOCK)));
	
	public static final RegistryObject<Block> CHILLY_MOSS = registerBlockItem("chilly_moss", () -> new Block(BlockBehaviour.Properties.copy(Blocks.MOSS_BLOCK).mapColor(MapColor.COLOR_RED)));
	public static final RegistryObject<Block> CHILLY_MOSS_SPROUTS = registerBlockItem("chilly_moss_sprouts", () -> new TallGrassBlock(BlockBehaviour.Properties.copy(Blocks.GRASS).offsetType(OffsetType.NONE)));
	
	public static final RegistryObject<Block> SILENE_STENOPHYLLA = registerBlockItem("silene_stenophylla", () -> new PlantBlock(BlockBehaviour.Properties.copy(Blocks.GRASS).offsetType(OffsetType.NONE)));
	
	public static final RegistryObject<Block> PERMAFROST = registerBlockItem("permafrost", () -> new Block(BlockBehaviour.Properties.copy(Blocks.STONE)));
	
	public static <T extends Block> RegistryObject<T> registerBlockItem(String name, Supplier<T> block)
	{
		return registerBlockItem(name, block, new Item.Properties());
	}
	
	public static <T extends Block> RegistryObject<T> registerBlockItem(String name, Supplier<T> block, Item.Properties properties)
	{
		RegistryObject<T> object = BLOCKS.register(name, block);
		BFTPItems.ITEMS.register(name, () -> new BlockItem(object.get(), properties));
		return object;
	}
}
