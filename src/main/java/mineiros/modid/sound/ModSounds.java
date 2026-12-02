package mineiros.modid.sound;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {
    public static final Identifier MUSICA_HIPSTER_ID = Identifier.fromNamespaceAndPath("mineiros-que-craftam", "musica_hipster");
    public static final SoundEvent MUSICA_HIPSTER = SoundEvent.createVariableRangeEvent(MUSICA_HIPSTER_ID);

    public static void registerSounds() {
        Registry.register(BuiltInRegistries.SOUND_EVENT, MUSICA_HIPSTER_ID, MUSICA_HIPSTER);
    }
}