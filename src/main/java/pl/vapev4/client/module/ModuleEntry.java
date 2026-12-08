package pl.vapev4.client.module;

public final class ModuleEntry {
    private final String category;
    private final String name;
    private final String description;
    private final boolean implemented;
    private boolean enabled;

    public ModuleEntry(String category, String name, String description, boolean implemented) {
        this.category = category;
        this.name = name;
        this.description = description;
        this.implemented = implemented;
    }

    public String category() { return category; }
    public String name() { return name; }
    public String description() { return description; }
    public boolean implemented() { return implemented; }
    public boolean enabled() { return enabled; }

    public void setEnabled(boolean enabled) {
        this.enabled = implemented && enabled;
        ModuleRegistry.save();
    }

    public void setEnabledWithoutSaving(boolean enabled) {
        this.enabled = implemented && enabled;
    }

    public void toggle() {
        if (implemented) setEnabled(!enabled);
    }
}
