package net.jolene.tikiland;

import net.fabricmc.api.ModInitializer;

import net.jolene.tikiland.block.ModBlocks;
import net.jolene.tikiland.item.ModItemGroups;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JolenesTikiLand implements ModInitializer {
	public static final String MOD_ID = "tikiland";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();
		ModBlocks.registerModBlocks();
		LOGGER.info("You can relax all day, like a Tiki can!");
	}
}