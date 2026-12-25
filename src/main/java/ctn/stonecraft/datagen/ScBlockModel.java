package ctn.stonecraft.datagen;

import ctn.stonecraft.init.ScBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.ModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.List;

import static ctn.stonecraft.StoneCraft.SC_ID;

public class ScBlockModel extends BlockStateProvider {
	public ScBlockModel(PackOutput output, ExistingFileHelper exFileHelper) {
		super(output, SC_ID, exFileHelper);
	}

	@Override
	protected void registerStatesAndModels() {
		blockItems(ScBlocks.COMPRESSED_COBBLESTONE);
		blockItems(ScBlocks.COMPRESSED_MOSSY_COBBLESTONE);
		blockItems(ScBlocks.COMPRESSED_STONE);
		blockItems(ScBlocks.COMPRESSED_GRANITE);
		blockItems(ScBlocks.COMPRESSED_ANDESITE);
		blockItems(ScBlocks.COMPRESSED_DIORITE);
		blockItems(ScBlocks.COMPRESSED_BEDROCK);
		blockItems(ScBlocks.COMPRESSED_END_STONE);
		blockItems(ScBlocks.COMPRESSED_OBSIDIAN);
		blockItems(ScBlocks.COMPRESSED_GLOWINGOBSIDIAN);
		blockItems(ScBlocks.GLOWINGOBSIDIAN);
		blockItems(ScBlocks.COMPRESSED_CRYING_OBSIDIAN);
		blockItems(ScBlocks.COMPRESSED_PRISMARINE);
		blockItems(ScBlocks.COMPRESSED_DARK_PRISMARINE);
		blockItems(ScBlocks.COMPRESSED_NETHERRACK);
		blockItems(ScBlocks.COMPRESSED_GLOWSTONE);
		blockItems(ScBlocks.COMPRESSED_BLACKSTONE);
		blockItems(ScBlocks.COMPRESSED_CALCITE);
		blockItems(ScBlocks.COMPRESSED_DEEPSLATE);
		blockItems(ScBlocks.COMPRESSED_COBBLED_DEEPSLATE);
		blockItems(ScBlocks.COMPRESSED_BASALT);
		blockItems(ScBlocks.COMPRESSED_TUFF);
		blockItems(ScBlocks.COMPRESSED_DRIPSTONE_BLOCK);

		// 压缩方块建筑变种
		stairsBlocks(ScBlocks.COMPRESSED_COBBLESTONE_STAIRS);
		slabBlocks(ScBlocks.COMPRESSED_COBBLESTONE_SLABS);
		wallBlocks(ScBlocks.COMPRESSED_COBBLESTONE_WALLS);
		stairsBlocks(ScBlocks.COMPRESSED_MOSSY_COBBLESTONE_STAIRS);
		slabBlocks(ScBlocks.COMPRESSED_MOSSY_COBBLESTONE_SLABS);
		wallBlocks(ScBlocks.COMPRESSED_MOSSY_COBBLESTONE_WALLS);
		stairsBlocks(ScBlocks.COMPRESSED_STONE_STAIRS);
		slabBlocks(ScBlocks.COMPRESSED_STONE_SLABS);
		stairsBlocks(ScBlocks.COMPRESSED_GRANITE_STAIRS);
		slabBlocks(ScBlocks.COMPRESSED_GRANITE_SLABS);
		wallBlocks(ScBlocks.COMPRESSED_GRANITE_WALLS);
		stairsBlocks(ScBlocks.COMPRESSED_ANDESITE_STAIRS);
		slabBlocks(ScBlocks.COMPRESSED_ANDESITE_SLABS);
		wallBlocks(ScBlocks.COMPRESSED_ANDESITE_WALLS);
		stairsBlocks(ScBlocks.COMPRESSED_DIORITE_STAIRS);
		slabBlocks(ScBlocks.COMPRESSED_DIORITE_SLABS);
		wallBlocks(ScBlocks.COMPRESSED_DIORITE_WALLS);
		stairsBlocks(ScBlocks.COMPRESSED_PRISMARINE_STAIRS);
		slabBlocks(ScBlocks.COMPRESSED_PRISMARINE_SLABS);
		wallBlocks(ScBlocks.COMPRESSED_PRISMARINE_WALLS);
		stairsBlocks(ScBlocks.COMPRESSED_DARK_PRISMARINE_STAIRS);
		slabBlocks(ScBlocks.COMPRESSED_DARK_PRISMARINE_SLABS);
		wallBlocks(ScBlocks.COMPRESSED_DARK_PRISMARINE_WALLS);
		stairsBlocks(ScBlocks.COMPRESSED_BLACKSTONE_STAIRS);
		slabBlocks(ScBlocks.COMPRESSED_BLACKSTONE_SLABS);
		wallBlocks(ScBlocks.COMPRESSED_BLACKSTONE_WALLS);
		stairsBlocks(ScBlocks.COMPRESSED_COBBLED_DEEPSLATE_STAIRS);
		slabBlocks(ScBlocks.COMPRESSED_COBBLED_DEEPSLATE_SLABS);
		wallBlocks(ScBlocks.COMPRESSED_COBBLED_DEEPSLATE_WALLS);
		stairsBlocks(ScBlocks.COMPRESSED_TUFF_STAIRS);
		slabBlocks(ScBlocks.COMPRESSED_TUFF_SLABS);
		wallBlocks(ScBlocks.COMPRESSED_TUFF_WALLS);

		// 石头转换台
		stoneConvertTable();

		stoneChests();
	}

