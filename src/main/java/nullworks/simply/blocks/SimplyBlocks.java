package nullworks.simply.blocks;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import nullworks.simply.blocks.items.SimplyItems;
import nullworks.simply.blocks.items.SimplyItemsBase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SimplyBlocks implements ModInitializer {
	public static final String MOD_ID = "simplyblocks";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// Initialization
		SimplyItemsBase.init();
		LOGGER.info("Loaded SimplyBlocks API!");

		// Test (Sapphire Item)
		SimplyItems items = SimplyItems.newItemList(MOD_ID);
		items.newItem()
				.name("Sapphire")
				.id("sapphire")
				.create();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
