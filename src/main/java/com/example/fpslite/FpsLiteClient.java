package com.example.fpslite;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.ParticlesMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FpsLiteClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("fpslite");

    /** Pencere arka plana gecince, onceki FPS sinirini geri yuklemek icin saklanir. */
    private static Integer savedMaxFps = null;

    @Override
    public void onInitializeClient() {
        FpsLiteConfig cfg = FpsLiteConfig.load();

        ClientLifecycleEvents.CLIENT_STARTED.register(client -> applyStartup(client, cfg));
        ClientTickEvents.END_CLIENT_TICK.register(client -> handleFocus(client, cfg));
    }

    private static void applyStartup(MinecraftClient client, FpsLiteConfig cfg) {
        GameOptions o = client.options;

        if (cfg.disableVsync) {
            o.getEnableVsync().setValue(false);
        }
        o.getMaxFps().setValue(clamp(cfg.maxFps, 10, 260));

        // Asagidakiler goruntuyu degistirir, sadece config'te acilirsa uygulanir
        if (cfg.visualMinimalParticles) {
            o.getParticles().setValue(ParticlesMode.MINIMAL);
        }
        if (cfg.visualDisableClouds) {
            o.getCloudRenderMode().setValue(CloudRenderMode.OFF);
        }
        if (cfg.visualDisableEntityShadows) {
            o.getEntityShadows().setValue(false);
        }

        o.write();
        LOGGER.info("FPS Lite uygulandi (goruntu ve oynanis degismedi).");
    }

    /** Pencere odakta degilken FPS'i dusurur, geri gelince eski degere dondurur. */
    private static void handleFocus(MinecraftClient client, FpsLiteConfig cfg) {
        if (cfg.unfocusedFpsLimit <= 0 || client.options == null) {
            return;
        }
        var maxFps = client.options.getMaxFps();
        boolean focused = client.isWindowFocused();

        if (!focused && savedMaxFps == null) {
            savedMaxFps = maxFps.getValue();
            maxFps.setValue(clamp(cfg.unfocusedFpsLimit, 10, 260));
        } else if (focused && savedMaxFps != null) {
            maxFps.setValue(savedMaxFps);
            savedMaxFps = null;
        }
    }

    private static int clamp(int v, int min, int max) {
        return Math.max(min, Math.min(max, v));
    }
}
