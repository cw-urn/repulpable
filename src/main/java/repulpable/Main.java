package repulpable;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class Main implements ModInitializer {
	public static final String MOD_ID = "repulpable";

	@Override
	public void onInitialize() {
		ModItems.initialize();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}