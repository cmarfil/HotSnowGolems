package com.cmarfil.hotsnowgolems;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hot Snow Golems — Main mod entry point.
 *
 * Prevents Snow Golems from taking damage in hot biomes.
 * In vanilla Minecraft, Snow Golems melt and die when they enter biomes
 * with a temperature above 1.0 (deserts, jungles, badlands, the Nether, etc.).
 * This mod removes that restriction entirely, allowing Snow Golems to survive
 * in any biome without taking heat damage.
 *
 * Implementation: A single Mixin on SnowGolem.aiStep() that cancels the
 * temperature-based hurt() call.
 *
 * @author cmarfil
 */
public class HotSnowGolems implements ModInitializer {
	public static final String MOD_ID = "hot_snow_golems";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("[Hot Snow Golems] Mod loaded. Snow Golems can now survive in hot biomes!");
	}
}
