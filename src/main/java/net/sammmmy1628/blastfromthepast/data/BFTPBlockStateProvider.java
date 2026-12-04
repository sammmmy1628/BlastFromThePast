package net.sammmmy1628.blastfromthepast.data;

import com.teamabnormals.blueprint.core.data.client.BlueprintBlockStateProvider;
import com.teamabnormals.blueprint.core.data.client.BlueprintItemModelProvider;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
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

		//gelimelon;
		this.cubeBottomTopBlock(BFTPBlocks.GELIMELON);
       	this.makeGelimelonCrop((CropBlock) BFTPBlocks.GELIMELON_STEM.get(), "gelimelon_stem", "gelimelon_stem");

		//chilly;
		this.block(BFTPBlocks.CHILLY_MOSS);

		//glacial grass;
		this.crossBlock(BFTPBlocks.GLACIAL_GRASS);
		this.doubleCrossBlock(BFTPBlocks.TALL_GLACIAL_GRASS);

		ResourceLocation name = ForgeRegistries.BLOCKS.getKey(BFTPBlocks.GLACIAL_GRASS_BLOCK.get());
		this.cubeBottomTopBlock(BFTPBlocks.GLACIAL_GRASS_BLOCK, prefix("block/", suffix(name, "_side")), prefix("block/", ResourceLocation.parse("dirt")), prefix("block/", suffix(name, "_top")));

		//flowers;
		this.crossBlock(BFTPBlocks.SILENE_STENOPHYLLA);
	}

	public void makeGelimelonCrop(CropBlock block, String modelName, String textureName)
	{
		this.getVariantBuilder(block).forAllStates(state ->
		{
			int i = state.getValue(GelimelonStemBlock.AGE);
			ModelFile model = this.models().cross(modelName + "_stage" + i, modLoc("block/" + textureName + "_stage" + i)).renderType("cutout");
			return ConfiguredModel.builder().modelFile(model).build();
		});
	}

	public void doubleCrossBlock(RegistryObject<Block> cross)
	{
		ResourceLocation location = this.blockTexture(cross.get());
		String name = name(cross.get());
		ModelFile lower = this.models().cross(name + "_bottom", suffix(location, "_bottom")).renderType("cutout");
		ModelFile upper = this.models().cross(name + "_top", suffix(location, "_top")).renderType("cutout");

		this.getVariantBuilder(cross.get()).partialState().with(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER).modelForState().modelFile(lower).addModel().partialState().with(DoublePlantBlock.HALF, DoubleBlockHalf.UPPER).modelForState().modelFile(upper).addModel();

		this.generatedItem(cross.get(), "_top", "block");
	}

	public void generatedItem(ItemLike item, String name, String type)
	{
		this.generatedItem(item, name, item, type);
	}

	public void generatedItem(ItemLike item, String name, ItemLike texture, String type)
	{
		this.generatedItem(item, prefix(type + "/", suffix(BlueprintItemModelProvider.key(texture), name)));
	}

	@Override
	public void crossBlock(RegistryObject<Block> cross)
	{
		this.simpleBlock(cross.get(), this.models().cross(name(cross.get()), blockTexture(cross.get())).renderType("cutout"));
		this.generatedItem(cross.get(), "block");
	}
}
