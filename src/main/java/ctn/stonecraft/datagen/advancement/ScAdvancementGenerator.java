package ctn.stonecraft.datagen.advancement;

import ctn.stonecraft.common.trigger.CountCriterionTrigger;
import ctn.stonecraft.datagen.ScTags;
import ctn.stonecraft.datagen.tool.AdvancementProviderTool;
import ctn.stonecraft.init.ScItems;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.function.Consumer;

import static ctn.stonecraft.StoneCraft.path;
import static ctn.stonecraft.datagen.ScTags.ScItems.ADVANCEMENT_ROOT_ITEM;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_BLOCK_LV1;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_BLOCK_LV2;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_BLOCK_LV3;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_BLOCK_LV4;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_BLOCK_LV5;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_HAMMER_TOOL;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_STONE_ARMOR;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_STONE_ARMOR_LV5;
import static ctn.stonecraft.datagen.ScTags.ScItems.STONE_FOOD;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_STONE_BOOTS_LV5;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_STONE_CHESTPLATE_LV5;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_STONE_HELMET_LV5;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_STONE_LEGGINGS_LV5;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_VARIANT;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_VARIANT_SLABS;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_VARIANT_STAIRS;
import static ctn.stonecraft.datagen.ScTags.ScItems.COMPRESSED_VARIANT_WALLS;
import static ctn.stonecraft.datagen.tool.AdvancementProviderTool.*;
import static net.neoforged.neoforge.common.data.AdvancementProvider.AdvancementGenerator;

public final class ScAdvancementGenerator implements AdvancementGenerator {
	public static final String STONE_ADVENTURE_ID = "stone_adventure";
	public static final Item[] ALL_STONE_FOOD     = {
			ScItems.STONE_APPLE.get(),
			ScItems.STONE_BREAD.get(),
			ScItems.STONE_CARROT.get(),
			ScItems.STONE_KELP.get(),
			ScItems.STONE_MELON_SLICE.get(),
			ScItems.STONE_POTATO.get(),
			ScItems.STONE_HODGEPODGE.get(),
			ScItems.STONICKERS.get(),
			ScItems.STONE_COOKED_COD.get(),
			ScItems.STONE_COOKIE.get(),
			ScItems.STONE_COOKED_BEEF.get(),
			ScItems.STONE_GLOW_BERRIES.get(),
			ScItems.STONE_SWEET_BERRIES.get(),
			ScItems.COMPRESSED_STONICKERS_LV1.get(),
			ScItems.COMPRESSED_STONICKERS_LV2.get(),
			ScItems.COMPRESSED_STONICKERS_LV3.get(),
			ScItems.COMPRESSED_STONICKERS_LV4.get(),
			ScItems.COMPRESSED_STONICKERS_LV5.get()
	};
	
	public static final String TEN_STONES_EATEN         = "ten_stones_eaten";
	public static final String GET_COBBLESTONE          = "get_cobblestone";
	public static final String GET_BLACKSTONE           = "get_blackstone";
	public static final String GET_ANDESITE             = "get_andesite";
	public static final String GET_DIORITE              = "get_diorite";
	public static final String GET_TUFF                 = "get_tuff";
	public static final String GET_CALCITE              = "get_calcite";
	public static final String GET_COBBLED_DEEPSLATE    = "get_cobbled_deepslate";
	public static final String GET_OBSIDIAN             = "get_obsidian";
	public static final String GET_BEDROCK              = "get_bedrock";
	public static final String GET_END_STONE            = "get_end_stone";
	public static final String GET_NETHERRACK           = "get_netherrack";
	public static final String GET_MOSSY_COBBLESTONE    = "get_mossy_cobblestone";
	public static final String GET_GRANITE              = "get_granite";
	public static final String GET_FLINT                = "get_flint";
	public static final String GET_REDSTONE             = "get_redstone";
	public static final String OUR_TRIO                 = "our_trio";
	public static final String STONE_EATER              = "stone_eater";
	public static final String EPIC_STONE_FEAST         = "epic_stone_feast";
	public static final String STONE_CONVERT            = "stone_convert";
	public static final String VILLAGER_MASON_ON_TRADES = "villager_mason_on_trades";
	
	public static final String COMPRESSED_LV1       = "compressed_lv1";
	public static final String COMPRESSED_LV2       = "compressed_lv2";
	public static final String COMPRESSED_LV3       = "compressed_lv3";
	public static final String COMPRESSED_LV4       = "compressed_lv4";
	public static final String COMPRESSED_LV5       = "compressed_lv5";
	public static final String COMPRESSED_BUILDING  = "compressed_building";
	public static final String COMPRESSED_ARCHITECT = "compressed_architect";
	
