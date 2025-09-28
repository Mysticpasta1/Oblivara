package com.mystic.oblivara.block.wood.starlight;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;

public class StarlightPlanks extends Block {
    public StarlightPlanks(Properties of) {
        super(of
                .sound(SoundType.WOOD)
                .requiresCorrectToolForDrops()
                .strength(4.0F)
        );
    }
}
