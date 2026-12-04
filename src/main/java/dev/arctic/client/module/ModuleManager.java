package dev.arctic.client.module;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public final class ModuleManager {
    private final Map<String, Module> modules = new LinkedHashMap<>();

    public void register(Module module) {
        if (module == null) {
            throw new IllegalArgumentException("module cannot be null");
        }
        Module previous = modules.putIfAbsent(module.getId(), module);
        if (previous != null) {
            throw new IllegalArgumentException("Duplicate module id: " + module.getId());
        }
    }

    public Optional<Module> get(String id) {
        return Optional.ofNullable(modules.get(id));
    }

    public Collection<Module> getAll() {
        return Collections.unmodifiableCollection(modules.values());
    }

    public Collection<Module> getByCategory(ModuleCategory category) {
        return modules.values().stream()
                .filter(module -> module.getCategory() == category)
                .toList();
    }
}
