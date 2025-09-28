package com.mystic.oblivara.block.plants.ephyra;

import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;

public class EphyraGrass extends BushBlock {
    public EphyraGrass(Properties of) {
        super(of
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
