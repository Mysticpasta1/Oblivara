package com.mystic.oblivara.block.plants.ephyra;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class SpreadingEphyraBlock extends Block {
    public SpreadingEphyraBlock(Properties of) {
        super(of);
    }

    private static boolean canBeEphyra(BlockState blockState, LevelReader levelReader, BlockPos blockPos) {
        BlockPos blockpos = blockPos.above();
        BlockState blockstate = levelReader.getBlockState(blockpos);
        return blockstate.getFluidState().getAmount() != 8;
    }

    private static boolean canPropagate(BlockState blockState, LevelReader levelReader, BlockPos blockPos) {
        BlockPos blockpos = blockPos.above();
        return canBeEphyra(blockState, levelReader, blockPos) && !levelReader.getFluidState(blockpos).is(FluidTags.WATER);
    }

    @Override
    public void animateTick(@NotNull BlockState blockState, @NotNull Level level, @NotNull BlockPos blockPos, @NotNull RandomSource randomSource) {
        if (!canBeEphyra(blockState, level, blockPos)) {
            level.setBlockAndUpdate(blockPos, Blocks.END_STONE.defaultBlockState());
        } else {
            if (level.getMaxLocalRawBrightness(blockPos.above()) >= 9) {
                BlockState blockstate = this.defaultBlockState();

                for (int i = 0; i < 4; ++i) {
                    BlockPos blockpos = blockPos.offset(randomSource.nextInt(3) - 1, randomSource.nextInt(5) - 3, randomSource.nextInt(3) - 1);
                    if (level.getBlockState(blockpos).is(Blocks.END_STONE) && canPropagate(blockstate, level, blockpos)) {
                        level.setBlockAndUpdate(blockpos, blockstate);
                    }
                }
            }

        }
    }
}
