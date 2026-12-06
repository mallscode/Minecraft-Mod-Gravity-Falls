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

    public static void registerModItems() {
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
    }
}