package com.mystic.oblivara.block.plants.shrooms;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class StrippedStarcapShroomBlock extends StarcapShroomBlock {
    public StrippedStarcapShroomBlock(Properties of) {
        super(of
                .instrument(NoteBlockInstrument.BASS)
                .strength(0.4F)
                .sound(SoundType.WOOD)
                .ignitedByLava()
        );
    }
}
