package net.cerealcamera.immersive_seasons_create;

import java.util.ArrayList;
import java.util.Set;

public class ConfigurationData {

    /**
     * Whether trackBlacklist should be a blacklist.
     */
    public boolean isTrackBlacklist = true;

    /**
     * What blocks to skip when processing chunks.
     */
    public ArrayList<String> trackBlacklist = new ArrayList<>(Set.of("railways:track_phantom", "railways:track_monorail"));
}
