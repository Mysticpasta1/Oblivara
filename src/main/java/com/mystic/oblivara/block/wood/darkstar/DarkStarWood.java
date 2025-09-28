package com.mystic.oblivara.block.wood.darkstar;

import com.mystic.oblivara.init.BlockInit;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;

import javax.annotation.Nullable;

public class DarkStarWood extends RotatedPillarBlock {
    public DarkStarWood(Properties of) {
        super(of
                .sound(SoundType.WOOD)
                .requiresCorrectToolForDrops()
                .strength(4.0F));
    }

    @Override
    public @Nullable BlockState getToolModifiedState(BlockState state, UseOnContext context, ToolAction toolAction, boolean simulate) {
        if (toolAction.equals(ToolActions.AXE_STRIP)) {
            return BlockInit.STRIPPED_DARKSTAR_WOOD.get().defaultBlockState();
        }
        return state;
    }
}
