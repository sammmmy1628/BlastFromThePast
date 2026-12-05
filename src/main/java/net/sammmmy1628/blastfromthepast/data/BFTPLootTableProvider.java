package net.sammmmy1628.blastfromthepast.data;

import java.util.Collections;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.google.common.collect.ImmutableList;

import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.IntRange;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.LimitCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.RegistryObject;
import net.sammmmy1628.blastfromthepast.block.BFTPBlocks;
import net.sammmmy1628.blastfromthepast.entity.BFTPEntities;
import net.sammmmy1628.blastfromthepast.item.BFTPItems;

public class BFTPLootTableProvider extends LootTableProvider
{
	public BFTPLootTableProvider(PackOutput pOutput)
	{
		super(pOutput, Collections.emptySet(), ImmutableList.of(new LootTableProvider.SubProviderEntry(BFTPBlockLootSubProvider::new, LootContextParamSets.BLOCK)));
	}
	
	public static class BFTPEntityLootSubProviderr extends EntityLootSubProvider
	{
		protected BFTPEntityLootSubProviderr(FeatureFlagSet pEnabledFeatures)
		{
			super(FeatureFlags.REGISTRY.allFlags());
		}

		@Override
		public void generate()
		{
			this.add(BFTPEntities.FRIGIDORNIS.get(), LootTable.lootTable().withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1.0F)).add(LootItem.lootTableItem(Items.FEATHER).apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F))))));
		}
		
		@Override
		protected Stream<EntityType<?>> getKnownEntityTypes()
		{
			return BFTPEntities.ENTITY_TYPES.getEntries().stream().flatMap(RegistryObject::stream);
		}
	}

	public static class BFTPBlockLootSubProvider extends BlockLootSubProvider
	{
		protected BFTPBlockLootSubProvider()
		{
			super(Collections.emptySet(), FeatureFlags.REGISTRY.allFlags());
		}

		@Override
		protected void generate()
		{
			//cedar;
			this.dropSelf(BFTPBlocks.CEDAR_PLANKS.get());
			this.dropSelf(BFTPBlocks.CEDAR_LOG.get());
			this.dropSelf(BFTPBlocks.CEDAR_WOOD.get());
			this.dropSelf(BFTPBlocks.STRIPPED_CEDAR_LOG.get());
			this.dropSelf(BFTPBlocks.STRIPPED_CEDAR_WOOD.get());
			this.dropSelf(BFTPBlocks.CEDAR_SIGN.get());
			this.dropSelf(BFTPBlocks.CEDAR_HANGING_SIGN.get());
			this.dropSelf(BFTPBlocks.CEDAR_PRESSURE_PLATE.get());
			this.dropSelf(BFTPBlocks.CEDAR_TRAPDOOR.get());
			this.dropSelf(BFTPBlocks.CEDAR_BUTTON.get());
			this.dropSelf(BFTPBlocks.CEDAR_STAIRS.get());
			this.dropSelf(BFTPBlocks.CEDAR_FENCE.get());
			this.dropSelf(BFTPBlocks.CEDAR_FENCE_GATE.get());
			this.dropSelf(BFTPBlocks.CEDAR_CONE.get());
			this.dropSelf(BFTPBlocks.CEDAR_SAPLING.get());
			this.add(BFTPBlocks.CEDAR_LEAVES.get(), pLeavesBlock ->
			{
				return this.createLeavesDrops(pLeavesBlock, BFTPBlocks.CEDAR_SAPLING.get(), NORMAL_LEAVES_SAPLING_CHANCES);
			});
			this.add(BFTPBlocks.CEDAR_DOOR.get(), pDoorBlock ->
			{
				return this.createDoorTable(pDoorBlock);
			});
			this.add(BFTPBlocks.CEDAR_SLAB.get(), pBlock ->
			{
				return this.createSlabItemTable(pBlock);
			});

			//gelimelon;
			this.add(BFTPBlocks.GELIMELON_STEM.get(), pBlock ->
			{
				return this.createStemDrops(pBlock, BFTPItems.GELIMELON_SEEDS.get());
			});
			this.add(BFTPBlocks.GELIMELON.get(), pBlock ->
			{
				return createSilkTouchDispatchTable(pBlock, this.applyExplosionDecay(pBlock, LootItem.lootTableItem(BFTPItems.GELIMELON_SLICE.get()).apply(SetItemCountFunction.setCount(UniformGenerator.between(3.0F, 7.0F))).apply(ApplyBonusCount.addUniformBonusCount(Enchantments.BLOCK_FORTUNE)).apply(LimitCount.limitCount(IntRange.upperBound(9)))));
			});

			//chilly;
			this.dropSelf(BFTPBlocks.CHILLY_MOSS.get());
			this.add(BFTPBlocks.CHILLY_MOSS_SPROUTS.get(), pItem ->
			{
				return BlockLootSubProvider.createShearsOnlyDrop(pItem);
			});

			//glacial grass;
			this.add(BFTPBlocks.GLACIAL_GRASS_BLOCK.get(), pBlock ->
			{
				return this.createSingleItemTableWithSilkTouch(pBlock, Blocks.DIRT);
			});
			this.add(BFTPBlocks.GLACIAL_GRASS.get(), pItem ->
			{
				return BlockLootSubProvider.createShearsOnlyDrop(pItem);
			});
			this.add(BFTPBlocks.TALL_GLACIAL_GRASS.get(), createDoublePlantShearsDrop(BFTPBlocks.GLACIAL_GRASS.get()));

			//flowers;
			this.dropSelf(BFTPBlocks.SILENE_STENOPHYLLA.get());
			
			//permafrost;
			this.dropSelf(BFTPBlocks.PERMAFROST.get());
		}

		@Override
		public Iterable<Block> getKnownBlocks()
		{
			return BFTPBlocks.BLOCKS.getEntries().stream().flatMap(RegistryObject::stream).collect(Collectors.toSet());
		}
	}
}