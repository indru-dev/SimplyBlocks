package nullworks.simply.blocks;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import nullworks.simply.blocks.api.SimplyItems;
import nullworks.simply.blocks.methods.SimplyItemsHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SimplyBlocksMain implements ModInitializer {
	public static final String MOD_ID = "simplyblocks";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		LOGGER.info("Successfully Loaded SimplyBlocks API Head!");

		// Initialization
		SimplyItems.init();
	}
}
