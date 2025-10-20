package net.jolene.tikiland.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.jolene.tikiland.JolenesTikiLand;
import net.jolene.tikiland.block.ModBlocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
        public static final ItemGroup TIKI_LAND_ITEM_GROUP = Registry.register(Registries.ITEM_GROUP,
                Identifier.of(JolenesTikiLand.MOD_ID, "jolenes_tiki_land"),
                FabricItemGroup.builder().icon(() -> new ItemStack(ModBlocks.TIKI_IDOL))
                        .displayName(Text.translatable("itemgroup.tikiland.name"))
                        .entries((displayContext, entries) -> {

                            entries.add(ModBlocks.TIKI_IDOL);

                        }).build());


    public static void registerItemGroups() {
        JolenesTikiLand.LOGGER.info("Registering Item Group for " + JolenesTikiLand.MOD_ID);
    }
}
