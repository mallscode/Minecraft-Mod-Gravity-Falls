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
    public static Item MUNICAO;
    public static Item PINHEIRO;
    public static Item ESTRELA;
    public static Item CRUZ;
    public static Item PEIXE;
    public static Item FACA_FODA;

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


        Identifier idFacaFoda = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "facafoda");
        ResourceKey<Item> keyItemFacaFoda = ResourceKey.create(Registries.ITEM, idFacaFoda);

        ItemAttributeModifiers atributosFacaFoda = ItemAttributeModifiers.builder()
                .add(
                        Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(
                                Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "faca_foda_dano"),
                                13.0,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.MAINHAND
                )
                .add(
                        Attributes.ATTACK_SPEED,
                        new AttributeModifier(
                                Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "faca_foda_velocidade"),
                                -2.0,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.MAINHAND
                )
                .add(
                        Attributes.ATTACK_KNOCKBACK,
                        new AttributeModifier(
                                Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "faca_foda_knockback"),
                                3,
                                AttributeModifier.Operation.ADD_VALUE
                        ),
                        EquipmentSlotGroup.MAINHAND
                )
                .build();

        FACA_FODA = Registry.register(
                BuiltInRegistries.ITEM,
                idFacaFoda,
                new Item(new Item.Properties()
                        .setId(keyItemFacaFoda)
                        .durability(250)
                        .attributes(atributosFacaFoda))
        );


        // --- 2. GLOCK ---
        Identifier idGlock = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "glock");
        ResourceKey<Item> keyItemGlock = ResourceKey.create(Registries.ITEM, idGlock);

        GLOCK = Registry.register(
                BuiltInRegistries.ITEM,
                idGlock,
                new GlockItem(new Item.Properties()
                        .setId(keyItemGlock)
                        .durability(200))
        );

        // --- 3. MUNIÇÃO ---
        Identifier idMunicao = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "municao");
        ResourceKey<Item> keyItemMunicao = ResourceKey.create(Registries.ITEM, idMunicao);

        MUNICAO = Registry.register(
                BuiltInRegistries.ITEM,
                idMunicao,
                new Item(new Item.Properties()
                        .setId(keyItemMunicao))
        );

        // --- 4. PINHEIRO ---
        Identifier idPinheiro = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "pinheiro");
        ResourceKey<Item> keyItemPinheiro = ResourceKey.create(Registries.ITEM, idPinheiro);

        PINHEIRO = Registry.register(
                BuiltInRegistries.ITEM,
                idPinheiro,
                new Item(new Item.Properties()
                        .setId(keyItemPinheiro))
        );

        // --- 5. ESTRELA ---
        Identifier idEstrela = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "estrela");
        ResourceKey<Item> keyItemEstrela = ResourceKey.create(Registries.ITEM, idEstrela);

        ESTRELA = Registry.register(
                BuiltInRegistries.ITEM,
                idEstrela,
                new Item(new Item.Properties()
                        .setId(keyItemEstrela))
        );

        // --- 6. CRUZ ---
        Identifier idCruz = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "cruz");
        ResourceKey<Item> keyItemCruz = ResourceKey.create(Registries.ITEM, idCruz);

        CRUZ = Registry.register(
                BuiltInRegistries.ITEM,
                idCruz,
                new Item(new Item.Properties()
                        .setId(keyItemCruz))
        );

        // --- 7. PEIXE ---
        Identifier idPeixe = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "peixe");
        ResourceKey<Item> keyItemPeixe = ResourceKey.create(Registries.ITEM, idPeixe);

        PEIXE = Registry.register(
                BuiltInRegistries.ITEM,
                idPeixe,
                new Item(new Item.Properties()
                        .setId(keyItemPeixe))
        );
    }
}