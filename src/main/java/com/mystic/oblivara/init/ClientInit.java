package com.mystic.oblivara.init;

import com.mojang.blaze3d.platform.InputConstants;
import com.mystic.oblivara.Oblivara;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

import java.util.stream.Stream;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, modid = Oblivara.MODID)
public class ClientInit {

    @SubscribeEvent
    public static void clientInit(FMLClientSetupEvent event) {
        registerBlockRenderLayers(RenderType.cutout(), BlockInit.STARLIGHT_LEAVES.get());
    }

    private static void registerBlockRenderLayers(RenderType layer, Block... blocks) {
        Stream.of(blocks).forEach(block -> ItemBlockRenderTypes.setRenderLayer(block, layer));
    }


    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;
        LocalPlayer player = mc.player;

        if (!player.hasEffect(EffectInit.INVERT_CONTROLS.get())) {
            return;
        }

        long window = mc.getWindow().getWindow();
        Options options = mc.options;

        try {
            boolean physicalForward = InputConstants.isKeyDown(window, options.keyUp.getKey().getValue());
            boolean physicalBack    = InputConstants.isKeyDown(window, options.keyDown.getKey().getValue());
            boolean physicalLeft    = InputConstants.isKeyDown(window, options.keyLeft.getKey().getValue());
            boolean physicalRight   = InputConstants.isKeyDown(window, options.keyRight.getKey().getValue());
            boolean physicalJump    = InputConstants.isKeyDown(window, options.keyJump.getKey().getValue());

            boolean physicalSneak = false;
            try {
                physicalSneak = InputConstants.isKeyDown(window, options.keyShift.getKey().getValue());
            } catch (Throwable t) {
                try {
                    physicalSneak = InputConstants.isKeyDown(window, options.keySprint.getKey().getValue());
                } catch (Throwable ignored) {}
            }

            // Invert:
            options.keyUp.setDown(physicalBack);
            options.keyDown.setDown(physicalForward);
            options.keyLeft.setDown(physicalRight);
            options.keyRight.setDown(physicalLeft);
            options.keyJump.setDown(physicalSneak);
            try {
                options.keyShift.setDown(physicalJump);
            } catch (Throwable t) {
                try {
                    options.keySprint.setDown(physicalJump);
                } catch (Throwable ignored) {}
            }
        } catch (Throwable t) {
            Oblivara.LOGGER.warn("Input inversion failed (API mismatch?). Exception: ", t);
        }
    }
}
