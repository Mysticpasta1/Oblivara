package com.mystic.oblivara.init;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

public class ToolInit {
    public static final Tier STARLIT = new ForgeTier(
            5,
            4062,
            10.0f,
            5.0f,
            30,
            BlockTags.NEEDS_DIAMOND_TOOL,
            () -> Ingredient.of(ItemInit.STARLIT_INGOT.get()) // repair item
    );

    public static final Tier LUMINITE = new ForgeTier(
            6,
            6093,
            12.0f,
            7.0f,
            35,
            BlockTags.NEEDS_DIAMOND_TOOL,
            () -> Ingredient.of(ItemInit.LUMINITE_INGOT.get())
    );
}