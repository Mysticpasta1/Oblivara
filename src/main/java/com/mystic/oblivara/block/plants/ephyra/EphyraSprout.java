package com.mystic.oblivara.block.plants.ephyra;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Supplier;

public class EphyraSprout extends FlowerBlock {
    public EphyraSprout(Supplier<MobEffect> effectSupplier, int effectDuration, Properties of) {
        super(effectSupplier, effectDuration, of
                .sound(SoundType.GRASS)
                .noCollission()
                .ignitedByLava()
                .mapColor(MapColor.COLOR_MAGENTA)
                .strength(0.8f)
                .replaceable()
                .requiresCorrectToolForDrops()
        );
        ComposterBlock.COMPOSTABLES.put(this, 0.3f);
    }
}
