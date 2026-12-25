package net.cerealcamera.immersive_seasons_create.mixin;

import net.cerealcamera.immersive_seasons.Logic;
import net.cerealcamera.immersive_seasons_create.TrackLogic;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Logic.class)
public class LogicMixin {

    @Inject(method = "tryCustomSnow", at = @At(value = "TAIL"))
    private static void snowAndFreeze(ServerLevel level, BlockPos blockPos, BlockState blockState, BlockPos topPos, BlockState topState, CallbackInfo ci) {
        TrackLogic.process(level, blockPos, topPos, blockState, topState, false);
    }

    @Inject(method = "tryCustomMelt", at = @At(value = "TAIL"))
    private static void melt(ServerLevel level, BlockPos blockPos, BlockState blockState, BlockPos topPos, BlockState topState, CallbackInfo ci) {
        TrackLogic.process(level, blockPos, topPos, blockState, topState, true);
    }
}
