package com.mystic.oblivara.block.wood.darkstar;

import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;

public class DarkStarLeaves extends LeavesBlock {
    public DarkStarLeaves(Properties of) {
        super(of
                .sound(SoundType.GRASS)
                .requiresCorrectToolForDrops()
                .strength(0.8F)
                .randomTicks()
                .noOcclusion()
        );
    }
}
