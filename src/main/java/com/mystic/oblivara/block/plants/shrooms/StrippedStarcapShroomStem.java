package com.mystic.oblivara.block.plants.shrooms;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class StrippedStarcapShroomStem extends StarcapShroomStem {
    public StrippedStarcapShroomStem(Properties of) {
        super(of
                .instrument(NoteBlockInstrument.BASS)
                .strength(0.4F)
                .sound(SoundType.WOOD)
                .ignitedByLava()
        );
    }
}
