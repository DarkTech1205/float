package com.darktech.floatmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;

/**
 * FloatModClient - Client-side initialization for the Float mod
 */
@Environment(EnvType.CLIENT)
public class FloatModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        System.out.println("[FloatMod] Client initialized - All doubles and longs are now floats!");
    }
}
