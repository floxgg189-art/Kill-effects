package de.bauloo.killfx;
import net.fabricmc.loader.api.FabricLoader;
import java.io.*;
import java.nio.file.Path;
import java.util.Properties;
public final class Config {
    private final Path file = FabricLoader.getInstance().getConfigDir().resolve("bauloo-kill-fx.properties");
    public boolean enabled = true; public int effect = 0; public int color = 0x55D9FF; public int opacity = 190;
    public void load() {
        Properties p = new Properties(); if (!file.toFile().exists()) return;
        try (Reader r = new FileReader(file.toFile())) { p.load(r); enabled = Boolean.parseBoolean(p.getProperty("enabled", "true")); effect = clamp(Integer.parseInt(p.getProperty("effect", "0")),0,3); color = Integer.parseInt(p.getProperty("color", "5620223")); opacity = clamp(Integer.parseInt(p.getProperty("opacity", "190")),40,255); } catch (Exception ignored) { }
    }
    public void save() { Properties p = new Properties(); p.setProperty("enabled", Boolean.toString(enabled)); p.setProperty("effect", Integer.toString(effect)); p.setProperty("color", Integer.toString(color)); p.setProperty("opacity", Integer.toString(opacity)); try (Writer w = new FileWriter(file.toFile())) { p.store(w, "Bauloo Kill FX settings"); } catch (IOException ignored) { } }
    private static int clamp(int n,int lo,int hi) { return Math.max(lo,Math.min(hi,n)); }
}
