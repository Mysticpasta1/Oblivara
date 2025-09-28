package com.mystic.oblivara.block.plants.shrooms;

import com.mystic.oblivara.Oblivara;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class StarcapShroom extends BushBlock implements BonemealableBlock {
    public StarcapShroom(Properties of) {
        super(of
                .sound(SoundType.GRASS)
                .strength(0.6f, 0.8f)
                .requiresCorrectToolForDrops()
                .noCollission()
                .noOcclusion()
                .lightLevel(level -> 1)
                .hasPostProcess((blockState, blockGetter, blockPos) -> true)
                .pushReaction(PushReaction.DESTROY)
        );
        ComposterBlock.COMPOSTABLES.put(this, 0.3f);
    }

    @Override
    public void animateTick(@NotNull BlockState blockState, @NotNull Level level, @NotNull BlockPos blockPos, @NotNull RandomSource randomSource) {
        if (randomSource.nextInt(25) == 0) {
            int i = 5;

            for (BlockPos blockpos : BlockPos.betweenClosed(blockPos.offset(-4, -1, -4), blockPos.offset(4, 1, 4))) {
                if (level.getBlockState(blockpos).is(this)) {
                    --i;
                    if (i <= 0) {
                        return;
                    }
                }
            }

            BlockPos blockpos1 = blockPos.offset(randomSource.nextInt(3) - 1, randomSource.nextInt(2) - randomSource.nextInt(2), randomSource.nextInt(3) - 1);

            for (int k = 0; k < 4; ++k) {
                if (level.isEmptyBlock(blockpos1) && blockState.canSurvive(level, blockpos1)) {
                    blockPos = blockpos1;
                }

                blockpos1 = blockPos.offset(randomSource.nextInt(3) - 1, randomSource.nextInt(2) - randomSource.nextInt(2), randomSource.nextInt(3) - 1);
            }

            if (level.isEmptyBlock(blockpos1) && blockState.canSurvive(level, blockpos1)) {
                level.setBlock(blockpos1, blockState, 2);
            }
        }

    }

    protected boolean mayPlaceOn(BlockState blockState, @NotNull BlockGetter blockGetter, @NotNull BlockPos blockPos) {
        return blockState.isSolidRender(blockGetter, blockPos);
    }

    public boolean canSurvive(@NotNull BlockState blockState, LevelReader levelReader, BlockPos blockPos) {
        BlockPos blockpos = blockPos.below();
        BlockState blockstate = levelReader.getBlockState(blockpos);
        if (blockstate.is(BlockTags.MUSHROOM_GROW_BLOCK)) {
            return true;
        } else {
            return levelReader.getRawBrightness(blockPos, 0) < 13 && blockstate.canSustainPlant(levelReader, blockpos, net.minecraft.core.Direction.UP, this);
        }
    }

    public void growMushroom(ServerLevel p_221774_, BlockPos p_221775_, BlockState p_221776_, RandomSource p_221777_) {
        Optional<? extends Holder<ConfiguredFeature<?, ?>>> optional = p_221774_.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE).getHolder(FeatureUtils.createKey(Oblivara.MODID + ":starcapshroomgrower"));
        if (optional.isPresent()) {
            var event = net.minecraftforge.event.ForgeEventFactory.blockGrowFeature(p_221774_, p_221777_, p_221775_, optional.get());
            if (event.getResult().equals(net.minecraftforge.eventbus.api.Event.Result.DENY)) return;
            p_221774_.removeBlock(p_221775_, false);
            assert event.getFeature() != null;
            if (!event.getFeature().value().place(p_221774_, p_221774_.getChunkSource().getGenerator(), p_221777_, p_221775_)) {
                p_221774_.setBlock(p_221775_, p_221776_, 3);
            }
        }
    }

    public boolean isValidBonemealTarget(@NotNull LevelReader levelReader, @NotNull BlockPos blockPos, @NotNull BlockState blockState, boolean b) {
        return true;
    }

    public boolean isBonemealSuccess(@NotNull Level level, @NotNull RandomSource randomSource, @NotNull BlockPos blockPos, @NotNull BlockState blockState) {
        return randomSource.nextFloat() < 0.4D;
    }

    public void performBonemeal(@NotNull ServerLevel serverLevel, @NotNull RandomSource randomSource, @NotNull BlockPos blockPos, @NotNull BlockState blockState) {
        this.growMushroom(serverLevel, blockPos, blockState, randomSource);
    }
}
