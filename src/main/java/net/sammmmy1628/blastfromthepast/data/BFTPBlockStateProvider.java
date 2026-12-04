package net.sammmmy1628.blastfromthepast.data;

import com.teamabnormals.blueprint.core.data.client.BlueprintBlockStateProvider;
import com.teamabnormals.blueprint.core.data.client.BlueprintItemModelProvider;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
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

	//modified version of super method with renderType;
	@Override
	public void crossBlock(RegistryObject<Block> cross)
	{
		Block block = cross.get();
		this.simpleBlock(block, this.models().cross(name(block), this.blockTexture(block)).renderType("cutout"));
		this.generatedItem(block, "block");
	}
}
