package com.mystic.oblivara;

import com.mojang.logging.LogUtils;
import com.mystic.oblivara.init.BlockInit;
import com.mystic.oblivara.init.ItemInit;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(Oblivara.MODID)
public class Oblivara {
    public static final String MODID = "oblivara";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Oblivara(FMLJavaModLoadingContext context) {
        IEventBus bus = context.getModEventBus();
        ItemInit.register(bus);
        BlockInit.register(bus);
    }
}
