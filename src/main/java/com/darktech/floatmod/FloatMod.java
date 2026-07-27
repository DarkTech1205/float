package com.darktech.floatmod;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * FloatMod - Main mod class for the Float transformation mod
 * Converts all double and long operations to float throughout Minecraft
 */
public class FloatMod implements ModInitializer {
    public static final String MOD_ID = "floatmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    
    @Override
    public void onInitialize() {
        LOGGER.info("[FloatMod] Initializing Float Mod...");
        LOGGER.warn("[FloatMod] All numeric operations will use FLOAT precision!");
        LOGGER.warn("[FloatMod] WARNING: Expect precision loss in calculations!");
        LOGGER.info("[FloatMod] Doubles (D) -> Floats (F)");
        LOGGER.info("[FloatMod] Longs (J) -> Floats (F)");
    }
}
