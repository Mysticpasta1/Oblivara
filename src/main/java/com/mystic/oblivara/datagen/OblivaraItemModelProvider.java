package com.mystic.oblivara.datagen;

import com.mystic.oblivara.Oblivara;
import com.mystic.oblivara.init.BlockInit;
import com.mystic.oblivara.init.ItemInit;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class OblivaraItemModelProvider extends ItemModelProvider {
    public OblivaraItemModelProvider(PackOutput generator, ExistingFileHelper existingFileHelper) {
        super(generator, Oblivara.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        itemTool(ItemInit.STARLIT_SWORD);
        itemTool(ItemInit.STARLIT_PICKAXE);
        itemTool(ItemInit.STARLIT_AXE);
        itemTool(ItemInit.STARLIT_SHOVEL);
        itemTool(ItemInit.STARLIT_HOE);
        itemTool(ItemInit.LUMINITE_SWORD);
        itemTool(ItemInit.LUMINITE_PICKAXE);
        itemTool(ItemInit.LUMINITE_AXE);
        itemTool(ItemInit.LUMINITE_SHOVEL);
        itemTool(ItemInit.LUMINITE_HOE);
        item(ItemInit.LUMINITE_INGOT);
        item(ItemInit.STARLIT_INGOT);
        item(ItemInit.HYSTERIA_FRUIT);
        item(ItemInit.VOIDBERRY);
        item(ItemInit.SHADOWFUL_EYE);
        item(ItemInit.SHADOW_SLIME_BALLS);
        item(ItemInit.RAW_LUMINITE);
        item(ItemInit.RAW_STARLIT);
        item(ItemInit.LUMINITE_UPGRADE_TEMPLATE);
        item(ItemInit.STARLIT_UPGRADE_TEMPLATE);
        item(ItemInit.LUMINITE_HELMET);
        item(ItemInit.LUMINITE_CHESTPLATE);
        item(ItemInit.LUMINITE_LEGGINGS);
        item(ItemInit.LUMINITE_BOOTS);
        item(ItemInit.STARLIT_HELMET);
        item(ItemInit.STARLIT_CHESTPLATE);
        item(ItemInit.STARLIT_LEGGINGS);
        item(ItemInit.STARLIT_BOOTS);
        item(ItemInit.STARLIGHT_BOAT);
        item(ItemInit.DARKSTAR_BOAT);
        block(BlockInit.STARLIT_ORE);
        block(BlockInit.STARLIT_TORCH);
        block(BlockInit.STARLIT_WALL_TORCH);
        block(BlockInit.STARLIT_LANTERN);
        block(BlockInit.STARLIT_CHAIN);
        block(BlockInit.STARLIT_BARS);
        block(BlockInit.LUMINITE_ORE);
        block(BlockInit.LUMINITE_TORCH);
        block(BlockInit.LUMINITE_WALL_TORCH);
        block(BlockInit.LUMINITE_LANTERN);
        block(BlockInit.LUMINITE_CHAIN);
        block(BlockInit.LUMINITE_BARS);
        block(BlockInit.STARLIGHT_LEAVES);
        block(BlockInit.STARLIGHT_LOG);
        block(BlockInit.STRIPPED_STARLIGHT_LOG);
        block(BlockInit.STARLIGHT_WOOD);
        block(BlockInit.STRIPPED_STARLIGHT_WOOD);
        block(BlockInit.STARLIGHT_SAPLING);
        block(BlockInit.STARLIGHT_SIGN);
        block(BlockInit.STARLIGHT_WALL_SIGN);
        block(BlockInit.STARLIGHT_HANGING_SIGN);
        block(BlockInit.STARLIGHT_WALL_HANGING_SIGN);
        block(BlockInit.DARK_STAR_LEAVES);
        block(BlockInit.DARKSTAR_LOG);
        block(BlockInit.STRIPPED_DARKSTAR_LOG);
        block(BlockInit.DARKSTAR_WOOD);
        block(BlockInit.STRIPPED_DARKSTAR_WOOD);
        block(BlockInit.DARKSTAR_SAPLING);
        block(BlockInit.DARKSTAR_SIGN);
        block(BlockInit.DARKSTAR_WALL_SIGN);
        block(BlockInit.DARKSTAR_HANGING_SIGN);
        block(BlockInit.DARKSTAR_WALL_HANGING_SIGN);
        block(BlockInit.STARCAP_SHROOM);
        block(BlockInit.STARCAP_SHROOM_BLOCK);
        block(BlockInit.STARCAP_SHROOM_TOP);
        block(BlockInit.STRIPPED_STARCAP_SHROOM_BLOCK);
        block(BlockInit.STRIPPED_STARCAP_SHROOM_TOP);
        block(BlockInit.VOID_BERRIES);
        block(BlockInit.VOID_FERN);
        block(BlockInit.VOID_PETAL);
        block(BlockInit.EPHYRA);
        block(BlockInit.EPHYRA_BLOOM);
        block(BlockInit.EPHYRA_GRASS);
        block(BlockInit.EPHYRA_TALL_GRASS);
        block(BlockInit.EPHYRA_SPROUT);
        block(BlockInit.GLOWING_EPHYRA_GRASS);
        block(BlockInit.GLOWING_EPHYRA_TALL_GRASS);
        item(ItemInit.LUMINITE_INGOT);
        item(ItemInit.STARLIT_INGOT);
        item(ItemInit.HYSTERIA_FRUIT);
        item(ItemInit.VOIDBERRY);
        item(ItemInit.SHADOWFUL_EYE);
        item(ItemInit.SHADOW_SLIME_BALLS);
        item(ItemInit.RAW_LUMINITE);
        item(ItemInit.RAW_STARLIT);
        item(ItemInit.STARLIGHT_BOAT);
        item(ItemInit.DARKSTAR_BOAT);
        item(ItemInit.LUMINITE_HELMET);
        item(ItemInit.LUMINITE_CHESTPLATE);
        item(ItemInit.LUMINITE_LEGGINGS);
        item(ItemInit.LUMINITE_BOOTS);
        item(ItemInit.STARLIT_HELMET);
        item(ItemInit.STARLIT_CHESTPLATE);
        item(ItemInit.STARLIT_LEGGINGS);
        item(ItemInit.STARLIT_BOOTS);
        item(ItemInit.STARLIT_SWORD);
        item(ItemInit.STARLIT_PICKAXE);
        item(ItemInit.STARLIT_AXE);
        item(ItemInit.STARLIT_SHOVEL);
        item(ItemInit.STARLIT_HOE);
        item(ItemInit.LUMINITE_SWORD);
        item(ItemInit.LUMINITE_PICKAXE);
        item(ItemInit.LUMINITE_AXE);
        item(ItemInit.LUMINITE_SHOVEL);
        item(ItemInit.LUMINITE_HOE);
        item(ItemInit.LUMINITE_UPGRADE_TEMPLATE);
        item(ItemInit.STARLIT_UPGRADE_TEMPLATE);
    }

    // --- helpers (kept from your original providers) ---

    private <T extends Item> void itemTool(RegistryObject<T> tool) {
        getBuilder(tool.getId().getPath())
                .parent(getExistingFile(mcLoc("item/handheld")))
                .texture("layer0", items(tool.getId()));
    }

    private <T extends Block> void block(RegistryObject<T> block) {
        withExistingParent(block.getId().getPath(), block(block.getId()));
    }

    private <T extends Item> void item(RegistryObject<T> item) {
        try {
            getBuilder(item.getId().getPath())
                    .parent(getExistingFile(mcLoc("item/generated")))
                    .texture("layer0", items(item.getId()));
        } catch (Exception e) {
            System.out.println("Item model generation failed for " + item.getId() + " -> " + e.getMessage());
        }
    }

    private <T extends Item> void item(RegistryObject<T> item, String id) {
        try {
            getBuilder(item.getId().getPath())
                    .parent(getExistingFile(mcLoc("item/generated")))
                    .texture("layer0", items(modLoc(id)));
        } catch (Exception e) {
            System.out.println("Item model (custom id) generation failed for " + item.getId() + " -> " + e.getMessage());
        }
    }

    private <T extends Block> void blockGenerated(String id, RegistryObject<T> block) {
        try {
            getBuilder(block.getId().getPath())
                    .parent(getExistingFile(mcLoc("item/generated")))
                    .texture("layer0", block(modLoc(id)));
        } catch (Exception e) {
            System.out.println("Block-generated item model failed for " + id + " -> " + e.getMessage());
        }
    }

    private <T extends Block> void blockGenerated(String id) {
        try {
            getBuilder(id)
                    .parent(getExistingFile(mcLoc("item/generated")))
                    .texture("layer0", items(modLoc(id)));
        } catch (Exception e) {
            System.out.println("Block-generated item model failed for " + id + " -> " + e.getMessage());
        }
    }

    private <T extends Block> void blockGenerated(String id, String path) {
        try {
            getBuilder(id)
                    .parent(getExistingFile(mcLoc("item/generated")))
                    .texture("layer0", items(modLoc(path)));
        } catch (Exception e) {
            System.out.println("Block-generated item model failed for " + id + " path " + path + " -> " + e.getMessage());
        }
    }

    private ResourceLocation block(ResourceLocation location) {
        return ResourceLocation.fromNamespaceAndPath(location.getNamespace(), "block/" + location.getPath());
    }

    private ResourceLocation items(ResourceLocation location) {
        return ResourceLocation.fromNamespaceAndPath(location.getNamespace(), "item/" + location.getPath());
    }
}
