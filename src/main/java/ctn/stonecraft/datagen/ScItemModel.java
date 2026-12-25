package ctn.stonecraft.datagen;

import ctn.stonecraft.StoneCraft;
import ctn.stonecraft.datagen.tool.TextureMapBuilder;
import ctn.stonecraft.events.client.ItemPropertyEvents;
import ctn.stonecraft.init.ScItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

import java.util.*;

import static ctn.stonecraft.StoneCraft.SC_ID;
import static ctn.stonecraft.events.client.ItemPropertyEvents.PULL;
import static ctn.stonecraft.events.client.ItemPropertyEvents.PULLING;
import static net.minecraft.resources.ResourceLocation.*;

public class ScItemModel extends ItemModelProvider {
	public ScItemModel(PackOutput output, ExistingFileHelper existingFileHelper) {
		super(output, SC_ID, existingFileHelper);
	}

	@Override
	protected void registerModels() {
		basicItem(ScItems.COMPRESSED_STONE_HAMMER_LV0.get());
		basicItem(ScItems.COMPRESSED_STONE_HAMMER_LV1.get());
		basicItem(ScItems.COMPRESSED_STONE_HAMMER_LV2.get());
		basicItem(ScItems.COMPRESSED_STONE_HAMMER_LV3.get());
		basicItem(ScItems.COMPRESSED_STONE_HAMMER_LV4.get());
		basicItem(ScItems.COMPRESSED_STONE_HAMMER_LV5.get());
		handheldItem(ScItems.COMPRESSED_STONE_SWORD_LV1.get());
		handheldItem(ScItems.COMPRESSED_STONE_SWORD_LV2.get());
		handheldItem(ScItems.COMPRESSED_STONE_SWORD_LV3.get());
		handheldItem(ScItems.COMPRESSED_STONE_SWORD_LV4.get());
		handheldItem(ScItems.COMPRESSED_STONE_SWORD_LV5.get());
		handheldItem(ScItems.COMPRESSED_STONE_AXE_LV1.get());
		handheldItem(ScItems.COMPRESSED_STONE_AXE_LV2.get());
		handheldItem(ScItems.COMPRESSED_STONE_AXE_LV3.get());
		handheldItem(ScItems.COMPRESSED_STONE_AXE_LV4.get());
		handheldItem(ScItems.COMPRESSED_STONE_AXE_LV5.get());
		handheldItem(ScItems.COMPRESSED_STONE_PICKAXE_LV1.get());
		handheldItem(ScItems.COMPRESSED_STONE_PICKAXE_LV2.get());
		handheldItem(ScItems.COMPRESSED_STONE_PICKAXE_LV3.get());
		handheldItem(ScItems.COMPRESSED_STONE_PICKAXE_LV4.get());
		handheldItem(ScItems.COMPRESSED_STONE_PICKAXE_LV5.get());
		handheldItem(ScItems.COMPRESSED_STONE_SHOVEL_LV1.get());
		handheldItem(ScItems.COMPRESSED_STONE_SHOVEL_LV2.get());
		handheldItem(ScItems.COMPRESSED_STONE_SHOVEL_LV3.get());
		handheldItem(ScItems.COMPRESSED_STONE_SHOVEL_LV4.get());
		handheldItem(ScItems.COMPRESSED_STONE_SHOVEL_LV5.get());
		handheldItem(ScItems.COMPRESSED_STONE_HOE_LV1.get());
		handheldItem(ScItems.COMPRESSED_STONE_HOE_LV2.get());
		handheldItem(ScItems.COMPRESSED_STONE_HOE_LV3.get());
		handheldItem(ScItems.COMPRESSED_STONE_HOE_LV4.get());
		handheldItem(ScItems.COMPRESSED_STONE_HOE_LV5.get());
		handheldItem(ScItems.VERSATILE_STONE_TOOL.get());
		handheldItem(ScItems.VERSATILE_COMPRESSED_STONE_TOOL_LV1.get());
		handheldItem(ScItems.VERSATILE_COMPRESSED_STONE_TOOL_LV2.get());
		handheldItem(ScItems.VERSATILE_COMPRESSED_STONE_TOOL_LV3.get());
		handheldItem(ScItems.VERSATILE_COMPRESSED_STONE_TOOL_LV4.get());
		handheldItem(ScItems.VERSATILE_COMPRESSED_STONE_TOOL_LV5.get());
		handheldItem(ScItems.STONICKERS.get());
		handheldItem(ScItems.COMPRESSED_STONICKERS_LV1.get());
		handheldItem(ScItems.COMPRESSED_STONICKERS_LV2.get());
		handheldItem(ScItems.COMPRESSED_STONICKERS_LV3.get());
		handheldItem(ScItems.COMPRESSED_STONICKERS_LV4.get());
		handheldItem(ScItems.COMPRESSED_STONICKERS_LV5.get());
		basicItem(ScItems.STONE_NUGGET.get());
		basicItem(ScItems.STONE_COIN.get());
		basicItem(ScItems.STONE_APPLE.get());
		basicItem(ScItems.STONE_BREAD.get());
		basicItem(ScItems.STONE_CARROT.get());
		basicItem(ScItems.STONE_KELP.get());
		basicItem(ScItems.STONE_MELON_SLICE.get());
		basicItem(ScItems.STONE_POTATO.get());
		basicItem(ScItems.STONE_HODGEPODGE.get());
		basicItem(ScItems.STONE_HELMET.get());
		basicItem(ScItems.STONE_CHESTPLATE.get());
		basicItem(ScItems.STONE_LEGGINGS.get());
		basicItem(ScItems.STONE_BOOTS.get());
		basicItem(ScItems.STONE_COOKED_COD.get());
		basicItem(ScItems.STONE_COOKIE.get());
		basicItem(ScItems.STONE_GLOW_BERRIES.get());
		basicItem(ScItems.STONE_COOKED_BEEF.get());
		basicItem(ScItems.STONE_SWEET_BERRIES.get());
		basicItem(ScItems.COMPRESSED_STONE_HELMET_LV1.get());
		basicItem(ScItems.COMPRESSED_STONE_CHESTPLATE_LV1.get());
		basicItem(ScItems.COMPRESSED_STONE_LEGGINGS_LV1.get());
		basicItem(ScItems.COMPRESSED_STONE_BOOTS_LV1.get());
		basicItem(ScItems.COMPRESSED_STONE_HELMET_LV2.get());
		basicItem(ScItems.COMPRESSED_STONE_CHESTPLATE_LV2.get());
		basicItem(ScItems.COMPRESSED_STONE_LEGGINGS_LV2.get());
		basicItem(ScItems.COMPRESSED_STONE_BOOTS_LV2.get());
		basicItem(ScItems.COMPRESSED_STONE_HELMET_LV3.get());
		basicItem(ScItems.COMPRESSED_STONE_CHESTPLATE_LV3.get());
		basicItem(ScItems.COMPRESSED_STONE_LEGGINGS_LV3.get());
		basicItem(ScItems.COMPRESSED_STONE_BOOTS_LV3.get());
		basicItem(ScItems.COMPRESSED_STONE_HELMET_LV4.get());
		basicItem(ScItems.COMPRESSED_STONE_CHESTPLATE_LV4.get());
		basicItem(ScItems.COMPRESSED_STONE_LEGGINGS_LV4.get());
		basicItem(ScItems.COMPRESSED_STONE_BOOTS_LV4.get());
		basicItem(ScItems.COMPRESSED_STONE_HELMET_LV5.get());
		basicItem(ScItems.COMPRESSED_STONE_CHESTPLATE_LV5.get());
		basicItem(ScItems.COMPRESSED_STONE_LEGGINGS_LV5.get());
		basicItem(ScItems.COMPRESSED_STONE_BOOTS_LV5.get());
		basicItem(ScItems.STONE_BALL.get());
		basicItem(ScItems.STONE_ARROW.get());
		compressedStoneChests();

		{
			Map<Float, String> builder = new TextureMapBuilder().sharingWithoutHeadAndTail("_", 3)
					.head("")
					.tail("_" + 4)
					.builder();
			createModelFile(ScItems.STONE_COIN, builder, ItemPropertyEvents.STACKING);
		}

		{
			List<Float> slingshot = List.of(-1f, 0.5f, 1f);
			slingshot(ScItems.WOOD_SLINGSHOT, slingshot);
			slingshot(ScItems.STONE_SLINGSHOT, slingshot);
			slingshot(ScItems.IRON_SLINGSHOT, slingshot);
			slingshot(ScItems.GOLD_SLINGSHOT, slingshot);
			slingshot(ScItems.DIAMOND_SLINGSHOT, slingshot);
			slingshot(ScItems.NETHERITE_SLINGSHOT, slingshot);
		}
	}

