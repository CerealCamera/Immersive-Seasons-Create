package net.cerealcamera.immersive_seasons_create;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ImmersiveSeasonsCreate implements ModInitializer {
    public static final String MOD_NAME = "Immersive Seasons: Create Compat";
    public static Logger LOGGER = LogManager.getLogger(MOD_NAME);

    @Override
    public void onInitialize() {
        Configuration.load();

        CommandRegistrationCallback.EVENT.register((dispatcher, _, _) -> Command.register(dispatcher));
    }
}
