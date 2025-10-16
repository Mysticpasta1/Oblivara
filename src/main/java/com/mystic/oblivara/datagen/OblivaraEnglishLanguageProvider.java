
package com.mystic.oblivara.datagen;

import com.mystic.oblivara.Oblivara;
import com.mystic.oblivara.init.BlockInit;
import com.mystic.oblivara.init.CreativeMenuInit;
import com.mystic.oblivara.init.ItemInit;
import com.mystic.oblivara.utils.BlockType;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.registries.RegistryObject;
import org.apache.commons.lang3.text.WordUtils;

public class OblivaraEnglishLanguageProvider extends LanguageProvider {
    public OblivaraEnglishLanguageProvider(PackOutput generator) {
        super(generator, Oblivara.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add(CreativeMenuInit.MAIN.toString(), "Oblivara");
        addBlocksFromType(BlockInit.STARLIGHT_PLANKS, "Starlight", true);
        addBlocksFromType(BlockInit.DARKSTAR_PLANKS, "Darkstar", true);
        addBlocksFromType(BlockInit.BLOOMSTONE, "Bloomstone", false);
        addBlocksFromType(BlockInit.COBBLED_BLOOMSTONE, "Cobbled Bloomstone", false);
        addBlocksFromType(BlockInit.CHISELED_BLOOMSTONE, "Chiseled Bloomstone", false);
        addBlocksFromType(BlockInit.POLISHED_BLOOMSTONE, "Polished Bloomstone", false);
        addBlocksFromType(BlockInit.CRACKED_BLOOMSTONE, "Cracked Bloomstone", false);
        addBlocksFromType(BlockInit.STARLIT, "Starlit", false);
        addBlocksFromType(BlockInit.RAW_STARLIT, "Raw Starlit", false);
        addBlocksFromType(BlockInit.LUMINITE, "Luminite", false);
        addBlocksFromType(BlockInit.RAW_LUMINITE, "Raw Luminite", false);
        addBlock(BlockInit.STARLIGHT_LEAVES);
        addBlock(BlockInit.STARLIGHT_LOG);
        addBlock(BlockInit.STRIPPED_STARLIGHT_LOG);
        addBlock(BlockInit.STARLIGHT_WOOD);
        addBlock(BlockInit.STRIPPED_STARLIGHT_WOOD);
        addBlock(BlockInit.STARLIGHT_SAPLING);
        addBlock(BlockInit.STARLIGHT_SIGN);
        addBlock(BlockInit.STARLIGHT_WALL_SIGN);
        addBlock(BlockInit.STARLIGHT_HANGING_SIGN);
        addBlock(BlockInit.STARLIGHT_WALL_HANGING_SIGN);
        addBlock(BlockInit.DARK_STAR_LEAVES);
        addBlock(BlockInit.DARKSTAR_LOG);
        addBlock(BlockInit.STRIPPED_DARKSTAR_LOG);
        addBlock(BlockInit.DARKSTAR_WOOD);
        addBlock(BlockInit.STRIPPED_DARKSTAR_WOOD);
        addBlock(BlockInit.DARKSTAR_SAPLING);
        addBlock(BlockInit.DARKSTAR_SIGN);
        addBlock(BlockInit.DARKSTAR_WALL_SIGN);
        addBlock(BlockInit.DARKSTAR_HANGING_SIGN);
        addBlock(BlockInit.DARKSTAR_WALL_HANGING_SIGN);
        addBlock(BlockInit.STARCAP_SHROOM);
        addBlock(BlockInit.STARCAP_SHROOM_BLOCK);
        addBlock(BlockInit.STARCAP_SHROOM_TOP);
        addBlock(BlockInit.STRIPPED_STARCAP_SHROOM_BLOCK);
        addBlock(BlockInit.STRIPPED_STARCAP_SHROOM_TOP);
        addBlock(BlockInit.VOID_BERRIES);
        addBlock(BlockInit.VOID_FERN);
        addBlock(BlockInit.VOID_PETAL);
        addBlock(BlockInit.EPHYRA);
        addBlock(BlockInit.EPHYRA_BLOOM);
        addBlock(BlockInit.EPHYRA_GRASS);
        addBlock(BlockInit.EPHYRA_TALL_GRASS);
        addBlock(BlockInit.EPHYRA_SPROUT);
        addBlock(BlockInit.GLOWING_EPHYRA_GRASS);
        addBlock(BlockInit.GLOWING_EPHYRA_TALL_GRASS);
        addBlock(BlockInit.STARLIT_ORE);
        addBlock(BlockInit.STARLIT_TORCH);
        addBlock(BlockInit.STARLIT_WALL_TORCH);
        addBlock(BlockInit.STARLIT_LANTERN);
        addBlock(BlockInit.STARLIT_CHAIN);
        addBlock(BlockInit.STARLIT_BARS);
        addBlock(BlockInit.LUMINITE_ORE);
        addBlock(BlockInit.LUMINITE_TORCH);
        addBlock(BlockInit.LUMINITE_WALL_TORCH);
        addBlock(BlockInit.LUMINITE_LANTERN);
        addBlock(BlockInit.LUMINITE_CHAIN);
        addBlock(BlockInit.LUMINITE_BARS);
        addItem(ItemInit.LUMINITE_INGOT);
        addItem(ItemInit.STARLIT_INGOT);
        addItem(ItemInit.HYSTERIA_FRUIT);
        addItem(ItemInit.VOIDBERRY);
        addItem(ItemInit.SHADOWFUL_EYE);
        addItem(ItemInit.SHADOW_SLIME_BALLS);
        addItem(ItemInit.RAW_LUMINITE);
        addItem(ItemInit.RAW_STARLIT);
        addItem(ItemInit.STARLIGHT_BOAT);
        addItem(ItemInit.DARKSTAR_BOAT);
        addItem(ItemInit.LUMINITE_HELMET);
        addItem(ItemInit.LUMINITE_CHESTPLATE);
        addItem(ItemInit.LUMINITE_LEGGINGS);
        addItem(ItemInit.LUMINITE_BOOTS);
        addItem(ItemInit.STARLIT_HELMET);
        addItem(ItemInit.STARLIT_CHESTPLATE);
        addItem(ItemInit.STARLIT_LEGGINGS);
        addItem(ItemInit.STARLIT_BOOTS);
        addItem(ItemInit.STARLIT_SWORD);
        addItem(ItemInit.STARLIT_PICKAXE);
        addItem(ItemInit.STARLIT_AXE);
        addItem(ItemInit.STARLIT_SHOVEL);
        addItem(ItemInit.STARLIT_HOE);
        addItem(ItemInit.LUMINITE_SWORD);
        addItem(ItemInit.LUMINITE_PICKAXE);
        addItem(ItemInit.LUMINITE_AXE);
        addItem(ItemInit.LUMINITE_SHOVEL);
        addItem(ItemInit.LUMINITE_HOE);
        addItem(ItemInit.LUMINITE_UPGRADE_TEMPLATE);
        addItem(ItemInit.STARLIT_UPGRADE_TEMPLATE);
    }

    private void addBlocksFromType(BlockType type, String base, boolean isWood) {
        addBlock(type.block(), base + (isWood ? " Planks" : ""));
        if(type.door() != null) addBlock(type.door(), base + " Door");
        if(type.button() != null) addBlock(type.button(), base + " Button");
        if(type.slab() != null) addBlock(type.slab(), base + " Slab");
        if(type.stairs() != null) addBlock(type.stairs(), base + " Stairs");
        if(type.fence() != null) addBlock(type.fence(), base + " Fence");
        if(type.fenceGate() != null) addBlock(type.fenceGate(), base + " Fence Gate");
        if(type.pressurePlate() != null) addBlock(type.pressurePlate(), base + " Pressure Plate");
        if(type.trapDoor() != null) addBlock(type.trapDoor(), base + " Trapdoor");
        if(type.wall() != null) addBlock(type.wall(), base + " Wall");
    }

    private void addItem(RegistryObject<Item> registryObject) {
        addItem(registryObject, WordUtils.capitalizeFully(registryObject.getId().getPath().replace("_", " ")));
    }

    private <T extends Block> void addBlock(RegistryObject< T> registryObject) {
        addBlock(registryObject, WordUtils.capitalizeFully(registryObject.getId().getPath().replace("_", " ")));
    }

    private void add(RegistryObject<CreativeModeTab> tab, String entry) {
        this.add("itemGroup." + tab.getId().toLanguageKey(), entry);
    }
}