	public static final String STONE_HAMMER     = "stone_hammer";
	public static final String STONE_HAMMER_LV5 = "stone_hammer_lv5";
	public static final String STONE_SWORD      = "stone_sword";
	public static final String STONE_SWORD_LV5  = "stone_sword_lv5";
	public static final String STONE_AXE        = "stone_axe";
	public static final String STONE_AXE_LV5    = "stone_axe_lv5";
	/// 与标签常量 ScTags.ScItems.STONE_SHIELD 同名，标签处使用全限定名
	public static final String STONE_SHIELD     = "stone_shield";
	public static final String STONE_SHIELD_LV5 = "stone_shield_lv5";
	public static final String STONE_ARMOR      = "stone_armor";
	public static final String STONE_ARMOR_FULL = "stone_armor_full";
	
	@Override
	public void generate(HolderLookup.@NotNull Provider provider,
			@NotNull Consumer<AdvancementHolder> saver,
			@NotNull ExistingFileHelper helper) {
		/// 根
		AdvancementHolder root = save(Advancement.Builder.advancement().display(
								Items.COBBLESTONE,
								titleText(STONE_ADVENTURE_ID),
								descriptionText(STONE_ADVENTURE_ID),
								path("textures/block/compressed_cobblestone/lv1.png"),
								AdvancementType.TASK,
								true,
								true,
								false)
						.requirements(AdvancementRequirements.Strategy.OR)
						.addCriterion("get_stone", obtainItem(matchItems(ADVANCEMENT_ROOT_ITEM))),
				saver, saAdvancementId("root"));
		
		/// 采石
		AdvancementHolder getCobblestone = createObtainAdv(
				root, saver, saAdvancementId(GET_COBBLESTONE),
				Items.COBBLESTONE, AdvancementType.TASK,
				false);
		AdvancementHolder getMossyCobblestone = createObtainAdv(
				getCobblestone, saver, saAdvancementId(GET_MOSSY_COBBLESTONE),
				Items.MOSSY_COBBLESTONE, AdvancementType.TASK,
				false);
		AdvancementHolder getFlint = createObtainAdv(
				getCobblestone, saver, saAdvancementId(GET_FLINT),
				Items.FLINT, AdvancementType.TASK,
				false);
		AdvancementHolder getGranite = createObtainAdv(
				getCobblestone, saver, saAdvancementId(GET_GRANITE),
				Items.GRANITE, AdvancementType.TASK,
				false);
		AdvancementHolder getAndesite = createObtainAdv(
				getCobblestone, saver, saAdvancementId(GET_ANDESITE),
				Items.ANDESITE, AdvancementType.TASK,
				false);
		AdvancementHolder getDiorite = createObtainAdv(
				getCobblestone, saver, saAdvancementId(GET_DIORITE),
				Items.DIORITE, AdvancementType.TASK,
				false);
		AdvancementHolder getCobbledDeepslate = createObtainAdv(
				getCobblestone, saver, saAdvancementId(GET_COBBLED_DEEPSLATE),
				Items.COBBLED_DEEPSLATE, AdvancementType.TASK,
				false);
		AdvancementHolder getTuff = createObtainAdv(
				getCobbledDeepslate, saver, saAdvancementId(GET_TUFF),
				Items.TUFF, AdvancementType.TASK,
				false);
		AdvancementHolder getCalcite = createObtainAdv(
				getCobbledDeepslate, saver, saAdvancementId(GET_CALCITE),
				Items.CALCITE, AdvancementType.TASK,
				false);
		AdvancementHolder getObsidian = createObtainAdv(
				getCobbledDeepslate, saver, saAdvancementId(GET_OBSIDIAN),
				Items.OBSIDIAN, AdvancementType.TASK,
				false);
		AdvancementHolder getBedrock = createObtainAdv(
				getObsidian, saver, saAdvancementId(GET_BEDROCK),
				Items.BEDROCK, AdvancementType.CHALLENGE,
				false);
		AdvancementHolder getNetherrack = createObtainAdv(
				getObsidian, saver, saAdvancementId(GET_NETHERRACK),
				Items.NETHERRACK, AdvancementType.TASK,
				false);
		AdvancementHolder getBlackstone = createObtainAdv(
				getNetherrack, saver, saAdvancementId(GET_BLACKSTONE),
				Items.BLACKSTONE, AdvancementType.TASK,
				false);
		AdvancementHolder getEndStone = createObtainAdv(
				getObsidian, saver, saAdvancementId(GET_END_STONE),
				Items.END_STONE, AdvancementType.TASK,
				false);
		AdvancementHolder getRedstone = createObtainAdv(
				getCobblestone, saver, saAdvancementId(GET_REDSTONE),
				Items.REDSTONE, AdvancementType.TASK,
				false);
		AdvancementHolder ourTrio = save(
				Advancement.Builder.advancement().parent(getCobblestone).display(
								Items.GRANITE,
								titleText(saAdvancementId(OUR_TRIO)),
								descriptionText(saAdvancementId(OUR_TRIO)),
								null,
								AdvancementType.GOAL,
								true,
								true,
								false)
						.addCriterion(GET_GRANITE, obtainItem(matchItems(Items.GRANITE)))
						.addCriterion(GET_ANDESITE, obtainItem(matchItems(Items.ANDESITE)))
						.addCriterion(GET_DIORITE, obtainItem(matchItems(Items.DIORITE))),
				saver, saAdvancementId(OUR_TRIO));
		
		/// 炼石
		AdvancementHolder stoneConvert = save(
				Advancement.Builder.advancement().parent(getCobblestone).display(
								ScItems.STONE_CONVERT_TABLE.get(),
								titleText(saAdvancementId(STONE_CONVERT)),
								descriptionText(saAdvancementId(STONE_CONVERT)),
								null,
								AdvancementType.TASK,
								true,
								true,
								false)
						/// 该进度由 StoneConvertTableEvents 在服务端直接授予，判据仅作占位
						.addCriterion("use_stone_convert_table",
								CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance())),
				saver, saAdvancementId(STONE_CONVERT));

