package com.mystic.oblivara.block.wood.darkstar;

import net.minecraft.world.level.block.SoundType;

public class StrippedDarkStarWood extends DarkStarWood {
    public StrippedDarkStarWood(Properties of) {
        super(of
                .sound(SoundType.WOOD)
                .requiresCorrectToolForDrops()
                .strength(4.0F)
        );
    }
}