	private void compressedStoneChests() {
		compressedStoneChest(ScItems.COMPRESSED_STONE_CHEST_LV0.get());
		for (var chest : ScItems.COMPRESSED_STONE_CHEST) {
			compressedStoneChest(chest.get());
		}
	}

	private void compressedStoneChest(Item item) {
		ResourceLocation key = Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item));
		String path = key.getPath();
		String level = path.substring(path.lastIndexOf("_lv") + 3);
		ResourceLocation particle = "0".equals(level)
				? ResourceLocation.withDefaultNamespace("block/stone")
				: StoneCraft.path("block/compressed_stone/lv" + level);
		getBuilder(path)
				.parent(new ModelFile.UncheckedModelFile(ResourceLocation.withDefaultNamespace("builtin/entity")))
				.texture("particle", particle)
				.transforms()
				.transform(ItemDisplayContext.GUI).rotation(30, 45, 0).scale(0.625F).end()
				.transform(ItemDisplayContext.GROUND).translation(0, 3, 0).scale(0.25F).end()
				.transform(ItemDisplayContext.HEAD).rotation(0, 180, 0).end()
				.transform(ItemDisplayContext.FIXED).rotation(0, 180, 0).scale(0.5F).end()
				.transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND).rotation(75, 315, 0).translation(0, 2.5F, 0).scale(0.375F).end()
				.transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND).rotation(0, 315, 0).scale(0.4F).end()
				.end();
	}

	private void slingshot(ItemLike itemLike, List<Float> suffix) {
		var item = itemLike.asItem();
		var slingshotModelFile = new ModelFile.UncheckedModelFile(StoneCraft.path("item/slingshot"));
		var mod = basicItem(item).parent(slingshotModelFile);
		int count = 1;
		for (Float f : suffix){
			String name = "_" + count;

			var modOverride = mod.override();
			var model = createModelFile(item, name);
			modOverride.model(model);
			modOverride.predicate(PULLING, 1f);

			if (f != -1f) {
				modOverride.predicate(PULL, f);
			}

			modOverride.end();
			count++;
			getBuilder(item + name).parent(mod).texture("layer0", getItemTextureResourceLocation(item, name));
		}
	}

	public void createModelFile(ItemLike item, Map<Float, String> texture, ResourceLocation... predicates) {
		Item itemItem = item.asItem();
		ItemModelBuilder mod = basicItem(itemItem);
		ResourceLocation predicate = predicates[0];
		Iterator<Float> iteratorKey = texture.keySet().iterator();
		Float key;
		String value;
		for (int i = 0; i < texture.size(); i++) {
			key   = iteratorKey.next();
			value = texture.get(key);
			if (predicates.length > 1) {
				predicate = predicates[i];
			}
			mod.override()
					.model(createModelFile(itemItem, value)).predicate(predicate, key).end();
			if (!(value.isEmpty() || value.equals(String.valueOf(0)) || value.equals("_"))) {
				specialItem(itemItem, value);
			} else {
				basicItem(Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(itemItem)));
			}
		}
	}

	public ModelFile.UncheckedModelFile createModelFile(Item item, String name) {
		return new ModelFile.UncheckedModelFile(getItemTexture(item, name).withPrefix("item/"));
	}

	public ItemModelBuilder specialItem(Item item, String name) {
		return basicItem(getItemTexture(item, name));
	}

	private @NotNull ResourceLocation getItemTextureResourceLocation(Item item, String name) {
		ResourceLocation texture = getItemTexture(item, name);
		return ResourceLocation.fromNamespaceAndPath(texture.getNamespace(), "item/" + texture.getPath());
	}

	private @NotNull ResourceLocation getItemTexture(Item item, String name) {
		return Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)).withSuffix(name);
	}

	private ModelFile.@NotNull UncheckedModelFile getParent(String name) {
		return new ModelFile.UncheckedModelFile(ResourceLocation.withDefaultNamespace(name));
	}

	public void createModelFile(ItemLike item, Map<Float, String> texture, ModelFile parent, ResourceLocation... predicates) {
		Item itemItem = item.asItem();
		ItemModelBuilder mod = basicItem(itemItem).parent(parent);
		ResourceLocation predicate = predicates[0];
		Iterator<Float> iteratorKey = texture.keySet().iterator();
		Float key;
		String value;
		for (int i = 0; i < texture.size(); i++) {
			key   = iteratorKey.next();
			value = texture.get(key);
			if (predicates.length > 1) {
				predicate = predicates[i];
			}
			mod.override().model(createModelFile(itemItem, value)).predicate(predicate, key).end();
			specialItem(itemItem, value).parent(parent);
		}
	}

	public ItemModelBuilder createModelItem(Item item, ModelFile parent) {
		ResourceLocation resourceLocation = Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item));
		return getBuilder(item.toString())
				.parent(parent)
				.texture("layer0", fromNamespaceAndPath(resourceLocation.getNamespace(), "item/" + resourceLocation.getPath()));
	}

	public void specialItem(Item item) {
		getBuilder(item.toString()).parent(new ModelFile.UncheckedModelFile(parse("builtin/entity")));
	}

	public ItemModelBuilder basicItem(Item item, String name) {
		return basicItem(Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)), name);
	}

	public ItemModelBuilder basicItem(ResourceLocation item, String name) {
		return getBuilder(item.toString())
				.parent(customModelFile("models/item/" + name))
				.texture("layer0", fromNamespaceAndPath(item.getNamespace(), "item/" + item.getPath()));
	}

	public ModelFile customModelFile(String name) {
		return new ModelFile.UncheckedModelFile(fromNamespaceAndPath(SC_ID, name));
	}
}
