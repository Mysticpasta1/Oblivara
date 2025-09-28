package com.mystic.oblivara.init;

import com.mystic.oblivara.Oblivara;
import com.mystic.oblivara.item.armor.luminite.LuminiteHelmet;
import com.mystic.oblivara.item.boat.DarkStarBoatItem;
import com.mystic.oblivara.item.boat.StarlightBoatItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ItemInit {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Oblivara.MODID);

    private static final Item.Properties OBLIVARA_SETTINGS = new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON);

    //Boats
    public static final RegistryObject<Item> STARLIGHT_BOAT = registerItem("starlight_boat", () -> new StarlightBoatItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> DARKSTAR_BOAT = registerItem("darkstar_boat", () -> new DarkStarBoatItem(new Item.Properties().stacksTo(1)));

    //Armor
    public static final RegistryObject<Item> LUMINITE_HELMET = registerItem("luminite_helmet", () -> new LuminiteHelmet());

    public static <T extends Item> RegistryObject<T> registerItem(String name, Supplier<T> item) {
        var register = ITEMS.register(name, item);
        CreativeMenuInit.addToMainTabItems(register);
        return register;
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
