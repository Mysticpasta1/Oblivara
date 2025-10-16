package com.mystic.oblivara.block.wood.starlight;

import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;

public class StarlightLeaves extends LeavesBlock {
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
