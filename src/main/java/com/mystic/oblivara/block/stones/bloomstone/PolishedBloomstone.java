package com.mystic.oblivara.block.stones.bloomstone;

import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public class PolishedBloomstone extends Bloomstone {
    public PolishedBloomstone(Properties of) {
        super(of
                .instrument(NoteBlockInstrument.BASEDRUM)
                .requiresCorrectToolForDrops()
                .strength(3.0F, 9.0F)
        );
    }
}
