package com.mystic.oblivara.block.wood.starlight;

import net.minecraft.world.level.block.SoundType;

public class StrippedStarlightWood extends StarlightWood {
    public StrippedStarlightWood(Properties of) {
        super(of
                .sound(SoundType.WOOD)
                .requiresCorrectToolForDrops()
                .strength(4.0F)
        );
    }
}
