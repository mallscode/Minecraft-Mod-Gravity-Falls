package mineiros.modid.init;

import mineiros.modid.MineirosQueCraftam;
import mineiros.modid.blocks.Barreira;
import mineiros.modid.blocks.Cadeado;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlock {

    public static Block BARREIRA;
    public static Block CADEADO;

    public static void registerModBlocks() {
        // --- 1. REGISTO DA BARREIRA ---
        Identifier idBarreira = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "barreira");
        ResourceKey<Block> keyBlockBarreira = ResourceKey.create(Registries.BLOCK, idBarreira);
        ResourceKey<Item> keyItemBarreira = ResourceKey.create(Registries.ITEM, idBarreira);

        BARREIRA = Registry.register(
                BuiltInRegistries.BLOCK,
                idBarreira,
                new Barreira(BlockBehaviour.Properties.of()
                        .setId(keyBlockBarreira)
                        .destroyTime(-1.0F)
                        .explosionResistance(3600000.0F)
                        .sound(SoundType.WOOD)
                        .noOcclusion())
        );

        Registry.register(
                BuiltInRegistries.ITEM,
                idBarreira,
                new BlockItem(BARREIRA, new Item.Properties().setId(keyItemBarreira))
        );

        // --- 2. REGISTO DO CADEADO ---
        Identifier idCadeado = Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "cadeado");
        ResourceKey<Block> keyBlockCadeado = ResourceKey.create(Registries.BLOCK, idCadeado);
        ResourceKey<Item> keyItemCadeado = ResourceKey.create(Registries.ITEM, idCadeado);

        CADEADO = Registry.register(
                BuiltInRegistries.BLOCK,
                idCadeado,
                new Cadeado(BlockBehaviour.Properties.of()
                        .setId(keyBlockCadeado)
                        .destroyTime(-1.0F)
                        .explosionResistance(3600000.0F)
                        .sound(SoundType.CHAIN)
                        .noOcclusion())
        );

        Registry.register(
                BuiltInRegistries.ITEM,
                idCadeado,
                new BlockItem(CADEADO, new Item.Properties().setId(keyItemCadeado))
        );
    }
}