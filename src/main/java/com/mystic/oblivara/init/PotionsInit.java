package com.mystic.oblivara.init;

import com.mystic.oblivara.Oblivara;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public final class PotionsInit {
    public static final DeferredRegister<Potion> POTIONS =
            DeferredRegister.create(ForgeRegistries.POTIONS, Oblivara.MODID);

    public static final RegistryObject<Potion> INVERTED_POTION =
            POTIONS.register("inverted_potion", () -> new Potion(new MobEffectInstance(EffectInit.INVERT_CONTROLS.get(), 3600, 1)));

    public static final RegistryObject<Potion> HYSTERIA_POTION = POTIONS.register("hysteria_potion", () -> new Potion(new MobEffectInstance(MobEffects.WEAKNESS, 3600, 1), new MobEffectInstance(MobEffects.CONFUSION, 3600, 1), new MobEffectInstance(MobEffects.DARKNESS, 3600, 1), new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 3600, 1)));
    public static final RegistryObject<Potion> SHADOW_POTION = POTIONS.register("shadow_potion", Potion::new);
    public static final RegistryObject<Potion> LEVITATION_POTION = POTIONS.register("levitation_potion", () -> new Potion(new MobEffectInstance(MobEffects.LEVITATION, 3600, 1)));

    public static void register(IEventBus bus) {
        POTIONS.register(bus);
    }
}
