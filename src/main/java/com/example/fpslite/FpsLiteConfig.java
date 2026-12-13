package com.example.fpslite;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * config/fpslite.json
 *
 * Varsayilan ayarlar goruntuyu ve oynanisi DEGISTIRMEZ.
 * "visual" ile baslayan ayarlar goruntuyu degistirir ve varsayilan olarak KAPALIDIR.
 */
public class FpsLiteConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("fpslite.json");

    // ---- Goruntuyu degistirmeyen ayarlar ----

    /** VSync'i kapatir. Monitor yenileme hizinin ustunde FPS verir; 60Hz'de hafif yirtilma olabilir. */
    public boolean disableVsync = true;
    /** FPS siniri (260 = sinirsiz). */
    public int maxFps = 260;
    /** Pencere arka plandayken FPS'i bu degere dusurur (0 = kapali). Oynanisi etkilemez. */
    public int unfocusedFpsLimit = 20;

    // ---- Goruntuyu degistiren ayarlar (varsayilan KAPALI) ----

    /** true yaparsan partikuller "Minimal" olur. */
    public boolean visualMinimalParticles = false;
    /** true yaparsan bulutlar kapanir. */
    public boolean visualDisableClouds = false;
    /** true yaparsan entity golgeleri kapanir. */
    public boolean visualDisableEntityShadows = false;

    public static FpsLiteConfig load() {
        if (Files.exists(FILE)) {
            try (Reader reader = Files.newBufferedReader(FILE)) {
                FpsLiteConfig cfg = GSON.fromJson(reader, FpsLiteConfig.class);
                if (cfg != null) {
                    cfg.save(); // yeni eklenen ayarlar dosyaya yazilsin
                    return cfg;
                }
            } catch (Exception e) {
                FpsLiteClient.LOGGER.warn("Config okunamadi, varsayilanlar kullaniliyor", e);
            }
        }
        FpsLiteConfig cfg = new FpsLiteConfig();
        cfg.save();
        return cfg;
    }

    public void save() {
        try (Writer writer = Files.newBufferedWriter(FILE)) {
            GSON.toJson(this, writer);
        } catch (IOException e) {
            FpsLiteClient.LOGGER.warn("Config yazilamadi", e);
        }
    }
}
