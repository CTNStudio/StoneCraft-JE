package ctn.stonecraft.datagen.recipe;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static ctn.stonecraft.StoneCraft.SC_ID;
import static ctn.stonecraft.datagen.recipe.RecipeProvider.getItemName;
import static ctn.stonecraft.datagen.recipe.RecipeTool.getIngredient;

/** @author 尽 */
public class ShapedBuilder {
	protected final List<String>               rows             = Lists.newArrayList();
	protected final Map<Character, Ingredient> key              = Maps.newLinkedHashMap();
	protected final Map<String, Criterion<?>>  criteria         = new LinkedHashMap<>();
	@NotNull
	protected       ResourceLocation           recipesId;
	protected       RecipeCategory             category         = RecipeCategory.MISC;
	protected       ItemStack                  resultStack;
	@Nullable
	protected       String                     group;
	protected       boolean                    showNotification = true;

	public ShapedBuilder(ResourceLocation recipesId, RecipeCategory category, ItemLike result) {
		this(recipesId, category);
		this.resultStack = new ItemStack(result);
	}

	public ShapedBuilder(ResourceLocation recipesId, RecipeCategory category) {
		this.recipesId = recipesId;
		this.category  = category;
	}

	public ShapedBuilder(ResourceLocation recipesId, RecipeCategory category,
			ItemLike result, int count) {
		this(recipesId, category, new ItemStack(result, count));
	}

	public ShapedBuilder(ResourceLocation recipesId, RecipeCategory category,
			ItemStack resultStack) {
		this(recipesId, category);
		this.resultStack = resultStack;
	}

	public ShapedBuilder(ResourceLocation recipesId, ItemLike result) {
		this(recipesId, new ItemStack(result));
	}

	public ShapedBuilder(ResourceLocation recipesId, ItemStack resultStack) {
		this(recipesId);
		this.resultStack = resultStack;
	}

	public ShapedBuilder(ResourceLocation recipesId) {
		this.recipesId = recipesId;
	}

	public ShapedBuilder(ResourceLocation recipesId, ItemLike result, int count) {
		this(recipesId, new ItemStack(result, count));
	}

	public static ShapedBuilder shaped(ResourceLocation recipesId, RecipeCategory category) {
		return new ShapedBuilder(recipesId, category);
	}

	public static ShapedBuilder shaped(ResourceLocation recipesId, RecipeCategory category,
			ItemLike result, int count) {
		return new ShapedBuilder(recipesId, category, result, count);
	}

	public static ShapedBuilder shaped(ResourceLocation recipesId, RecipeCategory category,
			ItemStack resultStack) {
		return new ShapedBuilder(recipesId, category, resultStack);
	}

	public static ShapedBuilder shaped(ResourceLocation recipesId) {
		return new ShapedBuilder(recipesId);
	}

	public static ShapedBuilder shaped(ResourceLocation recipesId, ItemLike result) {
		return new ShapedBuilder(recipesId, result);
	}

	public static ShapedBuilder shaped(ResourceLocation recipesId, ItemLike result, int count) {
		return new ShapedBuilder(recipesId, result, count);
	}

	public static ShapedBuilder shaped(ResourceLocation recipesId, ItemStack resultStack) {
		return new ShapedBuilder(recipesId, resultStack);
	}

	public static void basicBuilder(RecipeOutput output, ItemLike result, RecipeCategory category,
			Function<ShapedBuilder, ShapedBuilder> additional) {
		basicBuilder(output, result, category, null, additional);
	}

	public static void basicBuilder(RecipeOutput output, ItemLike result, RecipeCategory category, String group,
			Function<ShapedBuilder, ShapedBuilder> additional) {
		var builder = ShapedBuilder.shaped(getLocation(getItemName(result)),
				category, result);
		additional.apply(builder)
				.basicUnlockedBy()
				.group(group)
				.save(output);
	}

	public static ShapedBuilder shaped(ResourceLocation recipesId, RecipeCategory category, ItemLike result) {
		return new ShapedBuilder(recipesId, category, result);
	}

	private static ResourceLocation getLocation(String name) {
		return ResourceLocation.fromNamespaceAndPath(SC_ID, name);
	}

