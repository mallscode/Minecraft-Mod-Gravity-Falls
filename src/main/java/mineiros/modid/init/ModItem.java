
package mineiros.modid.init;

import mineiros.modid.MineirosQueCraftam;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItem {

    private static final Identifier GLOCK_ID =
            Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "glock");

    private static final ResourceKey<Item> GLOCK_KEY =
            ResourceKey.create(Registries.ITEM, GLOCK_ID);

    public static final Item GLOCK = Registry.register(
            BuiltInRegistries.ITEM,
            GLOCK_KEY,
            new Item(new Item.Properties().setId(GLOCK_KEY))
    );

    public static void registerModItems() {
    }
}