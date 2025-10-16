package com.mystic.oblivara.block.plants.ephyra;

import com.mystic.oblivara.init.BlockInit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChorusPlantBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.IPlantable;
import org.jetbrains.annotations.NotNull;

public class SpreadingEphyraBlock extends Block {
    public SpreadingEphyraBlock(Properties of) {
        super(of);
    }

    @Override
    public boolean canSustainPlant(@NotNull BlockState state, @NotNull BlockGetter world, BlockPos pos, @NotNull Direction facing, IPlantable plantable) {

        BlockState plantState = plantable.getPlant(world, pos.relative(facing));

        if (plantState.is(Blocks.CHORUS_FLOWER) || plantState.is(Blocks.CHORUS_PLANT) || plantState.getBlock() == BlockInit.EPHYRA_SPROUT.get() ||
                plantState.getBlock() == BlockInit.EPHYRA_GRASS.get() || plantState.getBlock() == BlockInit.GLOWING_EPHYRA_GRASS.get()
                || plantState.getBlock() == BlockInit.EPHYRA_TALL_GRASS.get() || plantState.getBlock() == BlockInit.GLOWING_EPHYRA_TALL_GRASS.get()
                || plantState.getBlock() == BlockInit.EPHYRA_BLOOM.get() || plantState.getBlock() == BlockInit.STARLIGHT_SAPLING.get()
                ||  plantState.getBlock() == BlockInit.DARKSTAR_SAPLING.get()) {
            return true;
        }

        return super.canSustainPlant(state, world, pos, facing, plantable);
    }


    private static boolean canBeEphyra(BlockState blockState, LevelReader levelReader, BlockPos blockPos) {
        BlockPos above = blockPos.above();
        BlockState aboveState = levelReader.getBlockState(above);

        boolean aboveIsAir = levelReader.isEmptyBlock(above);
        boolean aboveIsChorus = aboveState.getBlock() instanceof ChorusPlantBlock
                || aboveState.is(Blocks.CHORUS_PLANT)
                || aboveState.is(Blocks.CHORUS_FLOWER) || aboveState.getBlock() == BlockInit.EPHYRA_SPROUT.get() ||
                aboveState.getBlock() == BlockInit.EPHYRA_GRASS.get() || aboveState.getBlock() == BlockInit.GLOWING_EPHYRA_GRASS.get()
                || aboveState.getBlock() == BlockInit.EPHYRA_TALL_GRASS.get() || aboveState.getBlock() == BlockInit.GLOWING_EPHYRA_TALL_GRASS.get()
                || aboveState.getBlock() == BlockInit.EPHYRA_BLOOM.get() || aboveState.getBlock() == BlockInit.STARLIGHT_SAPLING.get()
                ||  aboveState.getBlock() == BlockInit.DARKSTAR_SAPLING.get();

        if (!(aboveIsAir || aboveIsChorus)) {
            return false;
        }

        return aboveState.getFluidState().getAmount() != 8;
    }

    private static boolean canPropagate(BlockState blockState, LevelReader levelReader, BlockPos blockPos) {
        BlockPos above = blockPos.above();
        return canBeEphyra(blockState, levelReader, blockPos) && !levelReader.getFluidState(above).is(FluidTags.WATER);
    }

    @Override
    public boolean isRandomlyTicking(@NotNull BlockState blockState) {
        return true;
    }

    @Override
    public void randomTick(@NotNull BlockState blockState, @NotNull ServerLevel serverLevel, @NotNull BlockPos blockPos, @NotNull RandomSource randomSource) {
        BlockPos abovePos = blockPos.above();
        BlockState aboveState = serverLevel.getBlockState(abovePos);

        if (!serverLevel.isEmptyBlock(abovePos)
                && !(aboveState.getBlock() instanceof ChorusPlantBlock)
                && !aboveState.is(Blocks.CHORUS_PLANT)
                && !aboveState.is(Blocks.CHORUS_FLOWER) && !aboveState.is( BlockInit.EPHYRA_SPROUT.get()) &&
                !aboveState.is(BlockInit.EPHYRA_GRASS.get()) && !aboveState.is(BlockInit.GLOWING_EPHYRA_GRASS.get())
                && !aboveState.is(BlockInit.EPHYRA_TALL_GRASS.get()) && !aboveState.is(BlockInit.GLOWING_EPHYRA_TALL_GRASS.get())
                && !aboveState.is(BlockInit.EPHYRA_BLOOM.get()) && !aboveState.is( BlockInit.STARLIGHT_SAPLING.get())
                &&  !aboveState.is(BlockInit.DARKSTAR_SAPLING.get())) {

            serverLevel.setBlockAndUpdate(blockPos, Blocks.END_STONE.defaultBlockState());
            super.randomTick(blockState, serverLevel, blockPos, randomSource);
            return;
        }

        if (!canBeEphyra(blockState, serverLevel, blockPos)) {
            serverLevel.setBlockAndUpdate(blockPos, Blocks.END_STONE.defaultBlockState());
        } else {
            BlockState ephyraState = this.defaultBlockState();

            for (int i = 0; i < 4; ++i) {
                int xOffset = randomSource.nextInt(3) - 1;
                int zOffset = randomSource.nextInt(3) - 1;
                // Only allow same level (0) or one up (1) — prevents downward spread.
                int yOffset = randomSource.nextInt(2);

                BlockPos targetPos = blockPos.offset(xOffset, yOffset, zOffset);

                if (serverLevel.getBlockState(targetPos).is(Blocks.END_STONE) && canPropagate(ephyraState, serverLevel, targetPos)) {
                    serverLevel.setBlockAndUpdate(targetPos, ephyraState);
                }
            }
        }
        super.randomTick(blockState, serverLevel, blockPos, randomSource);
    }
}
