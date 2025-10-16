package com.mystic.oblivara.mixin;

import com.mystic.oblivara.init.BlockInit;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.ChorusFlowerBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChorusFlowerBlock.class)
public class ChorusFlowerBlockMixin {

    @Inject(method = "canSurvive",
            at = @At("HEAD"),
            cancellable = true)
    private void allowOnEphyra(BlockState state, LevelReader levelReader, BlockPos blockPos, CallbackInfoReturnable<Boolean> cir) {
        try {
            if (state.is(BlockInit.EPHYRA.get())) {
                cir.setReturnValue(true);
            }
        } catch (Throwable ignored) {}
    }
}
