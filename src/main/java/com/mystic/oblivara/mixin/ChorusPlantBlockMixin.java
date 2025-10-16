package com.mystic.oblivara.mixin;

import com.mystic.oblivara.init.BlockInit;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.ChorusPlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Also allow the chorus plant (if it checks its own mayPlaceOn) to accept ephyra.
 */
@Mixin(ChorusPlantBlock.class)
public class ChorusPlantBlockMixin {

    @Inject(method = "canSurvive",
            at = @At("HEAD"),
            cancellable = true)
    private void allowPlantOnEphyra(BlockState state, LevelReader levelReader, BlockPos blockPos, CallbackInfoReturnable<Boolean> cir) {
        try {
            if (state.is(BlockInit.EPHYRA.get())) {
                cir.setReturnValue(true);
            }
        } catch (Throwable ignored) {
        }
    }
}