		/// 序章补全：石粒、通宝、石食
		AdvancementHolder stoneNugget = createObtainAdv(
				getCobblestone, saver, saAdvancementId("stone_nugget"),
				ScItems.STONE_NUGGET, AdvancementType.TASK,
				false);
		AdvancementHolder stoneCoin = createObtainAdv(
				stoneNugget, saver, saAdvancementId("stone_coin"),
				ScItems.STONE_COIN, AdvancementType.TASK,
				false);
		AdvancementHolder stoneFood = createObtainAdv(
				getCobblestone, saver, saAdvancementId("stone_food"),
				ScItems.STONE_BREAD, AdvancementType.TASK,
				false, STONE_FOOD);
		AdvancementHolder stoneHodgepodge = createObtainAdv(
				stoneFood, saver, saAdvancementId("stone_hodgepodge"),
				ScItems.STONE_HODGEPODGE, AdvancementType.TASK,
				false);
		AdvancementHolder villagerMasonOnTrades;
		{
			CompoundTag nbt = new CompoundTag();
			CompoundTag nbt2 = new CompoundTag();
			nbt2.putString("profession", "minecraft:mason");
			nbt.put("VillagerData", nbt2);
			EntityPredicate.Builder villager = EntityPredicate.Builder.entity().nbt(new NbtPredicate(nbt));
			TradeTrigger.TriggerInstance triggerInstance = new TradeTrigger.TriggerInstance(Optional.empty(),
					Optional.of(EntityPredicate.wrap(villager)), Optional.empty());
			villagerMasonOnTrades = save(
					Advancement.Builder.advancement().parent(getCobblestone).display(
							ScItems.STONE_COIN,
							titleText(saAdvancementId(VILLAGER_MASON_ON_TRADES)),
							descriptionText(saAdvancementId(VILLAGER_MASON_ON_TRADES)),
							null,
							AdvancementType.TASK,
							true,
							true,
							false
					).addCriterion("mason", CriteriaTriggers.TRADE.createCriterion(triggerInstance)),
					saver, saAdvancementId(VILLAGER_MASON_ON_TRADES));
		}
		
