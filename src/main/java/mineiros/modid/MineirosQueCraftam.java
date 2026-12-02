package mineiros.modid;

import mineiros.modid.init.ModEntityTypes;
import net.fabricmc.api.ModInitializer;

public class MineirosQueCraftam implements ModInitializer {
	public static final String MOD_ID = "mineiros-que-craftam";

	@Override
	public void onInitialize() {
		ModEntityTypes.registerModEntityTypes();
		ModEntityTypes.registerAttributes();
	}
}