package com.mystic.oblivara.block.plants;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.material.MapColor;

public class VoidBerries extends VineBlock {
    public VoidBerries(Properties of) {
        super(of
                .sound(SoundType.GRASS)
                .noCollission()
                .ignitedByLava()
                .mapColor(MapColor.COLOR_MAGENTA)
                .strength(0.8f)
                .replaceable()
                .requiresCorrectToolForDrops()
                .lightLevel(level -> 4));
    }
}
