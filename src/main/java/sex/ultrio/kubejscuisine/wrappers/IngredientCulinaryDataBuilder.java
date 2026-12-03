package sex.ultrio.kubejscuisine.wrappers;

import dev.latvian.mods.kubejs.typings.Info;
import dev.latvian.mods.kubejs.typings.Param;
import dev.xkmc.cuisinedelight.content.logic.FoodType;
import dev.xkmc.cuisinedelight.content.logic.IngredientConfig;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.Set;
import java.util.stream.Collectors;

@Info("Specifies nutrition, cooking times, servings, etc.")
public class IngredientCulinaryDataBuilder {
	private IngredientConfig.IngredientEntry data = new IngredientConfig.IngredientEntry();

	@Info("Err I'm not actually sure what this does")
	IngredientCulinaryDataBuilder ingredient(Ingredient ingredient) {
		this.data.ingredient = ingredient;
		return this;
	}

	@Info("Specifies the type of food this ingredient is.")
	IngredientCulinaryDataBuilder foodType(FoodType foodType) {
		this.data.type = foodType;
		return this;
	}

	@Info(
			value = "Specifies the type of food this ingredient is.",
			params = {
					@Param(
							name = "foodType",
							value = "The type of food. Allowed fields: `none`, `meat`, `veg`, `carb`, `seafood`. Case insensitive."
					)
			}
	)
	IngredientCulinaryDataBuilder foodType(String foodType) {
		this.data.type = FoodType.valueOf(foodType);
		return this;
	}

	@Info(
			value = "Specifies the interval in which this ingredient is consider cooked and not burnt.",
			params = {
					@Param(
							name = "cookedTicks",
							value = "How many ticks it takes to cook the food."
					),
					@Param(
							name = "burntTicks",
							value = "How many ticks it takes to burn the food."
					)
			}
	)
	IngredientCulinaryDataBuilder cookTime(int cookedTicks, int burntTicks) {
		this.data.min_time = cookedTicks;
		this.data.max_time = burntTicks;
		return this;
	}

	@Info("Specifies how many \"servings\" this ingredient contributes")
	IngredientCulinaryDataBuilder portionSize(int portionSize) {
		this.data.size = portionSize;
		return this;
	}

	@Info("Specifies the nutrition of this ingredient.")
	IngredientCulinaryDataBuilder nutrition(int nutrition) {
		this.data.nutrition = nutrition;
		return this;
	}

	@Info("Specifies the penalty incurred, in multiplier, by undercooking this ingredient.")
	IngredientCulinaryDataBuilder undercookingPenalty(float penalty) {
		this.data.raw_penalty = penalty;
		return this;
	}

	@Info("Specifies the penalty incurred, in multiplier, by overcooking this ingredient.")
	IngredientCulinaryDataBuilder overcookingPenalty(float penalty) {
		this.data.overcook_penalty = penalty;
		return this;
	}

	@SuppressWarnings({"unchecked", "RedundantCast"})
	IngredientCulinaryDataBuilder effect(ResourceLocation mobEffectId, int duration, int amplifier) {
		MobEffect effect = BuiltInRegistries.MOB_EFFECT.get(mobEffectId);
		if (effect == null) {
			// oh my GOD SHUT THE FUCK UP
			Set<ResourceLocation> effectIds = (Set)BuiltInRegistries.MOB_EFFECT.entrySet().stream().map((entry) -> ((ResourceKey)entry.getKey()).location()).collect(Collectors.toSet());
			throw new RuntimeException(String.format("Missing effect '%s'. Check spelling or maybe potion id was used instead of effect id. Possible ids: %s", mobEffectId, effectIds));
		}
		this.data.effects.add(new IngredientConfig.EffectEntry(Holder.direct(effect), amplifier, duration));
		return this;
	}

	public IngredientConfig.IngredientEntry build() {
		return this.data;
	}
}
