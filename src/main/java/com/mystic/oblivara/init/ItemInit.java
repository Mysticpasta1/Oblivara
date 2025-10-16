package com.mystic.oblivara.init;

import com.mystic.oblivara.Oblivara;
import com.mystic.oblivara.item.LuminiteUpgradeTemplate;
import com.mystic.oblivara.item.StarlitUpgradeTemplate;
import com.mystic.oblivara.item.armor.luminite.LuminiteBoots;
import com.mystic.oblivara.item.armor.luminite.LuminiteChestplate;
import com.mystic.oblivara.item.armor.luminite.LuminiteHelmet;
import com.mystic.oblivara.item.armor.luminite.LuminiteLeggings;
import com.mystic.oblivara.item.armor.starlit.StarlitBoots;
import com.mystic.oblivara.item.armor.starlit.StarlitChestplate;
import com.mystic.oblivara.item.armor.starlit.StarlitHelmet;
import com.mystic.oblivara.item.armor.starlit.StarlitLeggings;
import com.mystic.oblivara.item.boat.DarkStarBoatItem;
import com.mystic.oblivara.item.boat.StarlightBoatItem;
import com.mystic.oblivara.item.food.HysteriaFruit;
import com.mystic.oblivara.item.food.VoidBerryFood;
import com.mystic.oblivara.item.luminite.LuminiteIngot;
import com.mystic.oblivara.item.luminite.RawLuminite;
import com.mystic.oblivara.item.mobdrops.food.ShadowSlimeBalls;
import com.mystic.oblivara.item.mobdrops.food.ShadowfulEye;
import com.mystic.oblivara.item.starlit.RawStarlit;
import com.mystic.oblivara.item.starlit.StarlitIngot;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ItemInit {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Oblivara.MODID);

    private static final Item.Properties OBLIVARA_SETTINGS = new Item.Properties().stacksTo(1).rarity(Rarity.RARE);

    //Ingots
    public static final RegistryObject<Item> LUMINITE_INGOT = registerItem("luminite_ingot", () -> new LuminiteIngot(new Item.Properties()));
    public static final RegistryObject<Item> STARLIT_INGOT = registerItem("starlit_ingot", () -> new StarlitIngot(new Item.Properties()));

    //Food
    public static final RegistryObject<Item> HYSTERIA_FRUIT = registerItem("hysteria_fruit", () -> new HysteriaFruit(new Item.Properties()));
    public static final RegistryObject<Item> VOIDBERRY = registerItem("voidberry", () -> new VoidBerryFood(new Item.Properties()));
    public static final RegistryObject<Item> SHADOWFUL_EYE = registerItem("shadowful_eye", () -> new ShadowfulEye(new Item.Properties()));
    public static final RegistryObject<Item> SHADOW_SLIME_BALLS = registerItem("shadow_slime_balls", () -> new ShadowSlimeBalls(new Item.Properties()));

    //Raw Ingots
    public static final RegistryObject<Item> RAW_LUMINITE = registerItem("raw_luminite", () -> new RawLuminite(new Item.Properties()));
    public static final RegistryObject<Item> RAW_STARLIT = registerItem("raw_starlit", () -> new RawStarlit(new Item.Properties()));

    //Boats
    public static final RegistryObject<Item> STARLIGHT_BOAT = registerItem("starlight_boat", () -> new StarlightBoatItem(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> DARKSTAR_BOAT = registerItem("darkstar_boat", () -> new DarkStarBoatItem(new Item.Properties().stacksTo(1)));

    //Luminite Armor
    public static final RegistryObject<Item> LUMINITE_HELMET = registerItem("luminite_helmet", () -> new LuminiteHelmet(ArmorInit.LUMINITE_ARMOR_MATERIAL, OBLIVARA_SETTINGS));
    public static final RegistryObject<Item> LUMINITE_CHESTPLATE = registerItem("luminite_chestplate", () -> new LuminiteChestplate(ArmorInit.LUMINITE_ARMOR_MATERIAL, OBLIVARA_SETTINGS));
    public static final RegistryObject<Item> LUMINITE_LEGGINGS = registerItem("luminite_leggings", () -> new LuminiteLeggings(ArmorInit.LUMINITE_ARMOR_MATERIAL, OBLIVARA_SETTINGS));
    public static final RegistryObject<Item> LUMINITE_BOOTS = registerItem("luminite_boots", () -> new LuminiteBoots(ArmorInit.LUMINITE_ARMOR_MATERIAL, OBLIVARA_SETTINGS));

    //Starlit Armor
    public static final RegistryObject<Item> STARLIT_HELMET = registerItem("starlit_helmet", () -> new StarlitHelmet(ArmorInit.STARLIT_ARMOR_MATERIAL, OBLIVARA_SETTINGS));
    public static final RegistryObject<Item> STARLIT_CHESTPLATE = registerItem("starlit_chestplate", () -> new StarlitChestplate(ArmorInit.STARLIT_ARMOR_MATERIAL, OBLIVARA_SETTINGS));
    public static final RegistryObject<Item> STARLIT_LEGGINGS = registerItem("starlit_leggings", () -> new StarlitLeggings(ArmorInit.STARLIT_ARMOR_MATERIAL, OBLIVARA_SETTINGS));
    public static final RegistryObject<Item> STARLIT_BOOTS = registerItem("starlit_boots", () -> new StarlitBoots(ArmorInit.STARLIT_ARMOR_MATERIAL, OBLIVARA_SETTINGS));

    //Starlit Tools/Weapons
    public static final RegistryObject<Item> STARLIT_SWORD =
            registerItem("starlit_sword",
                    () -> new SwordItem(ToolInit.STARLIT, 8, -2.2f, new Item.Properties()));

    public static final RegistryObject<Item> STARLIT_PICKAXE =
            registerItem("starlit_pickaxe", () -> new PickaxeItem(ToolInit.STARLIT, 2, -2.8f, new Item.Properties()));

    public static final RegistryObject<Item> STARLIT_AXE =
            registerItem("starlit_axe", () -> new AxeItem(ToolInit.STARLIT, 10.0f, -3.0f, new Item.Properties()));

    public static final RegistryObject<Item> STARLIT_SHOVEL =
            registerItem("starlit_shovel", () -> new ShovelItem(ToolInit.STARLIT, 1.5f, -3.0f, new Item.Properties()));

    public static final RegistryObject<Item> STARLIT_HOE =
            registerItem("starlit_hoe", () -> new HoeItem(ToolInit.STARLIT, -1, -2.8f, new Item.Properties()));

    //Luminite Tools/Weapons
    public static final RegistryObject<Item> LUMINITE_SWORD =
            registerItem("luminite_sword", () -> new SwordItem(ToolInit.LUMINITE, 10, -2.0f, new Item.Properties()));

    public static final RegistryObject<Item> LUMINITE_PICKAXE =
            registerItem("luminite_pickaxe", () -> new PickaxeItem(ToolInit.LUMINITE, 3, -2.6f, new Item.Properties()));

    public static final RegistryObject<Item> LUMINITE_AXE =
            registerItem("luminite_axe", () -> new AxeItem(ToolInit.LUMINITE, 12.0f, -2.8f, new Item.Properties()));

    public static final RegistryObject<Item> LUMINITE_SHOVEL =
            registerItem("luminite_shovel", () -> new ShovelItem(ToolInit.LUMINITE, 2.0f, -2.8f, new Item.Properties()));

    public static final RegistryObject<Item> LUMINITE_HOE =
            registerItem("luminite_hoe", () -> new HoeItem(ToolInit.LUMINITE, 0, -2.6f, new Item.Properties()));

    //Upgrade Templates
    public static final RegistryObject<Item> LUMINITE_UPGRADE_TEMPLATE = registerItem("luminite_upgrade_template", () -> new LuminiteUpgradeTemplate(new Item.Properties()));
    public static final RegistryObject<Item> STARLIT_UPGRADE_TEMPLATE = registerItem("starlit_upgrade_template", () -> new StarlitUpgradeTemplate(new Item.Properties()));

    public static <T extends Item> RegistryObject<T> registerItem(String name, Supplier<T> item) {
        var register = ITEMS.register(name, item);
        CreativeMenuInit.addToMainTabItems(register);
        return register;
    }

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