		/// 压缩
		AdvancementHolder compressedLv1 = createObtainAdv(
				getCobblestone, saver, saAdvancementId(COMPRESSED_LV1),
				ScItems.COMPRESSED_COBBLESTONE.get(0), AdvancementType.TASK,
				false, COMPRESSED_BLOCK_LV1);
		AdvancementHolder compressedLv2 = createObtainAdv(
				compressedLv1, saver, saAdvancementId(COMPRESSED_LV2),
				ScItems.COMPRESSED_COBBLESTONE.get(1), AdvancementType.TASK,
				false, COMPRESSED_BLOCK_LV2);
		AdvancementHolder compressedLv3 = createObtainAdv(
				compressedLv2, saver, saAdvancementId(COMPRESSED_LV3),
				ScItems.COMPRESSED_COBBLESTONE.get(2), AdvancementType.GOAL,
				false, COMPRESSED_BLOCK_LV3);
		AdvancementHolder compressedLv4 = createObtainAdv(
				compressedLv3, saver, saAdvancementId(COMPRESSED_LV4),
				ScItems.COMPRESSED_COBBLESTONE.get(3), AdvancementType.GOAL,
				false, COMPRESSED_BLOCK_LV4);
		AdvancementHolder compressedLv5 = createObtainAdv(
				compressedLv4, saver, saAdvancementId(COMPRESSED_LV5),
				ScItems.COMPRESSED_COBBLESTONE.get(4), AdvancementType.CHALLENGE,
				false, COMPRESSED_BLOCK_LV5);

		/// 压缩石镐
		createObtainAdv(
				compressedLv1, saver, saAdvancementId("pickaxe_lv1"),
				ScItems.COMPRESSED_STONE_PICKAXE_LV1.get(), AdvancementType.TASK,
				false);
		createObtainAdv(
				compressedLv2, saver, saAdvancementId("pickaxe_lv2"),
				ScItems.COMPRESSED_STONE_PICKAXE_LV2.get(), AdvancementType.TASK,
				false);
		createObtainAdv(
				compressedLv3, saver, saAdvancementId("pickaxe_lv3"),
				ScItems.COMPRESSED_STONE_PICKAXE_LV3.get(), AdvancementType.GOAL,
				false);
		AdvancementHolder compressedBuilding = createObtainAdv(
				compressedLv1, saver, saAdvancementId(COMPRESSED_BUILDING),
				ScItems.COMPRESSED_COBBLESTONE_STAIRS.get(0), AdvancementType.TASK,
				false, COMPRESSED_VARIANT);
		AdvancementHolder compressedArchitect = save(
				Advancement.Builder.advancement().parent(compressedBuilding).display(
								ScItems.COMPRESSED_COBBLESTONE_WALLS.get(0),
								titleText(saAdvancementId(COMPRESSED_ARCHITECT)),
								descriptionText(saAdvancementId(COMPRESSED_ARCHITECT)),
								null,
								AdvancementType.CHALLENGE,
								true,
								true,
								false)
						.addCriterion("stairs", obtainItem(matchItems(COMPRESSED_VARIANT_STAIRS)))
						.addCriterion("slabs", obtainItem(matchItems(COMPRESSED_VARIANT_SLABS)))
						.addCriterion("walls", obtainItem(matchItems(COMPRESSED_VARIANT_WALLS))),
				saver, saAdvancementId(COMPRESSED_ARCHITECT));
		
		/// 装备
		AdvancementHolder stoneHammer = createObtainAdv(
				compressedLv1, saver, saAdvancementId(STONE_HAMMER),
				ScItems.COMPRESSED_STONE_HAMMER_LV0.get(), AdvancementType.TASK,
				false, COMPRESSED_HAMMER_TOOL);
		AdvancementHolder stoneHammerLv5 = createObtainAdv(
				stoneHammer, saver, saAdvancementId(STONE_HAMMER_LV5),
				ScItems.COMPRESSED_STONE_HAMMER_LV5.get(), AdvancementType.GOAL,
				false);
		AdvancementHolder stoneSword = createObtainAdv(
				compressedLv1, saver, saAdvancementId(STONE_SWORD),
				ScItems.COMPRESSED_STONE_SWORD_LV1.get(), AdvancementType.TASK,
				false);
		AdvancementHolder stoneSwordLv5 = createObtainAdv(
				stoneSword, saver, saAdvancementId(STONE_SWORD_LV5),
				ScItems.COMPRESSED_STONE_SWORD_LV5.get(), AdvancementType.GOAL,
				false);
		AdvancementHolder stoneAxe = createObtainAdv(
				compressedLv1, saver, saAdvancementId(STONE_AXE),
				ScItems.COMPRESSED_STONE_AXE_LV1.get(), AdvancementType.TASK,
				false);
		AdvancementHolder stoneAxeLv5 = createObtainAdv(
				stoneAxe, saver, saAdvancementId(STONE_AXE_LV5),
				ScItems.COMPRESSED_STONE_AXE_LV5.get(), AdvancementType.GOAL,
				false);
		AdvancementHolder stoneShield = createObtainAdv(
				compressedLv1, saver, saAdvancementId(STONE_SHIELD),
				ScItems.STONE_SHIELD_LV0.get(), AdvancementType.TASK,
				false, ScTags.ScItems.STONE_SHIELD);
		AdvancementHolder stoneShieldLv5 = createObtainAdv(
				stoneShield, saver, saAdvancementId(STONE_SHIELD_LV5),
				ScItems.STONE_SHIELD_LV5.get(), AdvancementType.GOAL,
				false);
		AdvancementHolder stoneArmor = createObtainAdv(
				compressedLv1, saver, saAdvancementId(STONE_ARMOR),
				ScItems.COMPRESSED_STONE_HELMET_LV1.get(), AdvancementType.TASK,
				false, COMPRESSED_STONE_ARMOR);
		AdvancementHolder stoneArmorLv5 = createObtainAdv(
			stoneArmor, saver, saAdvancementId("stone_armor_lv5"),
			ScItems.COMPRESSED_STONE_HELMET_LV5.get(), AdvancementType.GOAL,
			false, COMPRESSED_STONE_ARMOR_LV5);

