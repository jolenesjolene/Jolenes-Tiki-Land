package net.jolene.tikiland.block;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.jolene.tikiland.JolenesTikiLand;
import net.jolene.tikiland.block.custom.TikiIdolBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModBlocks {

    public static final Block TIKI_IDOL = registerBlockWithItem("tiki_idol",
            settings -> new TikiIdolBlock(
                    settings
                            .strength(0.1f)
                            .sounds(BlockSoundGroup.LANTERN)
                            .nonOpaque()
            ) {
                @Override
                protected MapCodec<? extends HorizontalFacingBlock> getCodec() {
                    return null;
                }
            });




    private static Block registerBlockWithItem(String name, Function<AbstractBlock.Settings, Block> blockFactory) {
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(JolenesTikiLand.MOD_ID, name));
        AbstractBlock.Settings settings = AbstractBlock.Settings.create().registryKey(blockKey);

        Block block = blockFactory.apply(settings);
        Registry.register(Registries.BLOCK, blockKey, block);

        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(JolenesTikiLand.MOD_ID, name));
        BlockItem item = new BlockItem(block, new Item.Settings().registryKey(itemKey));
        Registry.register(Registries.ITEM, itemKey, item);

        return block;
    }

    public static void registerModBlocks() {
        JolenesTikiLand.LOGGER.info("Registering Blocks for " + JolenesTikiLand.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.add(ModBlocks.TIKI_IDOL);
        });
    }
}
