package ctn.stonecraft.datagen;

import ctn.stonecraft.init.ScBlocks;
import ctn.stonecraft.init.ScCreativeModeTabs;
import ctn.stonecraft.init.ScEntityTypes;
import ctn.stonecraft.init.ScItems;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.List;
import java.util.function.Supplier;

import static ctn.stonecraft.StoneCraft.SC_ID;
import static ctn.stonecraft.common.entity.projectile.stone_nugget.AbsStoneNuggetProjectile.SHOW_SKIP_RESULT_OTHERS_TEXT;
import static ctn.stonecraft.common.entity.projectile.stone_nugget.AbsStoneNuggetProjectile.SHOW_SKIP_RESULT_OWNER_TEXT;
import static ctn.stonecraft.datagen.advancement.ScAdvancementGenerator.*;
import static ctn.stonecraft.init.ScEnchantments.*;

public class ScI18ZhCn extends LanguageProvider {
	public static final String[] GRADE = {"一级压缩", "二级压缩", "三级压缩", "四级压缩", "五级压缩"};

	public ScI18ZhCn(PackOutput output) {
		super(output, SC_ID, "zh_cn");
	}

	@Override
	protected void addTranslations() {
		getModName(SC_ID, "石头工艺");

		//region 方块
		addBlocks(ScBlocks.COMPRESSED_COBBLESTONE, "圆石");
		addBlocks(ScBlocks.COMPRESSED_COBBLESTONE_STAIRS, "圆石楼梯");
		addBlocks(ScBlocks.COMPRESSED_COBBLESTONE_SLABS, "圆石台阶");
		addBlocks(ScBlocks.COMPRESSED_COBBLESTONE_WALLS, "圆石墙");
		addBlocks(ScBlocks.COMPRESSED_MOSSY_COBBLESTONE, "苔石");
		addBlocks(ScBlocks.COMPRESSED_MOSSY_COBBLESTONE_STAIRS, "苔石楼梯");
		addBlocks(ScBlocks.COMPRESSED_MOSSY_COBBLESTONE_SLABS, "苔石台阶");
		addBlocks(ScBlocks.COMPRESSED_MOSSY_COBBLESTONE_WALLS, "苔石墙");
		addBlocks(ScBlocks.COMPRESSED_STONE, "石头");
		addBlocks(ScBlocks.COMPRESSED_STONE_STAIRS, "石头楼梯");
		addBlocks(ScBlocks.COMPRESSED_STONE_SLABS, "石头台阶");
		addBlocks(ScBlocks.COMPRESSED_GRANITE, "花岗岩");
		addBlocks(ScBlocks.COMPRESSED_GRANITE_STAIRS, "花岗岩楼梯");
		addBlocks(ScBlocks.COMPRESSED_GRANITE_SLABS, "花岗岩台阶");
		addBlocks(ScBlocks.COMPRESSED_GRANITE_WALLS, "花岗岩墙");
		addBlocks(ScBlocks.COMPRESSED_ANDESITE, "安山岩");
		addBlocks(ScBlocks.COMPRESSED_ANDESITE_STAIRS, "安山岩楼梯");
		addBlocks(ScBlocks.COMPRESSED_ANDESITE_SLABS, "安山岩台阶");
		addBlocks(ScBlocks.COMPRESSED_ANDESITE_WALLS, "安山岩墙");
		addBlocks(ScBlocks.COMPRESSED_DIORITE, "闪长岩");
		addBlocks(ScBlocks.COMPRESSED_DIORITE_STAIRS, "闪长岩楼梯");
		addBlocks(ScBlocks.COMPRESSED_DIORITE_SLABS, "闪长岩台阶");
		addBlocks(ScBlocks.COMPRESSED_DIORITE_WALLS, "闪长岩墙");
		addBlocks(ScBlocks.COMPRESSED_BEDROCK, "基岩");
		addBlocks(ScBlocks.COMPRESSED_END_STONE, "末地石");
		addBlocks(ScBlocks.COMPRESSED_OBSIDIAN, "黑耀石");
		addBlock(ScBlocks.GLOWINGOBSIDIAN, "发光的黑耀石");
		addBlocks(ScBlocks.COMPRESSED_GLOWINGOBSIDIAN, "发光的黑耀石");
		addBlocks(ScBlocks.COMPRESSED_CRYING_OBSIDIAN, "哭泣的黑耀石");
		addBlocks(ScBlocks.COMPRESSED_PRISMARINE, "海晶石");
		addBlocks(ScBlocks.COMPRESSED_PRISMARINE_STAIRS, "海晶石楼梯");
		addBlocks(ScBlocks.COMPRESSED_PRISMARINE_SLABS, "海晶石台阶");
		addBlocks(ScBlocks.COMPRESSED_PRISMARINE_WALLS, "海晶石墙");
		addBlocks(ScBlocks.COMPRESSED_DARK_PRISMARINE, "暗海晶石");
		addBlocks(ScBlocks.COMPRESSED_DARK_PRISMARINE_STAIRS, "暗海晶石楼梯");
		addBlocks(ScBlocks.COMPRESSED_DARK_PRISMARINE_SLABS, "暗海晶石台阶");
		addBlocks(ScBlocks.COMPRESSED_DARK_PRISMARINE_WALLS, "暗海晶石墙");
		addBlocks(ScBlocks.COMPRESSED_NETHERRACK, "下界岩");
		addBlocks(ScBlocks.COMPRESSED_GLOWSTONE, "荧石");
		addBlocks(ScBlocks.COMPRESSED_BLACKSTONE, "黑石");
		addBlocks(ScBlocks.COMPRESSED_BLACKSTONE_STAIRS, "黑石楼梯");
		addBlocks(ScBlocks.COMPRESSED_BLACKSTONE_SLABS, "黑石台阶");
		addBlocks(ScBlocks.COMPRESSED_BLACKSTONE_WALLS, "黑石墙");
		addBlocks(ScBlocks.COMPRESSED_CALCITE, "方解石");
		addBlocks(ScBlocks.COMPRESSED_DEEPSLATE, "深板岩");
		addBlocks(ScBlocks.COMPRESSED_COBBLED_DEEPSLATE, "深板岩圆石");
		addBlocks(ScBlocks.COMPRESSED_COBBLED_DEEPSLATE_STAIRS, "深板岩圆石楼梯");
		addBlocks(ScBlocks.COMPRESSED_COBBLED_DEEPSLATE_SLABS, "深板岩圆石台阶");
		addBlocks(ScBlocks.COMPRESSED_COBBLED_DEEPSLATE_WALLS, "深板岩圆石墙");
		addBlocks(ScBlocks.COMPRESSED_BASALT, "玄武岩");
		addBlocks(ScBlocks.COMPRESSED_TUFF, "凝灰岩");
		addBlocks(ScBlocks.COMPRESSED_TUFF_STAIRS, "凝灰岩楼梯");
		addBlocks(ScBlocks.COMPRESSED_TUFF_SLABS, "凝灰岩台阶");
		addBlocks(ScBlocks.COMPRESSED_TUFF_WALLS, "凝灰岩墙");
		addBlocks(ScBlocks.COMPRESSED_DRIPSTONE_BLOCK, "滴水石");
		add(ScBlocks.STONE_CONVERT_TABLE.get(), "石头转换台");
		add(ScBlocks.COMPRESSED_STONE_CHEST_LV0.get(), "石箱");
		addBlocks(ScBlocks.COMPRESSED_STONE_CHEST, "石箱");
		add("container.stonecraft.stone_convert_table", "石头转化台");
		//endregion

		//region 创造模式分页面
		add(ScCreativeModeTabs.BLOCK, "石头工艺-方块");
		add(ScCreativeModeTabs.ITEM, "石头工艺-物品");
		add(ScCreativeModeTabs.TOOL, "石头工艺-工具");
		add(ScCreativeModeTabs.COMBAT_SUPPLIES, "石头工艺-战斗用品");
		add(ScCreativeModeTabs.FOOD, "石头工艺-食物");
		//endregion

		//region 物品
		add(ScItems.COMPRESSED_STONE_SWORD_LV1.get(), "一级压缩石剑");
		add(ScItems.COMPRESSED_STONE_SWORD_LV2.get(), "二级压缩石剑");
		add(ScItems.COMPRESSED_STONE_SWORD_LV3.get(), "三级压缩石剑");
		add(ScItems.COMPRESSED_STONE_SWORD_LV4.get(), "四级压缩石剑");
		add(ScItems.COMPRESSED_STONE_SWORD_LV5.get(), "五级压缩石剑");
		add(ScItems.COMPRESSED_STONE_AXE_LV1.get(), "一级压缩石斧");
		add(ScItems.COMPRESSED_STONE_AXE_LV2.get(), "二级压缩石斧");
		add(ScItems.COMPRESSED_STONE_AXE_LV3.get(), "三级压缩石斧");
		add(ScItems.COMPRESSED_STONE_AXE_LV4.get(), "四级压缩石斧");
		add(ScItems.COMPRESSED_STONE_AXE_LV5.get(), "五级压缩石斧");
		add(ScItems.COMPRESSED_STONE_PICKAXE_LV1.get(), "一级压缩石镐");
		add(ScItems.COMPRESSED_STONE_PICKAXE_LV2.get(), "二级压缩石镐");
		add(ScItems.COMPRESSED_STONE_PICKAXE_LV3.get(), "三级压缩石镐");
		add(ScItems.COMPRESSED_STONE_PICKAXE_LV4.get(), "四级压缩石镐");
		add(ScItems.COMPRESSED_STONE_PICKAXE_LV5.get(), "五级压缩石镐");
		add(ScItems.COMPRESSED_STONE_SHOVEL_LV1.get(), "一级压缩石锹");
		add(ScItems.COMPRESSED_STONE_SHOVEL_LV2.get(), "二级压缩石锹");
		add(ScItems.COMPRESSED_STONE_SHOVEL_LV3.get(), "三级压缩石锹");
		add(ScItems.COMPRESSED_STONE_SHOVEL_LV4.get(), "四级压缩石锹");
		add(ScItems.COMPRESSED_STONE_SHOVEL_LV5.get(), "五级压缩石锹");
		add(ScItems.COMPRESSED_STONE_HOE_LV1.get(), "一级压缩石锄");
		add(ScItems.COMPRESSED_STONE_HOE_LV2.get(), "二级压缩石锄");
		add(ScItems.COMPRESSED_STONE_HOE_LV3.get(), "三级压缩石锄");
		add(ScItems.COMPRESSED_STONE_HOE_LV4.get(), "四级压缩石锄");
		add(ScItems.COMPRESSED_STONE_HOE_LV5.get(), "五级压缩石锄");
		add(ScItems.VERSATILE_STONE_TOOL.get(), "石制多功能工具");
		add(ScItems.VERSATILE_COMPRESSED_STONE_TOOL_LV1.get(), "一级压缩石制多功能工具");
		add(ScItems.VERSATILE_COMPRESSED_STONE_TOOL_LV2.get(), "二级压缩石制多功能工具");
		add(ScItems.VERSATILE_COMPRESSED_STONE_TOOL_LV3.get(), "三级压缩石制多功能工具");
		add(ScItems.VERSATILE_COMPRESSED_STONE_TOOL_LV4.get(), "四级压缩石制多功能工具");
		add(ScItems.VERSATILE_COMPRESSED_STONE_TOOL_LV5.get(), "五级压缩石制多功能工具");
		add(ScItems.COMPRESSED_STONE_HAMMER_LV0.get(), "石锤");
		add(ScItems.COMPRESSED_STONE_HAMMER_LV1.get(), "一级压缩石锤");
		add(ScItems.COMPRESSED_STONE_HAMMER_LV2.get(), "二级压缩石锤");
		add(ScItems.COMPRESSED_STONE_HAMMER_LV3.get(), "三级压缩石锤");
		add(ScItems.COMPRESSED_STONE_HAMMER_LV4.get(), "四级压缩石锤");
		add(ScItems.COMPRESSED_STONE_HAMMER_LV5.get(), "五级压缩石锤");
		add(ScItems.STONE_SHIELD_LV0.get(), "石盾");
		add(ScItems.STONE_SHIELD_LV1.get(), "一级压缩石盾");
		add(ScItems.STONE_SHIELD_LV2.get(), "二级压缩石盾");
		add(ScItems.STONE_SHIELD_LV3.get(), "三级压缩石盾");
		add(ScItems.STONE_SHIELD_LV4.get(), "四级压缩石盾");
		add(ScItems.STONE_SHIELD_LV5.get(), "五级压缩石盾");
		add(ScItems.STONE_APPLE.get(), "石头苹果");
		add(ScItems.STONE_BREAD.get(), "石头面包");
		add(ScItems.STONE_CARROT.get(), "石头胡萝卜");
		add(ScItems.STONE_KELP.get(), "石头海带");
		add(ScItems.STONE_MELON_SLICE.get(), "石头西瓜片");
		add(ScItems.STONE_POTATO.get(), "石头马铃薯");
		add(ScItems.STONE_HODGEPODGE.get(), "石物大杂烩");
		add(ScItems.STONE_NUGGET.get(), "石粒");
		add(ScItems.STONE_COIN.get(), "石币");
		add(ScItems.STONE_HELMET.get(), "石盔");
		add(ScItems.STONE_CHESTPLATE.get(), "石甲");
		add(ScItems.STONE_LEGGINGS.get(), "石护腿");
		add(ScItems.STONE_BOOTS.get(), "石靴");
		add(ScItems.COMPRESSED_STONE_HELMET_LV1.get(), "一级压缩石盔");
		add(ScItems.COMPRESSED_STONE_CHESTPLATE_LV1.get(), "一级压缩石甲");
		add(ScItems.COMPRESSED_STONE_LEGGINGS_LV1.get(), "一级压缩石护腿");
		add(ScItems.COMPRESSED_STONE_BOOTS_LV1.get(), "一级压缩石靴");
		add(ScItems.COMPRESSED_STONE_HELMET_LV2.get(), "二级压缩石盔");
		add(ScItems.COMPRESSED_STONE_CHESTPLATE_LV2.get(), "二级压缩石甲");
		add(ScItems.COMPRESSED_STONE_LEGGINGS_LV2.get(), "二级压缩石护腿");
		add(ScItems.COMPRESSED_STONE_BOOTS_LV2.get(), "二级压缩石靴");
		add(ScItems.COMPRESSED_STONE_HELMET_LV3.get(), "三级压缩石盔");
		add(ScItems.COMPRESSED_STONE_CHESTPLATE_LV3.get(), "三级压缩石甲");
		add(ScItems.COMPRESSED_STONE_LEGGINGS_LV3.get(), "三级压缩石护腿");
		add(ScItems.COMPRESSED_STONE_BOOTS_LV3.get(), "三级压缩石靴");
		add(ScItems.COMPRESSED_STONE_HELMET_LV4.get(), "四级压缩石盔");
		add(ScItems.COMPRESSED_STONE_CHESTPLATE_LV4.get(), "四级压缩石甲");
		add(ScItems.COMPRESSED_STONE_LEGGINGS_LV4.get(), "四级压缩石护腿");
		add(ScItems.COMPRESSED_STONE_BOOTS_LV4.get(), "四级压缩石靴");
		add(ScItems.COMPRESSED_STONE_HELMET_LV5.get(), "五级压缩石盔");
		add(ScItems.COMPRESSED_STONE_CHESTPLATE_LV5.get(), "五级压缩石甲");
		add(ScItems.COMPRESSED_STONE_LEGGINGS_LV5.get(), "五级压缩石护腿");
		add(ScItems.COMPRESSED_STONE_BOOTS_LV5.get(), "五级压缩石靴");
		add(ScItems.STONICKERS.get(), "石力架");
		add(ScItems.COMPRESSED_STONICKERS_LV1.get(), "一级压缩石力架");
		add(ScItems.COMPRESSED_STONICKERS_LV2.get(), "二级压缩石力架");
		add(ScItems.COMPRESSED_STONICKERS_LV3.get(), "三级压缩石力架");
		add(ScItems.COMPRESSED_STONICKERS_LV4.get(), "四级压缩石力架");
		add(ScItems.COMPRESSED_STONICKERS_LV5.get(), "五级压缩石力架");
		add(ScItems.STONE_COOKED_COD.get(), "石鳕鱼");
		add(ScItems.STONE_COOKIE.get(), "石曲奇");
		add(ScItems.STONE_GLOW_BERRIES.get(), "石发光浆果");
		add(ScItems.STONE_COOKED_BEEF.get(), "石牛排");
		add(ScItems.STONE_SWEET_BERRIES.get(), "石甜浆果");
		add(ScItems.WOOD_SLINGSHOT.get(), "木质弹弓");
		add(ScItems.STONE_SLINGSHOT.get(), "石质弹弓");
		add(ScItems.IRON_SLINGSHOT.get(), "铁质弹弓");
		add(ScItems.GOLD_SLINGSHOT.get(), "金质弹弓");
		add(ScItems.DIAMOND_SLINGSHOT.get(), "钻石质弹弓");
		add(ScItems.NETHERITE_SLINGSHOT.get(), "下界合金质弹弓");
		add(ScItems.STONE_BALL.get(), "石球");
		add(ScItems.STONE_ARROW.get(), "石箭");
		addEntityType(ScEntityTypes.STONE_ARROW, "石箭");
		add(ScItems.STONE_BOW.get(), "石弓");
		//endregion

		//region 附魔
		addEnchantment(STONE_DESTROYER, "石力挖掘");
		addEnchantment(STONE_BUFFER, "石之缓冲");
		addEnchantment(OLDB, "oldb神力");
		//endregion

		//region 成就
		addAdvancement(STONE_ADVENTURE_ID, "石头工艺", "获得“石头”");
		addAdvancement(saAdvancementId(GET_COBBLESTONE), "圆石人启动！", "获得圆石");
		addAdvancement(saAdvancementId(GET_ANDESITE), "按w键进行进行思索.jpg！", "获得安山岩");
		addAdvancement(saAdvancementId(GET_DIORITE), "你搞石英就为了这个？", "获得闪长岩");
		addAdvancement(saAdvancementId(GET_TUFF), "紫水晶必定在此！", "获得凝灰岩");
		addAdvancement(saAdvancementId(GET_CALCITE), "这玩意好看", "获得方解石");
		addAdvancement(saAdvancementId(GET_COBBLED_DEEPSLATE), "真硬！", "获得深板岩圆石");
		addAdvancement(saAdvancementId(GET_OBSIDIAN), "真硬！2.0", "获得黑曜石");
		addAdvancement(saAdvancementId(GET_BEDROCK), "真硬！3.0", "获得基岩");
		addAdvancement(saAdvancementId(GET_END_STONE), "防火，防龙！", "获得末地石");
		addAdvancement(saAdvancementId(GET_NETHERRACK), "嘎嘣脆", "获得下界岩");
		addAdvancement(saAdvancementId(GET_BLACKSTONE), "圆石人启动！2.0", "获得黑石");
		addAdvancement(saAdvancementId(GET_MOSSY_COBBLESTONE), "绿绿的有好多海苔", "获得苔石");
		addAdvancement(saAdvancementId(GET_GRANITE), "抱歉，我忘了", "获得花岗岩");
		addAdvancement(saAdvancementId(OUR_TRIO), "《我们仨》", "获取安山岩、闪长岩和花岗岩");
		addAdvancement(saAdvancementId(GET_FLINT), "这玩意...也算？", "获得燧石");
		addAdvancement(saAdvancementId(VILLAGER_MASON_ON_TRADES), "这都是硬货！", "与石匠交易");
		addAdvancement(saAdvancementId(STONE_EATER), "食石食", "吃掉任意一个石头食物");
		addAdvancement(saAdvancementId(TEN_STONES_EATEN), "食十石食", "吃掉十种不一样的石头食物");
		addAdvancement(saAdvancementId(EPIC_STONE_FEAST), "史诗食世石", "吃掉所有种类的石头食物");
		addAdvancement(saAdvancementId("stone_convert"), "炼石学", "初次使用石头转化台");
		addAdvancement(saAdvancementId("get_redstone"), "赤石", "获得红石");
		addAdvancement(saAdvancementId(COMPRESSED_LV1), "九块石头压一块", "获得任意一种一级压缩方块");
		addAdvancement(saAdvancementId(COMPRESSED_LV2), "八十一块压一块", "获得任意一种二级压缩方块");
		addAdvancement(saAdvancementId(COMPRESSED_LV3), "还能再压？", "获得任意一种三级压缩方块");
		addAdvancement(saAdvancementId(COMPRESSED_LV4), "石头都被压哭了", "获得任意一种四级压缩方块");
		addAdvancement(saAdvancementId(COMPRESSED_LV5), "压到不能再压", "获得任意一种五级压缩方块");
		addAdvancement(saAdvancementId(COMPRESSED_BUILDING), "石头装修队", "把压缩方块做成楼梯、台阶或墙");
		addAdvancement(saAdvancementId(COMPRESSED_ARCHITECT), "全屋石材定制", "同时拥有压缩楼梯、压缩台阶与压缩墙");
		addAdvancement(saAdvancementId(STONE_HAMMER), "一锤定音", "获得压缩石锤");
		addAdvancement(saAdvancementId(STONE_HAMMER_LV5), "锤尽山河", "获得五级压缩石锤");
		addAdvancement(saAdvancementId(STONE_SWORD), "石中剑", "获得压缩石剑");
		addAdvancement(saAdvancementId(STONE_SWORD_LV5), "五级石中剑", "获得五级压缩石剑");
		addAdvancement(saAdvancementId(STONE_AXE), "石斧开山", "获得压缩石斧");
		addAdvancement(saAdvancementId(STONE_AXE_LV5), "五级开山斧", "获得五级压缩石斧");
		addAdvancement(saAdvancementId(STONE_SHIELD), "石头也能当盾", "获得石盾");
		addAdvancement(saAdvancementId(STONE_SHIELD_LV5), "五级龟壳", "获得五级石盾");
		addAdvancement(saAdvancementId(STONE_ARMOR), "把石头穿上身", "获得任意一件压缩石护甲");
		addAdvancement(saAdvancementId(STONE_ARMOR_FULL), "全副石装", "同时拥有五级压缩石头盔、胸甲、护腿与靴子");
		addAdvancement(saAdvancementId("stone_armor_lv5"), "五级压缩石护甲", "获得任意一件五级压缩石护甲");
		addAdvancement(saAdvancementId("stone_nugget"), "获得石粒", "敲石头掉下的碎屑");
		addAdvancement(saAdvancementId("stone_coin"), "石之通宝", "石粒铸成的钱");
		addAdvancement(saAdvancementId("stone_food"), "石头食物", "石头也能下口");
		addAdvancement(saAdvancementId("pickaxe_lv1"), "一级压缩石镐", "获得一级压缩石镐");
		addAdvancement(saAdvancementId("pickaxe_lv2"), "二级压缩石镐", "获得二级压缩石镐");
		addAdvancement(saAdvancementId("pickaxe_lv3"), "三级压缩石镐", "获得三级压缩石镐");
		addAdvancement(saAdvancementId("stone_hodgepodge"), "石物大杂烩", "一锅全是石头");
		//endregion

		//region 实体
		addEntityType(ScEntityTypes.STONE_NUGGET, "石粒");
		add(SHOW_SKIP_RESULT_OWNER_TEXT, "你的成绩是：%d次！");
		add(SHOW_SKIP_RESULT_OTHERS_TEXT, "%s的成绩是：%d次！");
		//endregion
	}

