package com.mystic.oblivara.block.wood.starlight;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;

public class StarlightLeaves extends Block {
    public StarlightLeaves(Properties of) {
        super(of
                .sound(SoundType.GRASS)
                .requiresCorrectToolForDrops()
                .strength(0.8F)
                .randomTicks()
                .noOcclusion()
        );
    }
}
