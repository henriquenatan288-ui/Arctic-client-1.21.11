package dev.arctic.client;

import dev.arctic.client.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ArcticClient implements ClientModInitializer {
    public static final String MOD_ID = "arctic";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static ModuleManager moduleManager;

    @Override
    public void onInitializeClient() {
        moduleManager = new ModuleManager();
        LOGGER.info("Arctic Client inicializado.");
    }

    public static ModuleManager getModuleManager() {
        return moduleManager;
    }
}
