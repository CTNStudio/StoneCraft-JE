package ctn.stonecraft.datagen.recipe;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Map;

/** @author 尽 */
public class ShapelessBuilder {
	protected final List<Ingredient>          ingredients = Lists.newArrayList();
	protected final Map<String, Criterion<?>> criteria    = Maps.newLinkedHashMap();
	protected final ResourceLocation          recipesId;
	protected       RecipeCategory            category    = RecipeCategory.MISC;
	protected       ItemStack                 resultStack;
	@Nullable
	protected       String                    group;

	public ShapelessBuilder(ResourceLocation recipesId, RecipeCategory category, ItemLike result) {
		this(recipesId, category);
		this.resultStack = new ItemStack(result);
	}

	public ShapelessBuilder(ResourceLocation recipesId, RecipeCategory category) {
		this.recipesId = recipesId;
		this.category  = category;
	}

	public ShapelessBuilder(ResourceLocation recipesId, RecipeCategory category,
			ItemLike result, int count) {
		this(recipesId, category, new ItemStack(result, count));
	}

	public ShapelessBuilder(ResourceLocation recipesId, RecipeCategory category,
			ItemStack resultStack) {
		this(recipesId, category);
		this.resultStack = resultStack;
	}

	public ShapelessBuilder(ResourceLocation recipesId, ItemLike result) {
		this(recipesId, new ItemStack(result));
	}

	public ShapelessBuilder(ResourceLocation recipesId, ItemStack resultStack) {
		this(recipesId);
		this.resultStack = resultStack;
	}

	public ShapelessBuilder(ResourceLocation recipesId) {
		this.recipesId = recipesId;
	}

	public ShapelessBuilder(ResourceLocation recipesId, ItemLike result, int count) {
		this(recipesId, new ItemStack(result, count));
	}

	public static ShapelessBuilder shaped(ResourceLocation recipesId, RecipeCategory category, ItemLike result) {
		return new ShapelessBuilder(recipesId, category, result);
	}

	public static ShapelessBuilder shaped(ResourceLocation recipesId, RecipeCategory category) {
		return new ShapelessBuilder(recipesId, category);
	}

	public static ShapelessBuilder shaped(ResourceLocation recipesId, RecipeCategory category,
			ItemLike result, int count) {
		return new ShapelessBuilder(recipesId, category, result, count);
	}

	public static ShapelessBuilder shaped(ResourceLocation recipesId, RecipeCategory category,
			ItemStack resultStack) {
		return new ShapelessBuilder(recipesId, category, resultStack);
	}

	public static ShapelessBuilder shaped(ResourceLocation recipesId) {
		return new ShapelessBuilder(recipesId);
	}

	public static ShapelessBuilder shaped(ResourceLocation recipesId, ItemLike result) {
		return new ShapelessBuilder(recipesId, result);
	}

	public static ShapelessBuilder shaped(ResourceLocation recipesId, ItemLike result, int count) {
		return new ShapelessBuilder(recipesId, result, count);
	}

	public static ShapelessBuilder shaped(ResourceLocation recipesId, ItemStack resultStack) {
		return new ShapelessBuilder(recipesId, resultStack);
	}

	@SuppressWarnings("DuplicatedCode")
	public ShapelessBuilder basicUnlockedBy() {
		this.unlockedBy(resultStack.getDescriptionId(), RecipeProvider.has(resultStack.getItem()));
		for (Ingredient ingredient : ingredients) {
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

	public ShapelessBuilder unlockedBy(String name, Criterion<?> criterion) {
		this.criteria.put(name, criterion);
		return this;
	}

	private Item getItemFromIngredient(Ingredient ingredient) {
		ItemStack[] stacks = ingredient.getItems();
		if (stacks.length > 0) {
			return stacks[0].getItem();
		}
		return null;
	}

	public ShapelessBuilder clearCriteria() {
		this.criteria.clear();
		return this;
	}

	public ShapelessBuilder category(RecipeCategory category) {
		this.category = category;
		return this;
	}

	public ShapelessBuilder group(String groupName) {
		group = groupName;
		return this;
	}

	public ShapelessBuilder result(ItemLike item) {
		resultStack = new ItemStack(item);
		return this;
	}

	public ShapelessBuilder result(ItemLike item, int count) {
		resultStack = new ItemStack(item, count);
		return this;
	}

	public ShapelessBuilder result(ItemStack itemStack) {
		resultStack = itemStack;
		return this;
	}

	public ShapelessBuilder resultCount(int count) {
		resultStack.setCount(count);
		return this;
	}

	public ShapelessBuilder requires(ItemLike item) {
		return this.requires(Ingredient.of(item));
	}

	public ShapelessBuilder requires(Ingredient ingredient) {
		return this.requires(ingredient, 1);
	}

	public ShapelessBuilder requires(Ingredient ingredient, int quantity) {
		for (int i = 0; i < quantity; i++) {
			this.ingredients.add(ingredient);
		}
		return this;
	}

	public ShapelessBuilder requires(ItemLike item, int quantity) {
		for (int i = 0; i < quantity; i++) {
			this.requires(Ingredient.of(item));
		}
		return this;
	}

	public ShapelessBuilder clearIngredients() {
		this.ingredients.clear();
		return this;
	}

	public void save(RecipeOutput recipeOutput) {
		builder().save(recipeOutput, recipesId);
	}

	public ShapelessRecipeBuilder builder() {
		ShapelessRecipeBuilder builder = ShapelessRecipeBuilder.shapeless(category, resultStack);
		for (Ingredient ingredient : ingredients) {
			builder.requires(ingredient);
		}
		criteria.forEach(builder::unlockedBy);
		builder.group(group);
		return builder;
	}
}
