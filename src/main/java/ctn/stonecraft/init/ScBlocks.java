package ctn.stonecraft.init;

import ctn.stonecraft.common.block.ScStoneChestBlock;
import ctn.stonecraft.common.block.StoneConvertTableBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CryingObsidianBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

import static ctn.stonecraft.StoneCraft.SC_ID;

public class ScBlocks {
	public static final DeferredRegister.Blocks    BLOCK_REGISTER               = DeferredRegister.createBlocks(SC_ID);
	public static final List<DeferredBlock<Block>> COMPRESSED_COBBLESTONE       = registerGradeBlock("compressed_cobblestone_lv", Blocks.COBBLESTONE, 2, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_MOSSY_COBBLESTONE = registerGradeBlock("compressed_mossy_cobblestone_lv", Blocks.MOSSY_COBBLESTONE, 2, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_STONE             = registerGradeBlock("compressed_stone_lv", Blocks.STONE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_GRANITE           = registerGradeBlock("compressed_granite_lv", Blocks.GRANITE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_ANDESITE          = registerGradeBlock("compressed_andesite_lv", Blocks.ANDESITE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_DIORITE           = registerGradeBlock("compressed_diorite_lv", Blocks.DIORITE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_BEDROCK           = registerGradeBlock("compressed_bedrock_lv", Blocks.BEDROCK, -1, 3600000);
	public static final List<DeferredBlock<Block>> COMPRESSED_END_STONE         = registerGradeBlock("compressed_end_stone_lv", Blocks.END_STONE, 3, 9);
	public static final List<DeferredBlock<Block>> COMPRESSED_OBSIDIAN          = registerGradeBlock("compressed_obsidian_lv", Blocks.OBSIDIAN, 50, 1200);
	public static final DeferredBlock<Block>       GLOWINGOBSIDIAN              = registerBlock("glowingobsidian", Block::new, BlockBehaviour.Properties.ofLegacyCopy(Blocks.CRYING_OBSIDIAN).requiresCorrectToolForDrops().strength(50, 1200));
	public static final List<DeferredBlock<Block>> COMPRESSED_GLOWINGOBSIDIAN   = registerGradeBlock("compressed_glowingobsidian_lv", Blocks.CRYING_OBSIDIAN, 50, 1200);
	public static final List<DeferredBlock<Block>> COMPRESSED_CRYING_OBSIDIAN   = registerGradeBlock("compressed_crying_obsidian_lv", Blocks.CRYING_OBSIDIAN, CryingObsidianBlock::new, 50, 1200);
	public static final List<DeferredBlock<Block>> COMPRESSED_PRISMARINE        = registerGradeBlock("compressed_prismarine_lv", Blocks.PRISMARINE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_DARK_PRISMARINE   = registerGradeBlock("compressed_dark_prismarine_lv", Blocks.DARK_PRISMARINE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_NETHERRACK        = registerGradeBlock("compressed_netherrack_lv", Blocks.NETHERRACK, 0.4f, 0.4f);
	public static final List<DeferredBlock<Block>> COMPRESSED_GLOWSTONE         = registerGradeBlock("compressed_glowstone_lv", Blocks.GLOWSTONE, 0.3f, 0.3f);
	public static final List<DeferredBlock<Block>> COMPRESSED_BLACKSTONE        = registerGradeBlock("compressed_blackstone_lv", Blocks.BLACKSTONE, 1.5f, 6f);
	public static final List<DeferredBlock<Block>> COMPRESSED_CALCITE           = registerGradeBlock("compressed_calcite_lv", Blocks.CALCITE, 0.75f, 0.75f);
	public static final List<DeferredBlock<Block>> COMPRESSED_DEEPSLATE         = registerGradeBlock("compressed_deepslate_lv", Blocks.DEEPSLATE, 3, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_COBBLED_DEEPSLATE = registerGradeBlock("compressed_cobbled_deepslate_lv", Blocks.COBBLED_DEEPSLATE, 3.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_BASALT            = registerGradeBlock("compressed_basalt_lv", Blocks.BASALT, 1.25f, 4.2f);
	public static final List<DeferredBlock<Block>> COMPRESSED_TUFF              = registerGradeBlock("compressed_tuff_lv", Blocks.TUFF, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_DRIPSTONE_BLOCK   = registerGradeBlock("compressed_dripstone_block_lv", Blocks.DRIPSTONE_BLOCK, 1.5f, 6);

	//region 压缩方块建筑变种
	public static final List<DeferredBlock<Block>> COMPRESSED_COBBLESTONE_STAIRS       = registerGradeStairs("compressed_cobblestone_stairs_lv", COMPRESSED_COBBLESTONE, Blocks.COBBLESTONE, 2, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_COBBLESTONE_SLABS        = registerGradeSlabs("compressed_cobblestone_slab_lv", COMPRESSED_COBBLESTONE, Blocks.COBBLESTONE, 2, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_COBBLESTONE_WALLS        = registerGradeWalls("compressed_cobblestone_wall_lv", COMPRESSED_COBBLESTONE, Blocks.COBBLESTONE, 2, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_MOSSY_COBBLESTONE_STAIRS = registerGradeStairs("compressed_mossy_cobblestone_stairs_lv", COMPRESSED_MOSSY_COBBLESTONE, Blocks.MOSSY_COBBLESTONE, 2, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_MOSSY_COBBLESTONE_SLABS  = registerGradeSlabs("compressed_mossy_cobblestone_slab_lv", COMPRESSED_MOSSY_COBBLESTONE, Blocks.MOSSY_COBBLESTONE, 2, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_MOSSY_COBBLESTONE_WALLS  = registerGradeWalls("compressed_mossy_cobblestone_wall_lv", COMPRESSED_MOSSY_COBBLESTONE, Blocks.MOSSY_COBBLESTONE, 2, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_STONE_STAIRS             = registerGradeStairs("compressed_stone_stairs_lv", COMPRESSED_STONE, Blocks.STONE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_STONE_SLABS              = registerGradeSlabs("compressed_stone_slab_lv", COMPRESSED_STONE, Blocks.STONE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_GRANITE_STAIRS           = registerGradeStairs("compressed_granite_stairs_lv", COMPRESSED_GRANITE, Blocks.GRANITE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_GRANITE_SLABS            = registerGradeSlabs("compressed_granite_slab_lv", COMPRESSED_GRANITE, Blocks.GRANITE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_GRANITE_WALLS            = registerGradeWalls("compressed_granite_wall_lv", COMPRESSED_GRANITE, Blocks.GRANITE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_ANDESITE_STAIRS          = registerGradeStairs("compressed_andesite_stairs_lv", COMPRESSED_ANDESITE, Blocks.ANDESITE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_ANDESITE_SLABS           = registerGradeSlabs("compressed_andesite_slab_lv", COMPRESSED_ANDESITE, Blocks.ANDESITE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_ANDESITE_WALLS           = registerGradeWalls("compressed_andesite_wall_lv", COMPRESSED_ANDESITE, Blocks.ANDESITE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_DIORITE_STAIRS           = registerGradeStairs("compressed_diorite_stairs_lv", COMPRESSED_DIORITE, Blocks.DIORITE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_DIORITE_SLABS            = registerGradeSlabs("compressed_diorite_slab_lv", COMPRESSED_DIORITE, Blocks.DIORITE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_DIORITE_WALLS            = registerGradeWalls("compressed_diorite_wall_lv", COMPRESSED_DIORITE, Blocks.DIORITE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_PRISMARINE_STAIRS        = registerGradeStairs("compressed_prismarine_stairs_lv", COMPRESSED_PRISMARINE, Blocks.PRISMARINE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_PRISMARINE_SLABS         = registerGradeSlabs("compressed_prismarine_slab_lv", COMPRESSED_PRISMARINE, Blocks.PRISMARINE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_PRISMARINE_WALLS         = registerGradeWalls("compressed_prismarine_wall_lv", COMPRESSED_PRISMARINE, Blocks.PRISMARINE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_DARK_PRISMARINE_STAIRS   = registerGradeStairs("compressed_dark_prismarine_stairs_lv", COMPRESSED_DARK_PRISMARINE, Blocks.DARK_PRISMARINE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_DARK_PRISMARINE_SLABS    = registerGradeSlabs("compressed_dark_prismarine_slab_lv", COMPRESSED_DARK_PRISMARINE, Blocks.DARK_PRISMARINE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_DARK_PRISMARINE_WALLS    = registerGradeWalls("compressed_dark_prismarine_wall_lv", COMPRESSED_DARK_PRISMARINE, Blocks.DARK_PRISMARINE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_BLACKSTONE_STAIRS        = registerGradeStairs("compressed_blackstone_stairs_lv", COMPRESSED_BLACKSTONE, Blocks.BLACKSTONE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_BLACKSTONE_SLABS         = registerGradeSlabs("compressed_blackstone_slab_lv", COMPRESSED_BLACKSTONE, Blocks.BLACKSTONE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_BLACKSTONE_WALLS         = registerGradeWalls("compressed_blackstone_wall_lv", COMPRESSED_BLACKSTONE, Blocks.BLACKSTONE, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_COBBLED_DEEPSLATE_STAIRS = registerGradeStairs("compressed_cobbled_deepslate_stairs_lv", COMPRESSED_COBBLED_DEEPSLATE, Blocks.COBBLED_DEEPSLATE, 3.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_COBBLED_DEEPSLATE_SLABS  = registerGradeSlabs("compressed_cobbled_deepslate_slab_lv", COMPRESSED_COBBLED_DEEPSLATE, Blocks.COBBLED_DEEPSLATE, 3.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_COBBLED_DEEPSLATE_WALLS  = registerGradeWalls("compressed_cobbled_deepslate_wall_lv", COMPRESSED_COBBLED_DEEPSLATE, Blocks.COBBLED_DEEPSLATE, 3.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_TUFF_STAIRS              = registerGradeStairs("compressed_tuff_stairs_lv", COMPRESSED_TUFF, Blocks.TUFF, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_TUFF_SLABS               = registerGradeSlabs("compressed_tuff_slab_lv", COMPRESSED_TUFF, Blocks.TUFF, 1.5f, 6);
	public static final List<DeferredBlock<Block>> COMPRESSED_TUFF_WALLS               = registerGradeWalls("compressed_tuff_wall_lv", COMPRESSED_TUFF, Blocks.TUFF, 1.5f, 6);
	//endregion

	public static final DeferredBlock<StoneConvertTableBlock> STONE_CONVERT_TABLE = registerBlock("stone_convert_table", StoneConvertTableBlock::new, BlockBehaviour.Properties.of().strength(3.5f).requiresCorrectToolForDrops());
	public static final DeferredBlock<Block> COMPRESSED_STONE_CHEST_LV0 = registerBlock("compressed_stone_chest_lv0", ScStoneChestBlock::new,
			BlockBehaviour.Properties.ofLegacyCopy(Blocks.STONE).requiresCorrectToolForDrops().strength(1.5f, 6f));
	public static final List<DeferredBlock<Block>> COMPRESSED_STONE_CHEST = registerGradeBlock("compressed_stone_chest_lv", Blocks.STONE, ScStoneChestBlock::new, 1.5f, 6f);

	private static <B extends Block> List<DeferredBlock<B>> registerGradeBlock(@NotNull String name, Block block,
			Function<BlockBehaviour.Properties, ? extends B> func, float destroyTime, float explosionResistance) {
		return registerGradeBlock(name, block, func, destroyTime, explosionResistance, 5);
	}

	private static <B extends Block> List<DeferredBlock<B>> registerGradeBlock(@NotNull String name, Block block,
			Function<BlockBehaviour.Properties, ? extends B> func,
			float destroyTime, float explosionResistance, int count) {
		if (count <= 0) {
			return List.of();
		}
		List<DeferredBlock<B>> blocks = new ArrayList<>(count - 1);
		for (int i = 1; i <= count; i++) {
			blocks.add(registerBlock(name + i, func, gradeProperties(block, destroyTime, explosionResistance, i - 1)));
		}
		return Collections.unmodifiableList(blocks);
	}

	private static List<DeferredBlock<Block>> registerGradeStairs(@NotNull String name, List<DeferredBlock<Block>> bases,
			Block copyFrom, float destroyTime, float explosionResistance) {
		List<DeferredBlock<Block>> blocks = new ArrayList<>(bases.size());
		for (int i = 0; i < bases.size(); i++) {
			int index = i;
			blocks.add(registerBlock(name + (i + 1),
					props -> new StairBlock(bases.get(index).get().defaultBlockState(), props),
					gradeProperties(copyFrom, destroyTime, explosionResistance, i)));
		}
		return Collections.unmodifiableList(blocks);
	}

	private static List<DeferredBlock<Block>> registerGradeSlabs(@NotNull String name, List<DeferredBlock<Block>> bases,
			Block copyFrom, float destroyTime, float explosionResistance) {
		List<DeferredBlock<Block>> blocks = new ArrayList<>(bases.size());
		for (int i = 0; i < bases.size(); i++) {
			blocks.add(registerBlock(name + (i + 1),
					SlabBlock::new,
					gradeProperties(copyFrom, destroyTime, explosionResistance, i)));
		}
		return Collections.unmodifiableList(blocks);
	}

	private static List<DeferredBlock<Block>> registerGradeWalls(@NotNull String name, List<DeferredBlock<Block>> bases,
			Block copyFrom, float destroyTime, float explosionResistance) {
		List<DeferredBlock<Block>> blocks = new ArrayList<>(bases.size());
		for (int i = 0; i < bases.size(); i++) {
			blocks.add(registerBlock(name + (i + 1),
					WallBlock::new,
					gradeProperties(copyFrom, destroyTime, explosionResistance, i).forceSolidOn()));
		}
		return Collections.unmodifiableList(blocks);
	}

	private static BlockBehaviour.Properties gradeProperties(Block copyFrom, float destroyTime, float explosionResistance, int index) {
		float currentDestroyTime = destroyTime <= 0 ? destroyTime : destroyTime * (index + 1) * 0.2f * 9;
		float currentExplosionResistance = explosionResistance * (index + 1) * 9 * 0.35f;
		return BlockBehaviour.Properties.ofLegacyCopy(copyFrom).requiresCorrectToolForDrops()
				.strength(currentDestroyTime, currentExplosionResistance <= 0 ? Float.MAX_VALUE : currentExplosionResistance);
	}

	private static <B extends Block> DeferredBlock<B> registerBlock(String name, Function<BlockBehaviour.Properties, ? extends B> func, BlockBehaviour.Properties props) {
		return BLOCK_REGISTER.registerBlock(name, func, props);
	}

	private static List<DeferredBlock<Block>> registerGradeBlock(@NotNull String name, Block block, float destroyTime, float explosionResistance) {
		return registerGradeBlock(name, block, Block::new, destroyTime, explosionResistance, 5);
	}
}
