package com.mystic.oblivara.block.wood.starlight;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class StrippedStarlightLog extends StarlightLog {
    public StrippedStarlightLog(BlockBehaviour.Properties of) {
        super(of
                .sound(SoundType.WOOD)
                .requiresCorrectToolForDrops()
                .strength(4.0F)
        );
    }
}