	private void stoneChests() {
		stoneChest(ScBlocks.COMPRESSED_STONE_CHEST_LV0);
		for (DeferredBlock<Block> deferred : ScBlocks.COMPRESSED_STONE_CHEST) {
			stoneChest(deferred);
		}
	}

	private void stoneChest(DeferredBlock<Block> deferred) {
		Block block = deferred.get();
		String name = name(block);
		String level = name.substring(name.lastIndexOf("_lv") + 3);
		ResourceLocation particle = "0".equals(level)
				? ResourceLocation.withDefaultNamespace("block/stone")
				: modLoc("block/compressed_stone/lv" + level);
		ModelFile model = models().getBuilder(name)
				.texture("particle", particle);
		simpleBlock(block, model);
	}

	private void stoneConvertTable() {
		Block block = ScBlocks.STONE_CONVERT_TABLE.get();
		String name = name(block);
		String base = "block/stone_convert_table/";

		horizontalBlock(block,
				modLoc(base + "side"),
				modLoc(base + "front"),
				modLoc(base + "top"));

		itemModels().withExistingParent(name, modLoc("block/" + name));
	}

	private void blockItems(DeferredBlock<Block> blockItem) {
		Block block = blockItem.get();
		simpleBlockWithItem(block, cubeAll(block));
	}

	private void stairsBlocks(List<DeferredBlock<Block>> blocks) {
		for (DeferredBlock<Block> deferred : blocks) {
			Block block = deferred.get();
			String name = name(block);
			stairsBlock((StairBlock) block, variantTexture(name));
			itemModels().withExistingParent(name, modLoc("block/" + name));
		}
	}

	private void slabBlocks(List<DeferredBlock<Block>> blocks) {
		for (DeferredBlock<Block> deferred : blocks) {
			Block block = deferred.get();
			String name = name(block);
			ResourceLocation texture = variantTexture(name);
			ModelFile bottom = models().slab(name, texture, texture, texture);
			ModelFile top = models().slabTop(name + "_top", texture, texture, texture);
			ModelFile doubleslab = models().cubeAll(name + "_double", texture);
			slabBlock((SlabBlock) block, bottom, top, doubleslab);
			itemModels().withExistingParent(name, modLoc("block/" + name));
		}
	}

	private void wallBlocks(List<DeferredBlock<Block>> blocks) {
		for (DeferredBlock<Block> deferred : blocks) {
			Block block = deferred.get();
			String name = name(block);
			ResourceLocation texture = variantTexture(name);
			wallBlock((WallBlock) block, texture);
			itemModels().wallInventory(name, texture);
		}
	}

	private ResourceLocation variantTexture(String path) {
		int levelIndex = path.lastIndexOf("_lv");
		String base = path.substring(0, levelIndex);
		String level = path.substring(levelIndex + 3);
		String family = base.substring(0, base.lastIndexOf('_'));
		return modLoc("block/" + family + "/lv" + level);
	}

	private void blockItems(List<DeferredBlock<Block>> blockItems) {
		for (DeferredBlock<Block> blockItem : blockItems) {
			Block block = blockItem.get();
			ResourceLocation name = key(block);
			String path = name.getPath();
			String nameBlock = name(block);

			String[] split = path.split("_lv");
			if (split.length < 2) {
				throw new IllegalArgumentException("Invalid block path format: " + path + ". Expected pattern '***_lv*'");
			}

			String namespace = name.getNamespace();
			String modelName = split[0] + "/" + "lv" + split[1];
			ResourceLocation modelLocation = ResourceLocation.fromNamespaceAndPath(namespace, ModelProvider.BLOCK_FOLDER + "/" + modelName);

			ModelFile modelFile = models().cubeAll(nameBlock, modelLocation);
			ConfiguredModel configuredModel = new ConfiguredModel(modelFile);

			getVariantBuilder(block).partialState().setModels(configuredModel);

			itemModels().getBuilder(path).parent(modelFile);
		}
	}

	private ResourceLocation key(Block block) {
		return BuiltInRegistries.BLOCK.getKey(block);
	}

	private String name(Block block) {
		return key(block).getPath();
	}
}