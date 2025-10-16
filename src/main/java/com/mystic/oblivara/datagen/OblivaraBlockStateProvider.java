package com.mystic.oblivara.datagen;

import com.mystic.oblivara.Oblivara;
import com.mystic.oblivara.init.BlockInit;
import com.mystic.oblivara.utils.BlockType;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;

public class OblivaraBlockStateProvider extends OblivaraMainProvider.Proxied {
    public OblivaraBlockStateProvider(OblivaraMainProvider provider) {
        super(provider);
    }

    @Override
    public void registerStatesAndModels() {
        BlockType.getAllFamilies()
                .filter(BlockFamily::shouldGenerateModel)
                .forEach(this::registerBlockFamily);

        registerLogVariant(BlockInit.STARLIGHT_LOG.get());
        registerLogVariant(BlockInit.STRIPPED_STARLIGHT_LOG.get());
        simpleBlockWithItem(BlockInit.STARLIGHT_WOOD.get(), cubeAll(BlockInit.STARLIGHT_WOOD.get()));
        simpleBlockWithItem(BlockInit.STRIPPED_STARLIGHT_WOOD.get(), cubeAll(BlockInit.STRIPPED_STARLIGHT_WOOD.get()));
        registerLeaves(BlockInit.STARLIGHT_LEAVES.get(), BlockInit.STARLIGHT_LEAVES.get());
        registerSapling(BlockInit.STARLIGHT_SAPLING.get(), BlockInit.STARLIGHT_SAPLING.get());
        registerSign(BlockInit.STARLIGHT_SIGN.get(), BlockInit.STARLIGHT_WALL_SIGN.get(), BlockInit.STARLIGHT_PLANKS.block().get());
        simpleBlockWithItem(BlockInit.STARLIGHT_HANGING_SIGN.get(), cubeAll(BlockInit.STARLIGHT_HANGING_SIGN.get()));
        simpleBlockWithItem(BlockInit.STARLIGHT_WALL_HANGING_SIGN.get(), cubeAll(BlockInit.STARLIGHT_WALL_HANGING_SIGN.get()));
        registerLogVariant(BlockInit.DARKSTAR_LOG.get());
        registerLogVariant(BlockInit.STRIPPED_DARKSTAR_LOG.get());
        simpleBlockWithItem(BlockInit.DARKSTAR_WOOD.get(), cubeAll(BlockInit.DARKSTAR_WOOD.get()));
        simpleBlockWithItem(BlockInit.STRIPPED_DARKSTAR_WOOD.get(), cubeAll(BlockInit.STRIPPED_DARKSTAR_WOOD.get()));
        registerLeaves(BlockInit.DARK_STAR_LEAVES.get(), BlockInit.DARK_STAR_LEAVES.get());
        registerSapling(BlockInit.DARKSTAR_SAPLING.get(), BlockInit.DARKSTAR_SAPLING.get());
        registerSign(BlockInit.DARKSTAR_SIGN.get(), BlockInit.DARKSTAR_WALL_SIGN.get(), BlockInit.DARKSTAR_PLANKS.block().get());
        simpleBlockWithItem(BlockInit.DARKSTAR_HANGING_SIGN.get(), cubeAll(BlockInit.DARKSTAR_HANGING_SIGN.get()));
        simpleBlockWithItem(BlockInit.DARKSTAR_WALL_HANGING_SIGN.get(), cubeAll(BlockInit.DARKSTAR_WALL_HANGING_SIGN.get()));

        simpleBlockWithItem(BlockInit.STARCAP_SHROOM.get(), cubeAll(BlockInit.STARCAP_SHROOM.get()));
        simpleBlockWithItem(BlockInit.STARCAP_SHROOM_BLOCK.get(), cubeAll(BlockInit.STARCAP_SHROOM_BLOCK.get()));
        simpleBlockWithItem(BlockInit.STARCAP_SHROOM_TOP.get(), cubeAll(BlockInit.STARCAP_SHROOM_TOP.get()));
        simpleBlockWithItem(BlockInit.STRIPPED_STARCAP_SHROOM_BLOCK.get(), cubeAll(BlockInit.STRIPPED_STARCAP_SHROOM_BLOCK.get()));
        simpleBlockWithItem(BlockInit.STRIPPED_STARCAP_SHROOM_TOP.get(), cubeAll(BlockInit.STRIPPED_STARCAP_SHROOM_TOP.get()));

        simpleCross(BlockInit.VOID_BERRIES.get(), "voidberries", "voidberries");
        simpleCross(BlockInit.VOID_FERN.get(), "voidfern", "voidfern");
        simpleCross(BlockInit.VOID_PETAL.get(), "voidpetal", "voidpetal");

        registerGrassBlock(BlockInit.EPHYRA.get(), "ephyra", "ephyra_top", "ephyra_side", "ephyra_bottom");
        simpleCross(BlockInit.EPHYRA_BLOOM.get(), "ephyra_bloom", "ephyra_bloom");
        simpleCross(BlockInit.EPHYRA_GRASS.get(), "ephyra_grass", "ephyra_grass");
        simpleCross(BlockInit.EPHYRA_TALL_GRASS.get(), "ephyra_tall_grass", "ephyra_tall_grass");
        simpleCross(BlockInit.EPHYRA_SPROUT.get(), "ephyra_sprout", "ephyra_sprout");
        simpleCross(BlockInit.GLOWING_EPHYRA_GRASS.get(), "glowing_ephyra_grass", "glowing_ephyra_grass");
        simpleCross(BlockInit.GLOWING_EPHYRA_TALL_GRASS.get(), "glowing_ephyra_tall_grass", "glowing_ephyra_tall_grass");

        simpleBlockWithItem(BlockInit.STARLIT_ORE.get(), cubeAll(BlockInit.STARLIT_ORE.get()));
        registerTorch(BlockInit.STARLIT_TORCH.get(), BlockInit.STARLIT_TORCH.get());
        simpleBlockWithItem(BlockInit.STARLIT_WALL_TORCH.get(), cubeAll(BlockInit.STARLIT_TORCH.get()));
        registerLantern(BlockInit.STARLIT_LANTERN.get(), BlockInit.STARLIT_LANTERN.get());
        simpleBlockWithItem(BlockInit.STARLIT_CHAIN.get(), cubeAll(BlockInit.STARLIT_CHAIN.get()));
        simpleBlockWithItem(BlockInit.STARLIT_BARS.get(), cubeAll(BlockInit.STARLIT_BARS.get()));

        simpleBlockWithItem(BlockInit.LUMINITE_ORE.get(), cubeAll(BlockInit.LUMINITE_ORE.get()));
        registerTorch(BlockInit.LUMINITE_TORCH.get(), BlockInit.LUMINITE_TORCH.get());
        simpleBlockWithItem(BlockInit.LUMINITE_WALL_TORCH.get(), cubeAll(BlockInit.LUMINITE_TORCH.get()));
        registerLantern(BlockInit.LUMINITE_LANTERN.get(), BlockInit.LUMINITE_LANTERN.get());
        simpleBlockWithItem(BlockInit.LUMINITE_CHAIN.get(), cubeAll(BlockInit.LUMINITE_CHAIN.get()));
        simpleBlockWithItem(BlockInit.LUMINITE_BARS.get(), cubeAll(BlockInit.LUMINITE_BARS.get()));
    }

