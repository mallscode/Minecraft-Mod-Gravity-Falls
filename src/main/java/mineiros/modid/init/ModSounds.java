package mineiros.modid.init;

import mineiros.modid.MineirosQueCraftam;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {

    public static SoundEvent BILL_CYPHER_LAUGH1;
    public static SoundEvent BILL_CYPHER_OST1;

    public static void registerSounds() {
        BILL_CYPHER_LAUGH1 = register("bill_cypher_laugh1");
        BILL_CYPHER_OST1 = register("bill_cypher_ost1");
    }

    private static SoundEvent register(String nome) {
        Identifier id = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, nome);
        return Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                id,
                SoundEvent.createVariableRangeEvent(id)
        );
    }
}