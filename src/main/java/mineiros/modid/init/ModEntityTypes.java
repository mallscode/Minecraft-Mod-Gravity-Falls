package mineiros.modid.init;

import mineiros.modid.MineirosQueCraftam;
import mineiros.modid.entity.BillCypher;
import mineiros.modid.entity.HipsterSonhador;
import mineiros.modid.entity.OlhoVoadorEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntityTypes {

    public static final EntityType<HipsterSonhador> HIPSTER_SONHADOR = register("hipster_sonhador", EntityType.Builder.<HipsterSonhador>of(HipsterSonhador::new, MobCategory.MONSTER).sized(0.6f, 2.0f)
    );

    public static final EntityType<BillCypher> BILL_CYPHER = register("bill-cypher", EntityType.Builder.<BillCypher>of(BillCypher::new, MobCategory.MONSTER).sized(0.6f, 2.0f)
    );

    public static final EntityType<OlhoVoadorEntity> OLHO_VOADOR = register("olho-voador", EntityType.Builder.<OlhoVoadorEntity>of(OlhoVoadorEntity::new, MobCategory.MONSTER).sized(0.6f, 2.0f)
    );

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(
                Registries.ENTITY_TYPE,
                Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, name)
        );
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void registerModEntityTypes() {
        // Garante o carregamento da constante estática
        EntityType<?> type = HIPSTER_SONHADOR;
    }

    public static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(HIPSTER_SONHADOR, HipsterSonhador.createHipsterSonhadorAttributes());
        FabricDefaultAttributeRegistry.register(BILL_CYPHER, BillCypher.createBillCypherAttributes());
        FabricDefaultAttributeRegistry.register(OLHO_VOADOR, OlhoVoadorEntity.createOlhoVoadorAttributes());
    }


}