		AdvancementHolder stoneArmorFull = save(
				Advancement.Builder.advancement().parent(stoneArmorLv5).display(
								ScItems.COMPRESSED_STONE_CHESTPLATE_LV5.get(),
								titleText(saAdvancementId(STONE_ARMOR_FULL)),
								descriptionText(saAdvancementId(STONE_ARMOR_FULL)),
								null,
								AdvancementType.CHALLENGE,
								true,
								true,
								false)
						.addCriterion("helmet", obtainItem(matchItems(COMPRESSED_STONE_HELMET_LV5)))
						.addCriterion("chestplate", obtainItem(matchItems(COMPRESSED_STONE_CHESTPLATE_LV5)))
						.addCriterion("leggings", obtainItem(matchItems(COMPRESSED_STONE_LEGGINGS_LV5)))
						.addCriterion("boots", obtainItem(matchItems(COMPRESSED_STONE_BOOTS_LV5))),
				saver, saAdvancementId(STONE_ARMOR_FULL));
		
		/// 食石
		AdvancementHolder edibleStoneFood = save(
				Advancement.Builder.advancement().parent(root).display(
						ScItems.STONE_APPLE,
						titleText(saAdvancementId(STONE_EATER)),
						descriptionText(saAdvancementId(STONE_EATER)),
						null,
						AdvancementType.TASK,
						true,
						true,
						false
				).addCriterion("eater_stone_food", ConsumeItemTrigger.TriggerInstance.usedItem(matchItems(ALL_STONE_FOOD))),
				saver, saAdvancementId(STONE_EATER));
		Advancement.Builder edibleTenStoneFoodBuilder = Advancement.Builder.advancement().parent(edibleStoneFood).display(
				ScItems.STONE_HODGEPODGE,
				titleText(saAdvancementId(TEN_STONES_EATEN)),
				descriptionText(saAdvancementId(TEN_STONES_EATEN)),
				null,
				AdvancementType.GOAL,
				true,
				true,
				false);
		ResourceLocation tenStonesEaten = path(TEN_STONES_EATEN);
		for (int i = 0; i < 10; i++) {
			edibleTenStoneFoodBuilder.addCriterion(String.valueOf(i),
					CountCriterionTrigger.TriggerInstance.createCriterion(
							tenStonesEaten,
							matchItems(ALL_STONE_FOOD)));
		}
		AdvancementHolder edibleTenStoneFood = save(edibleTenStoneFoodBuilder, saver, saAdvancementId(TEN_STONES_EATEN));
		Advancement.Builder edibleAllStoneFoodBuilder = Advancement.Builder.advancement().parent(edibleTenStoneFood).display(
				ScItems.STONICKERS,
				titleText(saAdvancementId(EPIC_STONE_FEAST)),
				descriptionText(saAdvancementId(EPIC_STONE_FEAST)),
				null,
				AdvancementType.CHALLENGE,
				true,
				true,
				false);
		for (Item item : ALL_STONE_FOOD) {
			edibleAllStoneFoodBuilder.addCriterion(item.getDescriptionId(),
					ConsumeItemTrigger.TriggerInstance.usedItem(matchItems(item)));
		}
		AdvancementHolder edibleAllStoneFood = save(edibleAllStoneFoodBuilder, saver, saAdvancementId(EPIC_STONE_FEAST));
	}
	
	public static @NotNull String saAdvancementId(String id) {
		return AdvancementProviderTool.advancementId(STONE_ADVENTURE_ID, id);
	}
}