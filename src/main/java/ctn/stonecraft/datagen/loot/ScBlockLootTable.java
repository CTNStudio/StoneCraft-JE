package ctn.stonecraft.datagen.loot;

import ctn.stonecraft.init.ScBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;

public class ScBlockLootTable extends BlockLootSubProvider {
	public ScBlockLootTable(HolderLookup.Provider lookupProvider) {
		super(Set.of(), FeatureFlags.DEFAULT_FLAGS, lookupProvider);
	}

	@Override
	protected void generate() {
		dropSelf(ScBlocks.COMPRESSED_COBBLESTONE);
		dropSelf(ScBlocks.COMPRESSED_MOSSY_COBBLESTONE);
		dropSelf(ScBlocks.COMPRESSED_STONE);
		dropSelf(ScBlocks.COMPRESSED_GRANITE);
		dropSelf(ScBlocks.COMPRESSED_ANDESITE);
		dropSelf(ScBlocks.COMPRESSED_DIORITE);
		dropSelf(ScBlocks.COMPRESSED_BEDROCK);
		dropSelf(ScBlocks.COMPRESSED_END_STONE);
		dropSelf(ScBlocks.GLOWINGOBSIDIAN.get());
		dropSelf(ScBlocks.COMPRESSED_OBSIDIAN);
		dropSelf(ScBlocks.COMPRESSED_GLOWINGOBSIDIAN);
		dropSelf(ScBlocks.COMPRESSED_CRYING_OBSIDIAN);
		dropSelf(ScBlocks.COMPRESSED_PRISMARINE);
		dropSelf(ScBlocks.COMPRESSED_DARK_PRISMARINE);
		dropSelf(ScBlocks.COMPRESSED_NETHERRACK);
		dropSelf(ScBlocks.COMPRESSED_GLOWSTONE);
		dropSelf(ScBlocks.COMPRESSED_BLACKSTONE);
		dropSelf(ScBlocks.COMPRESSED_CALCITE);
		dropSelf(ScBlocks.COMPRESSED_DEEPSLATE);
		dropSelf(ScBlocks.COMPRESSED_COBBLED_DEEPSLATE);
		dropSelf(ScBlocks.COMPRESSED_BASALT);
		dropSelf(ScBlocks.COMPRESSED_TUFF);
		dropSelf(ScBlocks.COMPRESSED_DRIPSTONE_BLOCK);
		dropSelf(ScBlocks.COMPRESSED_COBBLESTONE_STAIRS);
		dropSlab(ScBlocks.COMPRESSED_COBBLESTONE_SLABS);
		dropSelf(ScBlocks.COMPRESSED_COBBLESTONE_WALLS);
		dropSelf(ScBlocks.COMPRESSED_MOSSY_COBBLESTONE_STAIRS);
		dropSlab(ScBlocks.COMPRESSED_MOSSY_COBBLESTONE_SLABS);
		dropSelf(ScBlocks.COMPRESSED_MOSSY_COBBLESTONE_WALLS);
		dropSelf(ScBlocks.COMPRESSED_STONE_STAIRS);
		dropSlab(ScBlocks.COMPRESSED_STONE_SLABS);
		dropSelf(ScBlocks.COMPRESSED_GRANITE_STAIRS);
		dropSlab(ScBlocks.COMPRESSED_GRANITE_SLABS);
		dropSelf(ScBlocks.COMPRESSED_GRANITE_WALLS);
		dropSelf(ScBlocks.COMPRESSED_ANDESITE_STAIRS);
		dropSlab(ScBlocks.COMPRESSED_ANDESITE_SLABS);
		dropSelf(ScBlocks.COMPRESSED_ANDESITE_WALLS);
		dropSelf(ScBlocks.COMPRESSED_DIORITE_STAIRS);
		dropSlab(ScBlocks.COMPRESSED_DIORITE_SLABS);
		dropSelf(ScBlocks.COMPRESSED_DIORITE_WALLS);
		dropSelf(ScBlocks.COMPRESSED_PRISMARINE_STAIRS);
		dropSlab(ScBlocks.COMPRESSED_PRISMARINE_SLABS);
		dropSelf(ScBlocks.COMPRESSED_PRISMARINE_WALLS);
		dropSelf(ScBlocks.COMPRESSED_DARK_PRISMARINE_STAIRS);
		dropSlab(ScBlocks.COMPRESSED_DARK_PRISMARINE_SLABS);
		dropSelf(ScBlocks.COMPRESSED_DARK_PRISMARINE_WALLS);
		dropSelf(ScBlocks.COMPRESSED_BLACKSTONE_STAIRS);
		dropSlab(ScBlocks.COMPRESSED_BLACKSTONE_SLABS);
		dropSelf(ScBlocks.COMPRESSED_BLACKSTONE_WALLS);
		dropSelf(ScBlocks.COMPRESSED_COBBLED_DEEPSLATE_STAIRS);
		dropSlab(ScBlocks.COMPRESSED_COBBLED_DEEPSLATE_SLABS);
		dropSelf(ScBlocks.COMPRESSED_COBBLED_DEEPSLATE_WALLS);
		dropSelf(ScBlocks.COMPRESSED_TUFF_STAIRS);
		dropSlab(ScBlocks.COMPRESSED_TUFF_SLABS);
		dropSelf(ScBlocks.COMPRESSED_TUFF_WALLS);
		dropSelf(ScBlocks.STONE_CONVERT_TABLE.get());
		dropSelf(ScBlocks.COMPRESSED_STONE_CHEST_LV0.get());
		dropSelf(ScBlocks.COMPRESSED_STONE_CHEST);
	}

	@Override
	protected @NotNull Iterable<Block> getKnownBlocks() {
		@SuppressWarnings("UnnecessaryLocalVariable")
		List<Block> blocks = new java.util.ArrayList<>(ScBlocks.BLOCK_REGISTER.getEntries()
				.stream()
				.map(e -> (Block) e.value())
				.toList());
		return blocks;
	}

	protected void dropSlab(List<DeferredBlock<Block>> blocks) {
		for (DeferredBlock<Block> block : blocks) {
			add(block.get(), createSlabItemTable(block.get()));
		}
	}

	protected void dropSelf(List<DeferredBlock<Block>> blocks) {
		for (DeferredBlock<Block> block : blocks) {
			dropSelf(block.get());
		}
	}
}
