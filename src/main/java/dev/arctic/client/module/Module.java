package dev.arctic.client.module;

import java.util.Objects;

public abstract class Module {
    private final String id;
    private final String name;
    private final ModuleCategory category;
    private boolean enabled;

    protected Module(String id, String name, ModuleCategory category) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = Objects.requireNonNull(name, "name");
        this.category = Objects.requireNonNull(category, "category");
    }

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final ModuleCategory getCategory() {
        return category;
    }

    public final boolean isEnabled() {
        return enabled;
    }

    public final void setEnabled(boolean enabled) {
        if (this.enabled == enabled) {
            return;
        }
        this.enabled = enabled;
        if (enabled) {
            onEnable();
        } else {
            onDisable();
        }
    }

    public final void toggle() {
        setEnabled(!enabled);
    }

    protected void onEnable() {
    }

    protected void onDisable() {
    }
}
