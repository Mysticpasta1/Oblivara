package com.mystic.oblivara.datagen;

import com.mystic.oblivara.Oblivara;
import com.mystic.oblivara.init.BlockInit;
import com.mystic.oblivara.init.ItemInit;
import com.mystic.oblivara.utils.BlockType;
import net.minecraft.advancements.critereon.EnchantmentPredicate;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.recipes.*;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class OblivaraProviders {
    public static void init(IEventBus bus) {
        bus.addListener(OblivaraProviders::dataGather);
    }

    public static void dataGather(GatherDataEvent event) {
        var output = event.getGenerator().getPackOutput();
        var existing = event.getExistingFileHelper();

        event.getGenerator().addProvider(true, new OblivaraMainProvider(output, existing, OblivaraBlockStateProvider::new));
        event.getGenerator().addProvider(true, new OblivaraItemModelProvider(output, existing));
        event.getGenerator().addProvider(true, new OblivaraEnglishLanguageProvider(output));

        event.getGenerator().addProvider(true, new RecipeProvider(output) {
            @Override
            protected void buildRecipes(@NotNull Consumer<FinishedRecipe> recipeOutput) {
                try {
                    SimpleCookingRecipeBuilder.smelting(Ingredient.of(ItemInit.RAW_LUMINITE.get()), RecipeCategory.BUILDING_BLOCKS, ItemInit.LUMINITE_INGOT.get(), 0.7F, 400)
                            .unlockedBy(getHasName(ItemInit.RAW_LUMINITE.get()), has(ItemInit.RAW_LUMINITE.get()))
                            .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, ItemInit.LUMINITE_INGOT.get().getDescriptionId().replace("item.oblivara.", "") + "_smelting"));

                    SimpleCookingRecipeBuilder.blasting(Ingredient.of(ItemInit.RAW_LUMINITE.get()), RecipeCategory.BUILDING_BLOCKS, ItemInit.LUMINITE_INGOT.get(), 0.7F, 200)
                            .unlockedBy(getHasName(ItemInit.RAW_LUMINITE.get()), has(ItemInit.RAW_LUMINITE.get()))
                            .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, ItemInit.LUMINITE_INGOT.get().getDescriptionId().replace("item.oblivara.", "") + "_blasting"));
                } catch (Exception ignored) {}

                try {
                    SimpleCookingRecipeBuilder.smelting(Ingredient.of(ItemInit.RAW_STARLIT.get()), RecipeCategory.BUILDING_BLOCKS, ItemInit.STARLIT_INGOT.get(), 0.7F, 400)
                            .unlockedBy(getHasName(ItemInit.RAW_STARLIT.get()), has(ItemInit.RAW_STARLIT.get()))
                            .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, ItemInit.STARLIT_INGOT.get().getDescriptionId().replace("item.oblivara.", "") + "_smelting"));

                    SimpleCookingRecipeBuilder.blasting(Ingredient.of(ItemInit.RAW_STARLIT.get()), RecipeCategory.BUILDING_BLOCKS, ItemInit.STARLIT_INGOT.get(), 0.7F, 200)
                            .unlockedBy(getHasName(ItemInit.RAW_STARLIT.get()), has(ItemInit.RAW_STARLIT.get()))
                            .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, ItemInit.STARLIT_INGOT.get().getDescriptionId().replace("item.oblivara.", "") + "_blasting"));
                } catch (Exception ignored) {}

                try {
                    ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, BlockInit.RAW_LUMINITE.block().get(), 1)
                            .pattern("###")
                            .pattern("###")
                            .pattern("###")
                            .define('#', ItemInit.RAW_LUMINITE.get())
                            .unlockedBy(getHasName(ItemInit.RAW_LUMINITE.get()), has(ItemInit.RAW_LUMINITE.get()))
                            .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, BlockInit.RAW_LUMINITE.block().get().getDescriptionId().replace("block.oblivara.", "") + "_recipe"));
                } catch (Exception ignored) {}

                Stream.of(
                        BlockInit.STARLIGHT_PLANKS,
                        BlockInit.DARKSTAR_PLANKS,
                        BlockInit.BLOOMSTONE,
                        BlockInit.COBBLED_BLOOMSTONE,
                        BlockInit.CHISELED_BLOOMSTONE,
                        BlockInit.POLISHED_BLOOMSTONE,
                        BlockInit.CRACKED_BLOOMSTONE,
                        BlockInit.STARLIT,
                        BlockInit.RAW_STARLIT,
                        BlockInit.LUMINITE,
                        BlockInit.RAW_LUMINITE
                ).forEach(bt -> {
                    try {
                        if (bt != null) registerWood(bt, recipeOutput);
                    } catch (Exception ignored) {}
                });
            }

            private void registerWood(BlockType blockType, Consumer<FinishedRecipe> recipeOutput) {
                try {
                    if (blockType.button() != null) {
                        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, blockType.button().get())
                                .requires(blockType.block().get())
                                .unlockedBy(getHasName(blockType.block().get()), has(blockType.block().get()))
                                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, blockType.button().get().getDescriptionId().replace("block.oblivara.", "") + "_recipe"));
                    }
                } catch (Exception ignored) {}
                try {
                    if (blockType.door() != null) {
                        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, blockType.door().get(), 3)
                                .pattern("##")
                                .pattern("##")
                                .pattern("##")
                                .define('#', blockType.block().get())
                                .unlockedBy(getHasName(blockType.block().get()), has(blockType.block().get()))
                                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, blockType.door().get().getDescriptionId().replace("block.oblivara.", "") + "_recipe"));
                    }
                } catch (Exception ignored) {}
                try {
                    if (blockType.trapDoor() != null) {
                        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, blockType.trapDoor().get(), 2)
                                .pattern("###")
                                .pattern("###")
                                .define('#', blockType.block().get())
                                .unlockedBy(getHasName(blockType.block().get()), has(blockType.block().get()))
                                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, blockType.trapDoor().get().getDescriptionId().replace("block.oblivara.", "") + "_recipe"));
                    }
                } catch (Exception ignored) {}
                try {
                    if (blockType.slab() != null) {
                        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, blockType.slab().get(), 2)
                                .pattern("###")
                                .define('#', blockType.block().get())
                                .unlockedBy(getHasName(blockType.block().get()), has(blockType.block().get()))
                                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, blockType.slab().get().getDescriptionId().replace("block.oblivara.", "") + "_recipe"));
                    }
                } catch (Exception ignored) {}
                try {
                    if (blockType.stairs() != null) {
                        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, blockType.stairs().get(), 4)
                                .pattern("#  ")
                                .pattern("## ")
                                .pattern("###")
                                .define('#', blockType.block().get())
                                .unlockedBy(getHasName(blockType.block().get()), has(blockType.block().get()))
                                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, blockType.stairs().get().getDescriptionId().replace("block.oblivara.", "") + "_recipe"));
                    }
                } catch (Exception ignored) {}
                try {
                    if (blockType.fence() != null) {
                        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, blockType.fence().get(), 3)
                                .pattern("#W#")
                                .pattern("#W#")
                                .define('W', Items.STICK)
                                .define('#', blockType.block().get())
                                .unlockedBy(getHasName(blockType.block().get()), has(blockType.block().get()))
                                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, blockType.fence().get().getDescriptionId().replace("block.oblivara.", "") + "_recipe"));
                    }
                } catch (Exception ignored) {}
                try {
                    if (blockType.wall() != null) {
                        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, blockType.wall().get(), 6)
                                .pattern("###")
                                .pattern("###")
                                .define('#', blockType.block().get())
                                .unlockedBy(getHasName(blockType.block().get()), has(blockType.block().get()))
                                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, blockType.wall().get().getDescriptionId().replace("block.oblivara.", "") + "_recipe"));
                    }
                } catch (Exception ignored) {}
                try {
                    if (blockType.fence() != null) {
                        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, blockType.fence().get(), 3)
                                .pattern("#W#")
                                .pattern("#W#")
                                .define('W', Items.STICK)
                                .define('#', blockType.block().get())
                                .unlockedBy(getHasName(blockType.block().get()), has(blockType.block().get()))
                                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, blockType.fence().get().getDescriptionId().replace("block.oblivara.", "") + "_recipe"));
                    }
                } catch (Exception ignored) {}
                try {
                    if (blockType.fenceGate() != null) {
                        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, blockType.fenceGate().get(), 1)
                                .pattern("#W#")
                                .pattern("#W#")
                                .define('W', Items.STICK)
                                .define('#', blockType.block().get())
                                .unlockedBy(getHasName(blockType.block().get()), has(blockType.block().get()))
                                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, blockType.fenceGate().get().getDescriptionId().replace("block.oblivara.", "") + "_recipe"));
                    }
                } catch (Exception ignored) {}
                try {
                    if (blockType.pressurePlate() != null) {
                        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, blockType.pressurePlate().get(), 1)
                                .pattern("##")
                                .define('#', blockType.block().get())
                                .unlockedBy(getHasName(blockType.block().get()), has(blockType.block().get()))
                                .save(recipeOutput, ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, blockType.pressurePlate().get().getDescriptionId().replace("block.oblivara.", "") + "_recipe"));
                    }
                } catch (Exception ignored) {}
            }
        });

        LootTableProvider.SubProviderEntry lootTableProvider = new LootTableProvider.SubProviderEntry(() -> (p_249643_) -> {
            BiConsumer<ResourceLocation, LootTable.Builder> builder = p_249643_;

            try {
                dropItemFromBlock(BlockInit.STARLIT_ORE.get(), ItemInit.RAW_STARLIT.get(), builder);
            } catch (Exception ignored) {}
            try {
                dropItemFromBlock(BlockInit.LUMINITE_ORE.get(), ItemInit.RAW_LUMINITE.get(), builder);
            } catch (Exception ignored) {}
            try { dropSelfIfSilkTouched(BlockInit.STARLIGHT_LOG.get(), builder); } catch (Exception ignored) {}
            try { dropSelfIfSilkTouched(BlockInit.STRIPPED_STARLIGHT_LOG.get(), builder); } catch (Exception ignored) {}
            try { dropSelfIfSilkTouched(BlockInit.DARKSTAR_LOG.get(), builder); } catch (Exception ignored) {}
            try { dropSelfIfSilkTouched(BlockInit.STRIPPED_DARKSTAR_LOG.get(), builder); } catch (Exception ignored) {}
            try { dropLeaves(BlockInit.STARLIGHT_LEAVES.get(), BlockInit.STARLIGHT_SAPLING.get(), builder); } catch (Exception ignored) {}
            try { dropLeaves(BlockInit.DARK_STAR_LEAVES.get(), BlockInit.DARKSTAR_SAPLING.get(), builder); } catch (Exception ignored) {}
            Stream.of(
                    BlockInit.STARLIGHT_WOOD.get(), BlockInit.STRIPPED_STARLIGHT_WOOD.get(),
                    BlockInit.DARKSTAR_WOOD.get(), BlockInit.STRIPPED_DARKSTAR_WOOD.get()
            ).forEach(b -> {
                try { dropSelf(b, builder); } catch (Exception ignored) {}
            });
            
            Stream.of(
                    getIfPresent(BlockInit.STARLIGHT_PLANKS, BlockType::slab),
                    getIfPresent(BlockInit.STARLIGHT_PLANKS, BlockType::stairs),
                    getIfPresent(BlockInit.STARLIGHT_PLANKS, BlockType::wall),
                    getIfPresent(BlockInit.STARLIGHT_PLANKS, BlockType::fence),
                    getIfPresent(BlockInit.STARLIGHT_PLANKS, BlockType::fenceGate),

                    getIfPresent(BlockInit.DARKSTAR_PLANKS, BlockType::slab),
                    getIfPresent(BlockInit.DARKSTAR_PLANKS, BlockType::stairs),
                    getIfPresent(BlockInit.DARKSTAR_PLANKS, BlockType::wall),
                    getIfPresent(BlockInit.DARKSTAR_PLANKS, BlockType::fence),
                    getIfPresent(BlockInit.DARKSTAR_PLANKS, BlockType::fenceGate)
            ).filter(Objects::nonNull).forEach(b -> {
                try { dropSelf(b, builder); } catch (Exception ignored) {}
            });
            
            Stream.of(
                    BlockInit.STARCAP_SHROOM.get(), BlockInit.STARCAP_SHROOM_BLOCK.get(), BlockInit.STARCAP_SHROOM_TOP.get(),
                    BlockInit.STRIPPED_STARCAP_SHROOM_BLOCK.get(), BlockInit.STRIPPED_STARCAP_SHROOM_TOP.get(),
                    BlockInit.VOID_BERRIES.get(), BlockInit.VOID_FERN.get(), BlockInit.VOID_PETAL.get(),
                    BlockInit.EPHYRA.get(), BlockInit.EPHYRA_BLOOM.get(), BlockInit.EPHYRA_GRASS.get(),
                    BlockInit.EPHYRA_TALL_GRASS.get(), BlockInit.EPHYRA_SPROUT.get(),
                    BlockInit.GLOWING_EPHYRA_GRASS.get(), BlockInit.GLOWING_EPHYRA_TALL_GRASS.get()
            ).forEach(b -> {
                try { dropSelf(b, builder); } catch (Exception ignored) {}
            });
            
            Stream.of(
                    BlockInit.STARLIT_LANTERN.get(), BlockInit.STARLIT_CHAIN.get(), BlockInit.STARLIT_BARS.get(),
                    BlockInit.LUMINITE_LANTERN.get(), BlockInit.LUMINITE_CHAIN.get(), BlockInit.LUMINITE_BARS.get(),
                    BlockInit.STARLIT_TORCH.get(), BlockInit.STARLIT_WALL_TORCH.get(),
                    BlockInit.LUMINITE_TORCH.get(), BlockInit.LUMINITE_WALL_TORCH.get()
            ).filter(Objects::nonNull).forEach(b -> {
                try { dropSelf(b, builder); } catch (Exception ignored) {}
            });
            
            try {
                var bloom = BlockInit.BLOOMSTONE.block();
                if (bloom != null) dropSelf(bloom.get(), builder);
            } catch (Exception ignored) {}
            try {
                var cobbled = BlockInit.COBBLED_BLOOMSTONE.block();
                if (cobbled != null) dropSelf(cobbled.get(), builder);
            } catch (Exception ignored) {}
            
        }, LootContextParamSets.BLOCK);
        
        event.getGenerator().addProvider(true, new LootTableProvider(output, Set.of(), List.of()) {
            @Override
            public @NotNull List<SubProviderEntry> getTables() {
                return List.of(lootTableProvider);
            }
        });

        // --- Block tags ---
        BlockTagsProvider blockTagsProvider = new BlockTagsProvider(output, event.getLookupProvider(), Oblivara.MODID, event.getExistingFileHelper()) {
            @Override
            protected void addTags(HolderLookup.@NotNull Provider pProvider) {
                Stream.of(
                        tryGetBase(BlockInit.STARLIT),
                        tryGetBase(BlockInit.RAW_STARLIT),
                        tryGetBase(BlockInit.LUMINITE),
                        tryGetBase(BlockInit.RAW_LUMINITE),
                        BlockInit.STARLIT_ORE.get(),
                        BlockInit.LUMINITE_ORE.get(),
                        tryGetBaseOrNull(BlockInit.BLOOMSTONE)
                ).filter(Objects::nonNull).forEach(b -> this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(b));
                Stream.of(
                        BlockInit.STARLIGHT_LOG.get(), BlockInit.STRIPPED_STARLIGHT_LOG.get(), BlockInit.STARLIGHT_WOOD.get(),
                        BlockInit.DARKSTAR_LOG.get(), BlockInit.STRIPPED_DARKSTAR_LOG.get(), BlockInit.DARKSTAR_WOOD.get()
                ).filter(Objects::nonNull).forEach(b -> this.tag(BlockTags.MINEABLE_WITH_AXE).add(b));

                tag(BlockTags.PLANKS).add(BlockInit.STARLIGHT_PLANKS.block().get());
                tag(BlockTags.PLANKS).add(BlockInit.DARKSTAR_PLANKS.block().get());
                tag(BlockTags.LEAVES).add(BlockInit.STARLIGHT_LEAVES.get());
                tag(BlockTags.LEAVES).add(BlockInit.DARK_STAR_LEAVES.get());
                tag(BlockTags.LOGS).add(BlockInit.STARLIGHT_LOG.get());
                tag(BlockTags.LOGS).add(BlockInit.DARKSTAR_LOG.get());
                tag(BlockTags.create(ResourceLocation.fromNamespaceAndPath("forge", "ores"))).add(BlockInit.STARLIT_ORE.get());
                tag(BlockTags.create(ResourceLocation.fromNamespaceAndPath("forge", "ores"))).add(BlockInit.LUMINITE_ORE.get());
                var decorativeTag = BlockTags.create(ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, "decorative"));
                Optional.of(BlockInit.STARLIT_LANTERN.get()).ifPresent(b -> this.tag(decorativeTag).add(b));
                Optional.of(BlockInit.LUMINITE_LANTERN.get()).ifPresent(b -> this.tag(decorativeTag).add(b));
            }
        };

        event.getGenerator().addProvider(true, blockTagsProvider);
        event.getGenerator().addProvider(true, new ItemTagsProvider(output, event.getLookupProvider(), blockTagsProvider.contentsGetter(), Oblivara.MODID, event.getExistingFileHelper()) {
            @Override
            protected void addTags(HolderLookup.@NotNull Provider pProvider) {
                tag(ItemTags.PLANKS).add(Item.byBlock(BlockInit.STARLIGHT_PLANKS.block().get()));
                tag(ItemTags.PLANKS).add(Item.byBlock(BlockInit.DARKSTAR_PLANKS.block().get()));
                assert ItemInit.LUMINITE_INGOT.getId() != null;
                this.tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", "ingots")))
                        .addOptional(ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, ItemInit.LUMINITE_INGOT.getId().getPath()));
                try { this.tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", "ingots"))).add(ItemInit.LUMINITE_INGOT.get()); } catch (Exception ignored) {}
                try { this.tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", "ingots"))).add(ItemInit.STARLIT_INGOT.get()); } catch (Exception ignored) {}
                try { this.tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", "raw_materials"))).add(ItemInit.RAW_LUMINITE.get()); } catch (Exception ignored) {}
                try { this.tag(ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", "raw_materials"))).add(ItemInit.RAW_STARLIT.get()); } catch (Exception ignored) {}
            }
        });
    }

    // Utility helpers used by loot table generation (copied and slightly adapted from your original)
    private static void dropSelfIfSilkTouched(Block block, BiConsumer<ResourceLocation, LootTable.Builder> builder) {
        builder.accept(block.getLootTable(), LootTable.lootTable().withPool(LootPool.lootPool().add(LootItem.lootTableItem(block).when(MatchTool.toolMatches(
                ItemPredicate.Builder.item().hasEnchantment(new EnchantmentPredicate(Enchantments.SILK_TOUCH, MinMaxBounds.Ints.ANY))
        )))));
    }

    private static void dropSelfIfSilkTouchedOrItem(Block block, Item item, BiConsumer<ResourceLocation, LootTable.Builder> builder) {
        builder.accept(block.getLootTable(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .add(LootItem.lootTableItem(block).when(MatchTool.toolMatches(
                                ItemPredicate.Builder.item().hasEnchantment(new EnchantmentPredicate(Enchantments.SILK_TOUCH, MinMaxBounds.Ints.ANY)))))
                        .add(LootItem.lootTableItem(item).when(ExplosionCondition.survivesExplosion()))));
    }

    private static void dropLeaves(Block leavesBlock, Block saplingBlock, BiConsumer<ResourceLocation, LootTable.Builder> builder) {
        // Leaves: silk touch -> block; otherwise chance to drop sapling and sticks (simplified)
        builder.accept(leavesBlock.getLootTable(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .add(LootItem.lootTableItem(leavesBlock).when(MatchTool.toolMatches(
                                ItemPredicate.Builder.item().hasEnchantment(new EnchantmentPredicate(Enchantments.SILK_TOUCH, MinMaxBounds.Ints.ANY))))))
                .withPool(LootPool.lootPool()
                        .add(LootItem.lootTableItem(saplingBlock).when(ExplosionCondition.survivesExplosion()))
                        .add(LootItem.lootTableItem(Items.STICK).when(ExplosionCondition.survivesExplosion()))));
    }

    private static void dropSelf(Block block, BiConsumer<ResourceLocation, LootTable.Builder> builder) {
        builder.accept(block.getLootTable(), LootTable.lootTable()
                .withPool(LootPool.lootPool().add(LootItem.lootTableItem(block).when(ExplosionCondition.survivesExplosion())).add(LootItem.lootTableItem(block))));
    }

    private static void dropItemFromBlock(Block block, Item item, BiConsumer<ResourceLocation, LootTable.Builder> builder) {
        builder.accept(block.getLootTable(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .add(LootItem.lootTableItem(item).when(ExplosionCondition.survivesExplosion())).add(LootItem.lootTableItem(item))));
    }

    private static void dropAlternativeBlock(Block block, Block block2, BiConsumer<ResourceLocation, LootTable.Builder> builder) {
        builder.accept(block.getLootTable(), LootTable.lootTable()
                .withPool(LootPool.lootPool().add(LootItem.lootTableItem(block2).when(ExplosionCondition.survivesExplosion())).add(LootItem.lootTableItem(block2))));
    }

    // Small reflection-like safe fetch helpers for BlockType / Registry access used above
    private static <T> T getIfPresent(BlockType type, java.util.function.Function<BlockType, RegistryObject<T>> extractor) {
        try {
            if (type == null) return null;
            var ro = extractor.apply(type);
            return ro == null ? null : ro.get();
        } catch (Exception e) {
            return null;
        }
    }

    private static Block tryGetBase(BlockType type) {
        try {
            if (type == null) return null;
            var base = type.block();
            if (base == null) return null;
            return base.get();
        } catch (Exception e) {
            return null;
        }
    }

    private static Block tryGetBaseOrNull(BlockType type) {
        return tryGetBase(type);
    }
}