	//region 工具
	public void addBlocks(List<DeferredBlock<Block>> blocks, String name) {
		for (int i = 0, blocksSize = blocks.size(); i < blocksSize; i++) {
			add(blocks.get(i).get(), GRADE[i] + name);
		}
	}

	public <R, T extends R> void add(DeferredHolder<R, T> itemGroup, String name) {
		add("itemGroup." + itemGroup.getId().toString().replace(":", "."), name);
	}

	private void getModName(String modid, String name) {
		add("pack." + modid + ".description", name);
	}

	public void addEnchantment(ResourceKey<Enchantment> enchantment, String name) {
		add(getEnchantmentTranslatable(enchantment), name);
	}

	private void addAdvancement(String key, String titleName, String descriptionName) {
		addAdvancementTitle(key, titleName);
		addAdvancementDescription(key, descriptionName);
	}

	private void addAdvancementTitle(String title, String name) {
		add("advancements.%s.%s.title".formatted(SC_ID, title), name);
	}

	private void addAdvancementDescription(String description, String name) {
		add("advancements.%s.%s.description".formatted(SC_ID, description), name);
	}

	private void add(Component key, String name) {
		add(key.getString(), name);
	}

	public void addItems(List<DeferredItem<Item>> item, String name) {
		for (int i = 0, blocksSize = item.size(); i < blocksSize; i++) {
			add(item.get(i).asItem(), GRADE[i] + name);
		}
	}

	public void addConfig(String configKey, String translationDescribe, String commentDescribe) {
		add(translationKey(configKey), translationDescribe);
		add(commentKey(configKey), commentDescribe);
	}

	public static String translationKey(String string) {
		return SC_ID + ".configgui." + string;
	}

	public static String commentKey(String string) {
		return SC_ID + ".configgui." + string + ".tooltip";
	}

	public void addConfig(String configKey, String translationDescribe) {
		add(translationKey(configKey), translationDescribe);
	}

	public <T> void addAttribute(Supplier<DataComponentType<T>> dataComponentType, String name) {
		add(dataComponentType.get().toString(), name);
	}

	public void addAttribute(Holder<Attribute> attributeHolder, String name) {
		add(attributeHolder.value().getDescriptionId(), name);
	}

	public void addDeathMessage(ResourceKey<DamageType> damageType, String name) {
		add("death.attack." + damageType.location().getPath(), name);
	}
	//endregion
}
