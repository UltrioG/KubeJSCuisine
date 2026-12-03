package sex.ultrio.kubejscuisine;

import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.script.BindingRegistry;
import dev.xkmc.cuisinedelight.content.logic.IngredientConfig;

public class KubeJSCuisinePlugin implements KubeJSPlugin {
	public void init() {
		KubeJSCuisine.LOGGER.info("Okay gang we balling fr fr KubeJSCuisinePlugin is initializing");
	}

	public void registerBindings(BindingRegistry bindings) {
		bindings.add("CulinaryIngredient", IngredientConfig.IngredientEntry.class);
	}
}
