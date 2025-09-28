package com.mystic.oblivara.item.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class VoidBerryFood extends Item {
    public VoidBerryFood(Item.Properties of) {
        super(of
                .food(new FoodProperties.Builder()
                        .fast()
                        .nutrition(1)
                        .saturationMod(0.3f)
                        .effect(() -> new MobEffectInstance(MobEffects.GLOWING), 1)
                        .build()
                )
        );
    }
}
