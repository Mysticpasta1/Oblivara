package com.mystic.oblivara.block.wood.darkstar;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;

public class DarkStarPlanks extends Block {
    public DarkStarPlanks(Properties of) {
        super(of
                .sound(SoundType.WOOD)
                .requiresCorrectToolForDrops()
                .strength(4.0F)
        );
    }
}
