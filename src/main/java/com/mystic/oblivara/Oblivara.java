package com.mystic.oblivara;

import com.mojang.logging.LogUtils;
import com.mystic.oblivara.datagen.OblivaraProviders;
import com.mystic.oblivara.init.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Oblivara.MODID)
public class Oblivara {
    public static final String MODID = "oblivara";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Oblivara(FMLJavaModLoadingContext context) {
        IEventBus bus = context.getModEventBus();
        BlockInit.register(bus);
        ItemInit.register(bus);
        EffectInit.register(bus);
        PotionsInit.register(bus);
        CreativeMenuInit.init(bus);
        OblivaraProviders.init(bus);
    }
}
