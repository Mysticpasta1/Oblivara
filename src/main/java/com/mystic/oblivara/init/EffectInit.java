package com.mystic.oblivara.init;

import com.mystic.oblivara.Oblivara;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class EffectInit {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, Oblivara.MODID);

    public static final RegistryObject<MobEffect> INVERT_CONTROLS =
            EFFECTS.register("invert_controls", () -> new MobEffect(MobEffectCategory.HARMFUL, 0x000000) {});

    public static void register(IEventBus bus) {
        EFFECTS.register(bus);
    }
}
