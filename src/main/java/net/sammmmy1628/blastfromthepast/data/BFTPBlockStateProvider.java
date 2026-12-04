package net.sammmmy1628.blastfromthepast.data;

import com.teamabnormals.blueprint.core.data.client.BlueprintBlockStateProvider;
import com.teamabnormals.blueprint.core.data.client.BlueprintItemModelProvider;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import net.sammmmy1628.blastfromthepast.BlastFromThePast;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.block.GelimelonStemBlock;
import net.sammmmy1628.blastfromthepast.misc.BFTPBlockFamilies;

public class BFTPBlockStateProvider extends BlueprintBlockStateProvider
{
	public BFTPBlockStateProvider(PackOutput output, ExistingFileHelper helper)
	{
		super(output, BlastFromThePast.MOD_ID, helper);
	}

	@Override
	protected void registerStatesAndModels()
	{
		//cedar;
		this.blockFamily(BFTPBlockFamilies.CEDAR_PLANKS);
		this.logBlocks(BFTPBlocks.CEDAR_LOG, BFTPBlocks.CEDAR_WOOD);
		this.logBlocks(BFTPBlocks.STRIPPED_CEDAR_LOG, BFTPBlocks.STRIPPED_CEDAR_WOOD);
		this.hangingSignBlocks(BFTPBlocks.STRIPPED_CEDAR_LOG, BFTPBlocks.CEDAR_HANGING_SIGN, BFTPBlocks.CEDAR_WALL_HANGING_SIGN);
		this.crossBlock(BFTPBlocks.CEDAR_SAPLING);
		this.simpleBlock(BFTPBlocks.CEDAR_CONE.get(), this.models().getExistingFile(this.modLoc("block/cedar_cone")));
		this.blockItem(BFTPBlocks.CEDAR_CONE);
		this.leavesBlock(BFTPBlocks.CEDAR_LEAVES);

		//gelimelon;
		this.cubeBottomTopBlock(BFTPBlocks.GELIMELON);
		this.cropBlock(BFTPBlocks.GELIMELON_STEM.get(), GelimelonStemBlock.AGE);

		//chilly;
		this.block(BFTPBlocks.CHILLY_MOSS);
		this.crossBlock(BFTPBlocks.CHILLY_MOSS_SPROUTS);

		//glacial grass;
		this.crossBlock(BFTPBlocks.GLACIAL_GRASS);
		this.doubleCrossBlock(BFTPBlocks.TALL_GLACIAL_GRASS);

		ResourceLocation name = BlueprintItemModelProvider.key(BFTPBlocks.GLACIAL_GRASS_BLOCK.get());
		this.cubeBottomTopBlock(BFTPBlocks.GLACIAL_GRASS_BLOCK, prefix("block/", suffix(name, "_side")), prefix("block/", ResourceLocation.parse("dirt")), prefix("block/", suffix(name, "_top")));

		//flowers;
		this.crossBlock(BFTPBlocks.SILENE_STENOPHYLLA);
		
		//permafrost;
		this.block(BFTPBlocks.PERMAFROST);
	}

	public void cropBlock(Block block, IntegerProperty ageProperty)
	{
		String name = name(block);
		this.getVariantBuilder(block).forAllStates(state ->
		{
			int age = state.getValue(ageProperty);
			ModelFile model = this.models().cross(name + "_stage" + age, modLoc("block/" + name + "_stage" + age)).renderType("cutout");
			return ConfiguredModel.builder().modelFile(model).build();
		});
	}

	public void doubleCrossBlock(RegistryObject<Block> cross)
	{
		Block block = cross.get();
		ResourceLocation location = this.blockTexture(block);
		String name = name(block);
		ModelFile lower = this.models().cross(name + "_bottom", suffix(location, "_bottom")).renderType("cutout");
		ModelFile upper = this.models().cross(name + "_top", suffix(location, "_top")).renderType("cutout");

		this.getVariantBuilder(block).partialState().with(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER).modelForState().modelFile(lower).addModel().partialState().with(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER).modelForState().modelFile(upper).addModel();
		this.generatedItem(block, prefix("block" + "/", suffix(BlueprintItemModelProvider.key(block), "_top")));
	}

	//overridden super method with renderType;
	@Override
	public void trapdoorBlock(TrapDoorBlock block, ResourceLocation texture, boolean orientable)
	{
		this.trapdoorBlockInternal(block, BlueprintItemModelProvider.key(block).toString(), texture, orientable);
	}

	//overridden super method with renderType;
	@Override
	public void doorBlock(DoorBlock block, ResourceLocation bottom, ResourceLocation top)
	{
		this.doorBlockInternal(block, BlueprintItemModelProvider.key(block).toString(), bottom, top);
	}

	//overridden super method with renderType;
	@Override
	public void crossBlock(RegistryObject<Block> cross)
	{
		Block block = cross.get();
		this.simpleBlock(block, this.models().cross(name(block), this.blockTexture(block)).renderType("cutout"));
		this.generatedItem(block, "block");
	}

	private void trapdoorBlockInternal(TrapDoorBlock block, String baseName, ResourceLocation texture, boolean orientable)
	{
		ModelFile bottom = orientable ? this.models().trapdoorOrientableBottom(baseName + "_bottom", texture).renderType("cutout") : this.models().trapdoorBottom(baseName + "_bottom", texture).renderType("cutout");
		ModelFile top = orientable ? this.models().trapdoorOrientableTop(baseName + "_top", texture).renderType("cutout") : this.models().trapdoorTop(baseName + "_top", texture).renderType("cutout");
		ModelFile open = orientable ? this.models().trapdoorOrientableOpen(baseName + "_open", texture).renderType("cutout") : this.models().trapdoorOpen(baseName + "_open", texture).renderType("cutout");
		this.trapdoorBlock(block, bottom, top, open, orientable);
	}

	private void doorBlockInternal(DoorBlock block, String baseName, ResourceLocation bottom, ResourceLocation top)
	{
		ModelFile bottomLeft = this.models().doorBottomLeft(baseName + "_bottom_left", bottom, top).renderType("cutout");
		ModelFile bottomLeftOpen = this.models().doorBottomLeftOpen(baseName + "_bottom_left_open", bottom, top).renderType("cutout");
		ModelFile bottomRight = this.models().doorBottomRight(baseName + "_bottom_right", bottom, top).renderType("cutout");
		ModelFile bottomRightOpen = this.models().doorBottomRightOpen(baseName + "_bottom_right_open", bottom, top).renderType("cutout");
		ModelFile topLeft = this.models().doorTopLeft(baseName + "_top_left", bottom, top).renderType("cutout");
		ModelFile topLeftOpen = this.models().doorTopLeftOpen(baseName + "_top_left_open", bottom, top).renderType("cutout");
		ModelFile topRight = this.models().doorTopRight(baseName + "_top_right", bottom, top).renderType("cutout");
		ModelFile topRightOpen = this.models().doorTopRightOpen(baseName + "_top_right_open", bottom, top).renderType("cutout");
		this.doorBlock(block, bottomLeft, bottomLeftOpen, bottomRight, bottomRightOpen, topLeft, topLeftOpen, topRight, topRightOpen);
	}
}
