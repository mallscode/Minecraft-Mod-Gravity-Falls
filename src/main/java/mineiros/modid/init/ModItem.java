package mineiros.modid.init;

import mineiros.modid.MineirosQueCraftam;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class ModItem {

    public static Item FACA;
    public static Item GLOCK;
    public static Item MUNICAO; // 1. Variável da munição declarada
    public static Item CRUCIFIXO;

    public static void registerModItems() {
        // --- 1. FACA ---
        Identifier idFaca = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "faca");
        ResourceKey<Item> keyItemFaca = ResourceKey.create(Registries.ITEM, idFaca);

        ItemAttributeModifiers atributosFaca = ItemAttributeModifiers.builder()
                .add(
                        Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(
                                Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "faca_dano"),
                                4.0,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.MAINHAND
                )
                .add(
                        Attributes.ATTACK_SPEED,
                        new AttributeModifier(
                                Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "faca_velocidade"),
                                -2.0,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.MAINHAND
                )
                .build();

        FACA = Registry.register(
                BuiltInRegistries.ITEM,
                idFaca,
                new Item(new Item.Properties()
                        .setId(keyItemFaca)
                        .durability(250)
                        .attributes(atributosFaca))
        );

        // --- 2. GLOCK ---
        Identifier idGlock = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "glock");
        ResourceKey<Item> keyItemGlock = ResourceKey.create(Registries.ITEM, idGlock);

        GLOCK = Registry.register(
                BuiltInRegistries.ITEM,
                idGlock,
                new GlockItem(new Item.Properties()
                        .setId(keyItemGlock)
                        .durability(500))
        );

        // --- 3. MUNIÇÃO ---
        Identifier idMunicao = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "municao");
        ResourceKey<Item> keyItemMunicao = ResourceKey.create(Registries.ITEM, idMunicao);

        MUNICAO = Registry.register(
                BuiltInRegistries.ITEM,
                idMunicao,
                new Item(new Item.Properties().setId(keyItemMunicao))
        );

        // --- 4. CRUCIFIXO ---
        Identifier idCrucifixo = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "crucifixo");
        ResourceKey<Item> keyItemCrucifixo = ResourceKey.create(Registries.ITEM, idCrucifixo);

        CRUCIFIXO = Registry.register(
                BuiltInRegistries.ITEM,
                idCrucifixo,
                new CrucifixoItem(new Item.Properties()
                        .setId(keyItemCrucifixo)
                        .durability(CrucifixoItem.TEMPO_MAXIMO_SEGUNDOS))
        );
    }
}