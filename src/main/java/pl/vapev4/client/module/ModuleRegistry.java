package pl.vapev4.client.module;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public final class ModuleRegistry {
    private static final List<ModuleEntry> MODULES = new ArrayList<>();
    private static final Path CONFIG = FabricLoader.getInstance().getConfigDir().resolve("vapev4.properties");

    static {
        add("Combat", "Target Practice", "Training information without automatic aiming.", false);
        add("Combat", "Target Info", "Read-only information about the entity you look at.", false);

        add("Render", "Search", "Find and highlight blocks selected by the player.", false);
        add("Render", "Name Tags", "Readable labels for nearby entities.", false);
        add("Render", "Storage Finder", "Mark storage blocks that are already visible.", false);
        add("Render", "Item Finder", "Highlight dropped items.", false);
        add("Render", "FullBright", "Improve visibility in dark areas.", false);
        add("Render", "Projectile Paths", "Show a visual path preview for thrown items.", false);
        add("Render", "Spawner Info", "Show information about visible spawners.", false);
        add("Render", "Block Overlay", "Customize the outline of the selected block.", false);
        add("Render", "Clear Water", "Make water easier to see through.", false);
        add("Render", "Time Changer", "Client-side visual time setting.", false);
        add("Render", "Free Camera", "Look around without moving the player.", false);

        add("Movement", "Sprint Assist", "Keep sprint enabled while you are moving.", true);
        add("Movement", "Camera Look", "A camera-only view mode.", false);

        add("Inventory", "Armor Helper", "Show armor suggestions and durability.", false);
        add("Inventory", "Inventory Organizer", "Sort items with player confirmation.", false);
        add("Inventory", "Auto Tool Suggestion", "Suggest a suitable tool for the selected block.", false);
        add("Inventory", "Refill Reminder", "Notify when a frequently used stack is low.", false);
        add("Inventory", "Potion Reminder", "Show remaining potion-effect time.", false);

        add("HUD", "Keystrokes", "Display pressed movement keys.", false);
        add("HUD", "Clock", "Display the current time.", false);
        add("HUD", "Potion Status", "Display active potion effects.", false);
        add("HUD", "Armor Status", "Display armor and durability.", false);
        add("HUD", "Compass", "Display the current direction.", false);
        add("HUD", "Coordinates", "Display player coordinates.", false);
        add("HUD", "FPS", "Display frames per second.", false);
        add("HUD", "Notifications", "Show mod notifications.", false);
        add("HUD", "Text GUI", "Display enabled mod features.", false);

        add("Utility", "Panic", "Quickly turn off this mod's active features.", false);
        add("Utility", "Profiles", "Save and load module configurations.", false);
        add("Utility", "Friends List", "Keep a local list of named players.", false);
        add("Utility", "Macros", "User-triggered text and convenience shortcuts.", false);
        add("Utility", "Radar", "A neutral nearby-entity overview.", false);
        add("Utility", "Rear View", "Show a small rear-facing camera preview.", false);
        add("Utility", "Reach Display", "Display distance information without changing reach.", false);
        add("Utility", "FPS Counter", "Show performance information.", false);
    }

    private ModuleRegistry() {}

    private static void add(String category, String name, String description, boolean implemented) {
        MODULES.add(new ModuleEntry(category, name, description, implemented));
    }

    public static List<ModuleEntry> all() {
        return List.copyOf(MODULES);
    }

    public static List<String> categories() {
        return MODULES.stream().map(ModuleEntry::category).distinct().toList();
    }

    public static List<ModuleEntry> inCategory(String category) {
        return MODULES.stream().filter(module -> module.category().equals(category)).toList();
    }

    public static boolean isEnabled(String name) {
        return MODULES.stream().anyMatch(module -> module.name().equals(name) && module.enabled());
    }

    public static void load() {
        if (!Files.exists(CONFIG)) return;
        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(CONFIG)) {
            properties.load(input);
            for (ModuleEntry module : MODULES) {
                module.setEnabledWithoutSaving(Boolean.parseBoolean(properties.getProperty(module.name(), "false")));
            }
        } catch (IOException exception) {
            System.err.println("[VAPE V4] Could not load configuration: " + exception.getMessage());
        }
    }

    public static void save() {
        Properties properties = new Properties();
        for (ModuleEntry module : MODULES) {
            properties.setProperty(module.name(), Boolean.toString(module.enabled()));
        }
        try {
            Files.createDirectories(CONFIG.getParent());
            try (OutputStream output = Files.newOutputStream(CONFIG)) {
                properties.store(output, "VAPE V4 Minecraft settings");
            }
        } catch (IOException exception) {
            System.err.println("[VAPE V4] Could not save configuration: " + exception.getMessage());
        }
    }
}
