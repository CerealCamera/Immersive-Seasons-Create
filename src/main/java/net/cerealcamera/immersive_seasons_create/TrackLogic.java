package net.cerealcamera.immersive_seasons_create;

import com.railwayteam.railways.mixin_interfaces.IHasTrackCasing;
import com.railwayteam.railways.shim.create.AllTags;
import com.zurrtum.create.content.trains.track.BezierConnection;
import com.zurrtum.create.content.trains.track.TrackBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.Map;

public class TrackLogic {

    public static void process(ServerLevel level, BlockPos blockPos, BlockPos topPos, BlockState blockState, BlockState topState, boolean melt) {
        BlockPos pos;

        if (blockState.is(AllTags.AllBlockTags.TRACKS.tag) && isTrackWhitelisted(BuiltInRegistries.BLOCK.getKey(blockState.getBlock()).toString()))
            pos = blockPos;
        else if (topState.is(AllTags.AllBlockTags.TRACKS.tag) && isTrackWhitelisted(BuiltInRegistries.BLOCK.getKey(topState.getBlock()).toString()))
            pos = topPos;
        else
            return;

        boolean valid = false;
        if (IHasTrackCasing.getTrackCasing(level, pos) == Blocks.SNOW)
            valid = true;
        else if (!melt && IHasTrackCasing.getTrackCasing(level, pos) == null)
            valid = true;

        if (valid) {
            Block casing;
            if (melt)
                casing = null;
            else
                casing = Blocks.SNOW;

            encaseCurve(level, pos, casing);
            encaseTrack(level, pos, casing);
        }
    }

    private static void encaseTrack(ServerLevel level, BlockPos pos, @Nullable Block casing) {
        IHasTrackCasing.setTrackCasing(level, pos, casing);
        IHasTrackCasing.setAlternateModel(level, pos, true);
    }

    private static void encaseCurve(ServerLevel level, BlockPos startPos, @Nullable Block casing) {
        if (!(level.getBlockEntity(startPos) instanceof TrackBlockEntity startBE))
            return;

        Map<BlockPos, BezierConnection> connections = startBE.getConnections();
        if (connections.isEmpty())
            return;

        boolean updated = false;

        for (Map.Entry<BlockPos, BezierConnection> entry : connections.entrySet()) {
            BlockPos endPos = entry.getKey();
            BezierConnection connection = entry.getValue();

            if (connection instanceof IHasTrackCasing trackCasing) {
                trackCasing.railways$setTrackCasing(casing);
                updated = true;

                if (level.isLoaded(endPos) && level.getBlockEntity(endPos) instanceof TrackBlockEntity endBE) {
                    if (endBE.getConnections().get(startPos) instanceof IHasTrackCasing secondaryTrackCasing) {
                        secondaryTrackCasing.railways$setTrackCasing(casing);
                        endBE.notifyUpdate();
                    }
                }
            }
        }

        if (updated)
            startBE.notifyUpdate();
    }

    private static boolean isTrackWhitelisted(String trackId) {
        boolean contains = false;

        for (String blacklistedTrack : Configuration.data.trackBlacklist) {
            if (trackId.contains(blacklistedTrack)) {
                contains = true;
                break;
            }
        }

        if (Configuration.data.isTrackBlacklist)
            return !contains;
        return contains;
    }
}
