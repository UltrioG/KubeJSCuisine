package sex.ultrio.kubejscuisine;

import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.registry.BuilderTypeRegistry;
import dev.latvian.mods.kubejs.script.BindingRegistry;
import sex.ultrio.kubejscuisine.wrappers.IngredientCulinaryDataBuilder;

public class KubeJSCuisinePlugin implements KubeJSPlugin {
	public void init() {
		KubeJSCuisine.LOGGER.info("Okay gang we balling fr fr KubeJSCuisinePlugin is initializing");
	}

	public void registerBindings(BindingRegistry bindings) {
		bindings.add("IngredientCulinaryDataBuilder", IngredientCulinaryDataBuilder.class);
	}

	@Override
	public void registerBuilderTypes(BuilderTypeRegistry registry) {

	}
}
