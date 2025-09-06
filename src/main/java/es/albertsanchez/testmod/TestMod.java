package es.albertsanchez.testmod;

import es.albertsanchez.testmod.block.ModBlocks;
import es.albertsanchez.testmod.item.ModItems;
import es.albertsanchez.testmod.item.ModItemsGroups;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestMod implements ModInitializer {
	public static final String MOD_ID = "testmod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItemsGroups.registerItemGroups();

		ModItems.registerModItems();
        ModBlocks.registerModBlocks();
	}
}