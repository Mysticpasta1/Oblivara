package com.mystic.oblivara.block.plants.ephyra;

import com.mystic.oblivara.Oblivara;
import com.mystic.oblivara.init.BlockInit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.IPlantable;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;

public class Ephyra extends SpreadingEphyraBlock implements BonemealableBlock {
    public Ephyra(BlockBehaviour.Properties of) {
        super(of);
    }

    @Override
    public boolean canSustainPlant(@NotNull BlockState state, @NotNull BlockGetter world, BlockPos pos, @NotNull Direction direction, IPlantable plantable) {
        BlockState plantState = plantable.getPlant(world, pos.relative(direction));
        if (plantState.getBlock() == Blocks.CHORUS_FLOWER || plantState.getBlock() == Blocks.CHORUS_PLANT || plantState.getBlock() == BlockInit.EPHYRA_SPROUT.get() ||
            plantState.getBlock() == BlockInit.EPHYRA_GRASS.get() || plantState.getBlock() == BlockInit.GLOWING_EPHYRA_GRASS.get()
                || plantState.getBlock() == BlockInit.EPHYRA_TALL_GRASS.get() || plantState.getBlock() == BlockInit.GLOWING_EPHYRA_TALL_GRASS.get()
                || plantState.getBlock() == BlockInit.EPHYRA_BLOOM.get() || plantState.getBlock() == BlockInit.STARLIGHT_SAPLING.get()
                ||  plantState.getBlock() == BlockInit.DARKSTAR_SAPLING.get()
        ) {
            return true;
        }
        return super.canSustainPlant(state, world, pos, direction, plantable);
    }

    public boolean isValidBonemealTarget(LevelReader levelReader, BlockPos blockPos, @NotNull BlockState blockState, boolean b) {
        return levelReader.getBlockState(blockPos.above()).isAir();
    }

    public boolean isBonemealSuccess(@NotNull Level level, @NotNull RandomSource randomSource, @NotNull BlockPos blockPos, @NotNull BlockState blockState) {
        return true;
    }

    public void performBonemeal(ServerLevel serverLevel, @NotNull RandomSource randomSource, BlockPos blockPos, @NotNull BlockState blockState) {
        BlockPos blockpos = blockPos.above();
        BlockState blockstate = BlockInit.EPHYRA.get().defaultBlockState();
        Optional<Holder.Reference<PlacedFeature>> optional = serverLevel.registryAccess().registryOrThrow(Registries.PLACED_FEATURE).getHolder(PlacementUtils.createKey(Oblivara.MODID + ":ephyra_bonemeal"));

        label49:
        for (int i = 0; i < 128; ++i) {
            BlockPos blockpos1 = blockpos;

            for (int j = 0; j < i / 16; ++j) {
                blockpos1 = blockpos1.offset(randomSource.nextInt(3) - 1, (randomSource.nextInt(3) - 1) * randomSource.nextInt(3) / 2, randomSource.nextInt(3) - 1);
                if (!serverLevel.getBlockState(blockpos1.below()).is(this) || serverLevel.getBlockState(blockpos1).isCollisionShapeFullBlock(serverLevel, blockpos1)) {
                    continue label49;
                }
            }

            BlockState blockstate1 = serverLevel.getBlockState(blockpos1);
            if (blockstate1.is(blockstate.getBlock()) && randomSource.nextInt(10) == 0) {
                ((BonemealableBlock) blockstate.getBlock()).performBonemeal(serverLevel, randomSource, blockpos1, blockstate1);
            }

            if (blockstate1.isAir()) {
                Holder<PlacedFeature> holder;
                if (randomSource.nextInt(8) == 0) {
                    List<ConfiguredFeature<?, ?>> list = serverLevel.getBiome(blockpos1).value().getGenerationSettings().getFlowerFeatures();
                    if (list.isEmpty()) {
                        continue;
                    }

                    holder = ((RandomPatchConfiguration) list.get(0).config()).feature();
                } else {
                    if (optional.isEmpty()) {
                        continue;
                    }

                    holder = optional.get();
                }

                holder.value().place(serverLevel, serverLevel.getChunkSource().getGenerator(), randomSource, blockpos1);
            }
        }
    }
}