    private void registerGrassBlock(Block block, String modelName, String topTextureName, String sideTextureName, String bottomTextureName) {
        ResourceLocation up = modLoc("block/" + topTextureName);
        ResourceLocation down = modLoc("block/" + bottomTextureName);
        ResourceLocation side = modLoc("block/" + sideTextureName);

        ModelFile model = models()
                .withExistingParent("block/" + modelName, mcLoc("block/cube"))
                .texture("up", up)
                .texture("down", down)
                .texture("north", side)
                .texture("south", side)
                .texture("east", side)
                .texture("west", side);

        simpleBlock(block, model);
        simpleBlockItem(block, itemModels().getExistingFile(ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, "item/" + modelName)));
    }

    private void registerBlockFamily(BlockFamily family) {
        registerBlockItem(family.getBaseBlock());
        family.getVariants().forEach((variant, block) -> processVariant(variant, block, family));
    }

    private void registerBlockItem(Block block) {
        registerBlockItem(block, block);
    }

    private void simpleCross(Block block, String name, String texture) {
        simpleBlock(block, models().cross(name, modLoc("block/" + texture)));
    }

    private void registerBlockItem(Block block, Block textureBlock) {
        simpleBlockWithItem(block, cubeAll(textureBlock));
    }

    private void processVariant(BlockFamily.Variant variant, Block variantTarget, BlockFamily family) {
        Block original = family.getBaseBlock();
        switch (variant) {
            case BUTTON -> registerButton(variantTarget, original);
            case DOOR -> {
                family.get(BlockFamily.Variant.DOOR);
                registerDoor((DoorBlock) variantTarget, (DoorBlock) family.get(BlockFamily.Variant.DOOR));
            }
            case FENCE_GATE ->
                    registerGate((FenceGateBlock) variantTarget, (FenceBlock) family.get(BlockFamily.Variant.FENCE), original);
            case FENCE ->
                    registerFence((FenceBlock) variantTarget, original);
            case SIGN ->
                    registerSign((StandingSignBlock) variantTarget, (WallSignBlock) family.get(BlockFamily.Variant.WALL_SIGN), original);
            case SLAB -> registerSlab((SlabBlock) variantTarget, original);
            case STAIRS -> registerStairs((StairBlock) variantTarget, original);
            case PRESSURE_PLATE -> registerPressurePlate((PressurePlateBlock) variantTarget, original);
            case TRAPDOOR -> registerTrapDoor((TrapDoorBlock) variantTarget, original);
            case WALL -> registerWall((WallBlock) variantTarget, original);
            default -> simpleBlockWithItem(variantTarget, cubeAll(variantTarget));
        }
    }

    private void registerStairs(StairBlock stairs, Block texturedBlock) {
        ResourceLocation texture = ModelLocationUtils.getModelLocation(texturedBlock);
        stairsBlock(stairs, texture);
        simpleBlockItem(stairs, itemModels().stairs("block/" + key(stairs).getPath(), texture, texture, texture));
    }

    private void registerSlab(SlabBlock slab, Block texturedBlock) {
        ResourceLocation texture = ModelLocationUtils.getModelLocation(texturedBlock);
        slabBlock(slab, texture, texture);
        simpleBlockItem(slab, itemModels().slab("block/" + key(slab).getPath(), texture, texture, texture));
    }

    private void registerWall(WallBlock wall, Block texturedBlock) {
        ResourceLocation texture = ModelLocationUtils.getModelLocation(texturedBlock);
        wallBlock(wall, texture);
        simpleBlockItem(wall, itemModels().wallInventory("block/" + key(wall).getPath(), texture));
    }

    private void registerFence(FenceBlock fence, Block block) {
        ResourceLocation texture = block == null ? ModelLocationUtils.getModelLocation(fence) : ModelLocationUtils.getModelLocation(block);
        fenceBlock(fence, texture);
        simpleBlockItem(fence, itemModels().fenceInventory("block/" + key(fence).getPath(), texture));
    }

    private void registerGate(FenceGateBlock gate, FenceBlock fence, Block block) {
        ResourceLocation texture;
        if (block == null) {
            ResourceLocation fenceId = key(fence);
            texture = ModelLocationUtils.getModelLocation(fence);
            simpleBlockItem(gate, itemModels().fenceGate("block/" + fenceId.getPath(), texture));
        } else {
            ResourceLocation gateId = key(gate);
            texture = ModelLocationUtils.getModelLocation(block);
            simpleBlockItem(gate, itemModels().fenceGate("block/" + gateId.getPath(), texture));
        }
        fenceGateBlock(gate, texture);
    }

    private void registerDoor(DoorBlock door) {
        registerDoor(door, door);
    }

    private void registerDoor(DoorBlock door, DoorBlock texturedBlock) {
        ResourceLocation blockId = key(texturedBlock);
        ResourceLocation bottom = ResourceLocation.fromNamespaceAndPath(blockId.getNamespace(), "block/" + blockId.getPath() + "_bottom");
        ResourceLocation top = ResourceLocation.fromNamespaceAndPath(blockId.getNamespace(), "block/" + blockId.getPath() + "_top");
        doorBlockWithRenderType(door, bottom, top, "cutout");
    }

    private void registerPressurePlate(PressurePlateBlock pressurePlate, Block texturedBlock) {
        ResourceLocation texture = ModelLocationUtils.getModelLocation(texturedBlock);
        pressurePlateBlock(pressurePlate, texture);
        simpleBlockItem(pressurePlate, itemModels().pressurePlate(key(pressurePlate).getPath(), texture));
    }

    private void registerButton(Block button, Block texturedBlock) {
        ResourceLocation buttonId = key(button);
        ResourceLocation textureBlockId = key(texturedBlock);
        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(textureBlockId.getNamespace(), "block/" + textureBlockId.getPath());
        buttonBlock((ButtonBlock) button, texture);
        simpleBlockItem(button, itemModels().buttonInventory(buttonId.getPath(), texture));
    }

    private void registerTrapDoor(TrapDoorBlock trapDoor, Block texturedBlock) {
        ResourceLocation texture = ModelLocationUtils.getModelLocation(texturedBlock);
        ResourceLocation trapDoorId = key(trapDoor);
        trapdoorBlockWithRenderType(trapDoor, texture, true, "cutout");
        simpleBlockItem(trapDoor, itemModels().trapdoorBottom(trapDoorId.getPath(), texture));
    }

    private void registerTrapDoor(TrapDoorBlock trapDoor) {
        registerTrapDoor(trapDoor, trapDoor);
    }

    private void registerSign(StandingSignBlock sign, WallSignBlock wallSign, Block plank) {
        signBlock(sign, wallSign, blockTexture(plank));
    }


    private void registerLogVariant(Block logBlock) {
        ResourceLocation logModel = ModelLocationUtils.getModelLocation(logBlock);
        ResourceLocation textureSide = ModelLocationUtils.getModelLocation(logBlock);
        ResourceLocation textureEnd = ResourceLocation.fromNamespaceAndPath(textureSide.getNamespace(), "block/" + textureSide.getPath() + "_top");
        axisBlock((RotatedPillarBlock) logBlock, textureSide, textureEnd);
        simpleBlockItem(logBlock, itemModels().getExistingFile(ResourceLocation.fromNamespaceAndPath(Oblivara.MODID,"block/" + key(logBlock).getPath())));
    }

    private void registerLeaves(LeavesBlock leaves, Block texturedBlock) {
        ResourceLocation tex = ModelLocationUtils.getModelLocation(texturedBlock);
        simpleBlock(leaves, models().leaves("block/" + key(leaves).getPath(), tex));
        simpleBlockItem(leaves, itemModels().getExistingFile(ResourceLocation.fromNamespaceAndPath(Oblivara.MODID,"block/" + key(leaves).getPath())));
    }

    private void registerSapling(SaplingBlock sapling, Block texturedBlock) {
        ResourceLocation texture = ModelLocationUtils.getModelLocation(texturedBlock);
        simpleBlock(sapling, models().cross("block/" + key(sapling).getPath(), texture));
        simpleBlockItem(sapling, itemModels().getExistingFile(ResourceLocation.fromNamespaceAndPath(Oblivara.MODID, "block/" + key(sapling).getPath())));
    }

    private void registerTorch(TorchBlock torch, Block texturedBlock) {
        ResourceLocation texture = ModelLocationUtils.getModelLocation(texturedBlock);
        simpleBlock(torch, models().torch(key(torch).getPath(), texture));
        simpleBlockItem(torch, itemModels().getExistingFile(ResourceLocation.fromNamespaceAndPath(Oblivara.MODID,"block/" + key(torch).getPath())));
    }

    private void registerLantern(LanternBlock lantern, Block texturedBlock) {
        ResourceLocation texture = ModelLocationUtils.getModelLocation(texturedBlock);
        simpleBlock(lantern, cubeAll(texturedBlock));
        simpleBlockItem(lantern, itemModels().getExistingFile(ResourceLocation.fromNamespaceAndPath(Oblivara.MODID,"block/" + key(lantern).getPath())));
    }
}
