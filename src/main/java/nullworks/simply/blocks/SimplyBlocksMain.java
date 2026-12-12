package nullworks.simply.blocks;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import nullworks.simply.blocks.items.SimplyItemInst;
import nullworks.simply.blocks.items.SimplyItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SimplyBlocksMain implements ModInitializer {
	public static final String MOD_ID = "simplyblocks";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// Initialization
		SimplyItemInst.init();
		LOGGER.info("Loaded SimplyBlocks API!");

		// Demo
		SimplyItems.newItem(MOD_ID)
				.name("Better Emerald")
				.id("better_emerald")
				.flat_item("emerald")
				.create();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
