package com.mystic.oblivara.block.plants.saplings;

import com.mystic.oblivara.Oblivara;
import com.mystic.oblivara.init.BlockInit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.grower.OakTreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import org.jetbrains.annotations.NotNull;

import java.util.function.BiConsumer;

public class DarkStarSapling extends SaplingBlock {
    public DarkStarSapling(Properties settings) {
        super(new OakTreeGrower(), settings
                .randomTicks()
                .strength(0.6F, 0.8F)
                .sound(SoundType.GRASS)
                .noCollission()
                .noOcclusion()
                .requiresCorrectToolForDrops()
        );
        ComposterBlock.COMPOSTABLES.put(this, 0.3f);
        this.defaultBlockState().setValue(STAGE, 0);
    }

    @Override
    public boolean canSurvive(BlockState blockState, LevelReader levelReader, BlockPos blockPos) {
        BlockState below = levelReader.getBlockState(blockPos.below());
        return below.is(BlockInit.EPHYRA.get());
    }

    @Override
    protected boolean mayPlaceOn(BlockState targetState, @NotNull BlockGetter worldIn, @NotNull BlockPos targetPos) {
        return targetState.is(BlockInit.EPHYRA.get());
    }

    private void growTree(ServerLevel level, ChunkGenerator generator, BlockPos targetPos, BlockState targetState, RandomSource random) {
        if (level.registryAccess().registry(Registries.CONFIGURED_FEATURE).isPresent()) {
            ConfiguredFeature<?, ?> configuredStarlightTreeFeature = level.registryAccess().registry(Registries.CONFIGURED_FEATURE).get().get(ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, "darkstar_tree"));
            BlockState airState = Blocks.AIR.defaultBlockState();

            level.setBlock(targetPos, airState, 4);
            if (configuredStarlightTreeFeature != null) {
                if (configuredStarlightTreeFeature.place(level, generator, random, targetPos)) {
                    if (level.getBlockState(targetPos) == airState) {
                        level.sendBlockUpdated(targetPos, targetState, airState, 2);
                    }
                } else {
                    level.setBlock(targetPos, targetState, 4);
                }
            }
        }
    }

    @Override
    public void advanceTree(@NotNull ServerLevel level, @NotNull BlockPos targetPos, BlockState targetState, @NotNull RandomSource random) {
        if (targetState.getValue(STAGE) == 0) {
            level.setBlock(targetPos, targetState.cycle(STAGE), 4);
        } else {
            growTree(level, level.getChunkSource().getGenerator(), targetPos, targetState, random);
        }
    }

    @Override
    public boolean onTreeGrow(BlockState targetState, LevelReader reader, BiConsumer<BlockPos, BlockState> placeFunction, RandomSource random, BlockPos targetPos, TreeConfiguration config) {
        return true;
    }
}