	public void save(RecipeOutput recipeOutput) {
		builder().save(recipeOutput, recipesId);
	}

	public ShapedBuilder group(String groupName) {
		group = groupName;
		return this;
	}

	@SuppressWarnings("DuplicatedCode")
	public ShapedBuilder basicUnlockedBy() {
		this.unlockedBy(resultStack.getDescriptionId(), RecipeProvider.has(resultStack.getItem()));
		for (Map.Entry<Character, Ingredient> entry : key.entrySet()) {
			Ingredient ingredient = entry.getValue();

			Ingredient.Value[] ingredientTag = ingredient.getValues();

			for (Ingredient.Value value : ingredientTag) {
				if (value instanceof Ingredient.TagValue(TagKey<Item> tag)) {
					Criterion<InventoryChangeTrigger.TriggerInstance> has = RecipeProvider.has(tag);
					unlockedBy(tag.location().toString(), has);
					continue;
				}
				if (value instanceof Ingredient.ItemValue(ItemStack stack)) {
					String stackName = stack.getDescriptionId();
					Item item = stack.getItem();
					Criterion<InventoryChangeTrigger.TriggerInstance> has = RecipeProvider.has(item);
					this.unlockedBy(stackName, has);
				}
			}
		}
		return this;
	}

	public ShapedRecipeBuilder builder() {
		ShapedRecipeBuilder builder = ShapedRecipeBuilder.shaped(category, resultStack);
		for (String row : rows) {
			builder.pattern(row);
		}
		key.forEach(builder::define);
		criteria.forEach(builder::unlockedBy);
		builder.showNotification(showNotification);
		builder.group(group);
		return builder;
	}

	public ShapedBuilder unlockedBy(String name, Criterion<?> criterion) {
		this.criteria.put(name, criterion);
		return this;
	}

	public ShapedBuilder clearCriteria() {
		this.criteria.clear();
		return this;
	}

	public ShapedBuilder closeShowNotification() {
		showNotification = false;
		return this;
	}

	public ShapedBuilder category(RecipeCategory category) {
		this.category = category;
		return this;
	}

	public ShapedBuilder result(ItemLike item) {
		resultStack = new ItemStack(item);
		return this;
	}

	public ShapedBuilder result(ItemLike item, int count) {
		resultStack = new ItemStack(item, count);
		return this;
	}

	public ShapedBuilder result(ItemStack itemStack) {
		resultStack = itemStack;
		return this;
	}

	public ShapedBuilder resultCount(int count) {
		resultStack.setCount(count);
		return this;
	}

	public ShapedBuilder define(Character symbol, TagKey<Item> tag) {
		return this.define(symbol, getIngredient(tag));
	}

	public ShapedBuilder define(Character symbol, Ingredient ingredient) {
		if (this.key.containsKey(symbol)) {
			throw new IllegalArgumentException("Symbol '" + symbol + "' is already defined!");
		} else if (symbol == ' ') {
			throw new IllegalArgumentException("Symbol ' ' (whitespace) is reserved and cannot be defined");
		} else {
			this.key.put(symbol, ingredient);
			return this;
		}
	}

	public ShapedBuilder define(Character symbol, ItemLike item) {
		return this.define(symbol, getIngredient(item));
	}

	public ShapedBuilder clearDefine() {
		this.key.clear();
		return this;
	}

	public ShapedBuilder pattern(String pattern) {
		if (!this.rows.isEmpty() && pattern.length() != this.rows.getFirst().length()) {
			throw new IllegalArgumentException("Pattern must be the same width on every line!");
		} else {
			this.rows.add(pattern);
			return this;
		}
	}

	public ShapedBuilder removePattern(int index) {
		if (index < 0 || index >= this.rows.size()) {
			throw new IllegalArgumentException("Pattern index out of bounds!");
		}
		this.rows.remove(index);
		return this;
	}

	public ShapedBuilder clearPattern() {
		this.rows.clear();
		return this;
	}

	public @NotNull ResourceLocation getRecipesId() {
		return recipesId;
	}

	public ShapedBuilder setRecipesId(@NotNull ResourceLocation recipesId) {
		this.recipesId = recipesId;
		return this;
	}
}