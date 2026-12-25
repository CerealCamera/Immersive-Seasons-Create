package net.cerealcamera.immersive_seasons_create;

import net.neoforged.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(ImmersiveSeasonsCreateCompat.MOD_ID)
public class ImmersiveSeasonsCreateCompat {
    public static final String MOD_ID = "immersive_seasons_create";
    public static final String MOD_NAME = "Immersive Seasons: Create Compat";
    public static Logger LOGGER = LogManager.getLogger(MOD_NAME);

    public ImmersiveSeasonsCreateCompat() {
        Configuration.load();
    }
}
