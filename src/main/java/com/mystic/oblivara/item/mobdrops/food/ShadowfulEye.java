package com.mystic.oblivara.item.mobdrops.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class ShadowfulEye extends Item {
    public ShadowfulEye(Properties of) {
        super(of
                .food(new FoodProperties.Builder()
                        .fast()
                        .nutrition(2)
                        .saturationMod(0.2f)
                        .effect(() -> new MobEffectInstance(MobEffects.BLINDNESS), 0.25f)
                        .effect(() -> new MobEffectInstance(MobEffects.DARKNESS), 0.25f)
                        .build()
                )
        );
    }
}
