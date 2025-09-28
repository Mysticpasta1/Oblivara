package com.mystic.oblivara.block.ores.luminite;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

public class RawLuminiteBlock extends Block {
    public RawLuminiteBlock(Properties of) {
        super(of
                .mapColor(MapColor.SAND)
                .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                .requiresCorrectToolForDrops()
                .strength(150.0F, 3600.0F)
                .sound(SoundType.METAL)
                .lightLevel(level -> 8)
        );
    }
}
