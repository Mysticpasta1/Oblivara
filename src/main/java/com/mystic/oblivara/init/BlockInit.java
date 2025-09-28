package com.mystic.oblivara.init;

import com.mystic.oblivara.Oblivara;
import com.mystic.oblivara.block.ores.luminite.LuminiteBlock;
import com.mystic.oblivara.block.ores.starlit.StarlitBlock;
import com.mystic.oblivara.block.plants.VoidBerries;
import com.mystic.oblivara.block.plants.VoidFern;
import com.mystic.oblivara.block.plants.VoidPetal;
import com.mystic.oblivara.block.plants.ephyra.*;
import com.mystic.oblivara.block.plants.saplings.DarkStarSapling;
import com.mystic.oblivara.block.plants.saplings.StarlightSapling;
import com.mystic.oblivara.block.plants.shrooms.*;
import com.mystic.oblivara.block.stones.bloomstone.*;
import com.mystic.oblivara.block.wood.darkstar.*;
import com.mystic.oblivara.block.wood.starlight.*;
import com.mystic.oblivara.utils.BlockType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import javax.annotation.Nullable;
import java.util.function.Function;
import java.util.function.Supplier;

public class BlockInit {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Oblivara.MODID);

    public static BlockSetType STARLIGHT_BLOCK_TYPE = BlockSetType.register(new BlockSetType("starlight"));
    public static BlockSetType DARKSTAR_BLOCK_TYPE = BlockSetType.register(new BlockSetType("darkstar"));
    public static final WoodType STARLIGHT_WOOD_TYPE = WoodType.register(new WoodType("starlight", STARLIGHT_BLOCK_TYPE));
    public static final WoodType DARKSTAR_WOOD_TYPE = WoodType.register(new WoodType("darkstar", DARKSTAR_BLOCK_TYPE));

    //Starlight Variants
    public static final RegistryObject<StarlightLeaves> STARLIGHT_LEAVES = registerBlock("starlight_leaves", () -> new StarlightLeaves(BlockBehaviour.Properties.of()));
    public static final RegistryObject<StarlightLog> STARLIGHT_LOG = registerBlock("starlight_log", () -> new StarlightLog(BlockBehaviour.Properties.of()));
    public static final RegistryObject<StrippedStarlightLog> STRIPPED_STARLIGHT_LOG = registerBlock("stripped_starlight_log", () -> new StrippedStarlightLog(BlockBehaviour.Properties.of()));
    public static final RegistryObject<StandingSignBlock> STARLIGHT_SIGN = registerOnlyBlock("starlight_sign", () -> new StandingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SIGN).strength(0.4f), STARLIGHT_WOOD_TYPE));
    public static final RegistryObject<WallSignBlock> STARLIGHT_WALL_SIGN = registerOnlyBlock("starlight_wall_sign", () -> new WallSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_SIGN).strength(0.4f), STARLIGHT_WOOD_TYPE));
    public static final RegistryObject<CeilingHangingSignBlock> STARLIGHT_HANGING_SIGN = registerBlock("starlight_hanging_sign", () -> new CeilingHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_HANGING_SIGN).strength(0.4f), STARLIGHT_WOOD_TYPE));
    public static final RegistryObject<WallHangingSignBlock> STARLIGHT_WALL_HANGING_SIGN = registerOnlyBlock("starlight_wall_hanging_sign", () -> new WallHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_HANGING_SIGN).strength(0.4f), STARLIGHT_WOOD_TYPE));
    public static final RegistryObject<StarlightWood> STARLIGHT_WOOD = registerBlock("starlight_wood", () -> new StarlightWood(BlockBehaviour.Properties.of()));
    public static final RegistryObject<StarlightWood> STRIPPED_STARLIGHT_WOOD = registerBlock("stripped_starlight_wood", () -> new StrippedStarlightWood(BlockBehaviour.Properties.of()));
    public static final BlockType STARLIGHT_PLANKS = registerBlockType("starlight", StarlightPlanks::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.WOOD)
                    .requiresCorrectToolForDrops()
                    .strength(4.0F),
            true, STARLIGHT_BLOCK_TYPE, STARLIGHT_WOOD_TYPE, 30, true
    );

    public static final RegistryObject<StarlightSapling> STARLIGHT_SAPLING = registerBlock("starlight_sapling", () ->
            new StarlightSapling(BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));

    //Darkstar Variants
    public static final RegistryObject<DarkStarLeaves> DARK_STAR_LEAVES = registerBlock("darkstar_leaves", () -> new DarkStarLeaves(BlockBehaviour.Properties.of()));
    public static final RegistryObject<DarkStarLog> DARKSTAR_LOG = registerBlock("darkstar_log", () -> new DarkStarLog(BlockBehaviour.Properties.of()));
    public static final RegistryObject<StrippedDarkStarLog> STRIPPED_DARKSTAR_LOG = registerBlock("stripped_darkstar_log", () -> new StrippedDarkStarLog(BlockBehaviour.Properties.of()));
    public static final RegistryObject<StandingSignBlock> DARKSTAR_SIGN = registerOnlyBlock("darkstar_sign", () -> new StandingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_SIGN).strength(0.4f), DARKSTAR_WOOD_TYPE));
    public static final RegistryObject<WallSignBlock> DARKSTAR_WALL_SIGN = registerOnlyBlock("darkstar_wall_sign", () -> new WallSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_SIGN).strength(0.4f), DARKSTAR_WOOD_TYPE));
    public static final RegistryObject<CeilingHangingSignBlock> DARKSTAR_HANGING_SIGN = registerBlock("darkstar_hanging_sign", () -> new CeilingHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_HANGING_SIGN).strength(0.4f), STARLIGHT_WOOD_TYPE));
    public static final RegistryObject<WallHangingSignBlock> DARKSTAR_WALL_HANGING_SIGN = registerOnlyBlock("darkstar_wall_hanging_sign", () -> new WallHangingSignBlock(BlockBehaviour.Properties.copy(Blocks.OAK_WALL_HANGING_SIGN).strength(0.4f), STARLIGHT_WOOD_TYPE));
    public static final RegistryObject<DarkStarWood> DARKSTAR_WOOD = registerBlock("darkstar_wood", () -> new DarkStarWood(BlockBehaviour.Properties.of()));
    public static final RegistryObject<StrippedDarkStarWood> STRIPPED_DARKSTAR_WOOD = registerBlock("stripped_darkstar_wood", () -> new StrippedDarkStarWood(BlockBehaviour.Properties.of()));
    public static final BlockType DARKSTAR_PLANKS = registerBlockType("darkstar", DarkStarPlanks::new,
            BlockBehaviour.Properties.of()
                    .sound(SoundType.WOOD)
                    .requiresCorrectToolForDrops()
                    .strength(4.0F),
            true, DARKSTAR_BLOCK_TYPE, DARKSTAR_WOOD_TYPE, 30, true
    );

    public static final RegistryObject<DarkStarSapling> DARKSTAR_SAPLING = registerBlock("darkstar_sapling", () ->
            new DarkStarSapling(BlockBehaviour.Properties.copy(Blocks.OAK_SAPLING)));

    //Bloomstone Variants
    public static final BlockType BLOOMSTONE = registerBlockType("bloomstone", Bloomstone::new, BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F),
            false, BlockSetType.STONE, null, 40, true
    );

    public static final BlockType COBBLED_BLOOMSTONE = registerBlockType("cobbled_bloomstone", CobbledBloomstone::new, BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            , false, BlockSetType.STONE, null, 40, true
    );

    public static final BlockType CHISELED_BLOOMSTONE = registerBlockType("chiseled_bloomstone", ChiseledBloomstone::new, BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F)
            , false, BlockSetType.STONE, null, 40, true
    );

    public static final BlockType POLISHED_BLOOMSTONE = registerBlockType("polished_bloomstone", PolishedBloomstone::new, BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F),
            false, BlockSetType.STONE, null, 40, true
    );

    public static final BlockType CRACKED_BLOOMSTONE = registerBlockType("cracked_bloomstone", CrackedBloomstone::new, BlockBehaviour.Properties.of()
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 9.0F),
            false, BlockSetType.STONE, null, 40, true
    );

    //Starcap Shroom Variants
    public static final RegistryObject<StarcapShroom> STARCAP_SHROOM = registerBlock("starcap_shroom", () ->
            new StarcapShroom(BlockBehaviour.Properties.copy(Blocks.RED_MUSHROOM)));
    public static final RegistryObject<StarcapShroomStem> STARCAP_SHROOM_BLOCK = registerBlock("starcap_shroom_block", () -> new StarcapShroomStem(BlockBehaviour.Properties.of()));
    public static final RegistryObject<StarcapShroomBlock> STARCAP_SHROOM_TOP = registerBlock("starcap_shroom_top", () -> new StrippedStarcapShroomBlock(BlockBehaviour.Properties.of()));
    public static final RegistryObject<StrippedStarcapShroomStem> STRIPPED_STARCAP_SHROOM_BLOCK = registerBlock("stripped_starcap_shroom_block", () -> new StrippedStarcapShroomStem(BlockBehaviour.Properties.of()));
    public static final RegistryObject<StrippedStarcapShroomBlock> STRIPPED_STARCAP_SHROOM_TOP = registerBlock("stripped_starcap_shroom_top", () -> new StrippedStarcapShroomBlock(BlockBehaviour.Properties.of()));

    //Void Plants
    public static final RegistryObject<VoidBerries> VOID_BERRIES = registerBlock("voidberries", () -> new VoidBerries(BlockBehaviour.Properties.of()));
    public static final RegistryObject<VoidFern> VOID_FERN = registerBlock("voidfern", () -> new VoidFern(BlockBehaviour.Properties.of()));
    public static final RegistryObject<VoidPetal> VOID_PETAL = registerBlock("voidpetal", () -> new VoidPetal(() -> MobEffects.BLINDNESS, 25, BlockBehaviour.Properties.of()));

    //Ephyra
    public static final RegistryObject<Ephyra> EPHYRA = registerBlock("ephyra", () -> new Ephyra(BlockBehaviour.Properties.of().mapColor(DyeColor.MAGENTA).randomTicks().requiresCorrectToolForDrops().strength(3.0F, 9.0F).sound(SoundType.GRASS)));
    public static final RegistryObject<EphyraBloom> EPHYRA_BLOOM = registerBlock("ephyra_bloom", () -> new EphyraBloom(() -> MobEffects.GLOWING, 25, BlockBehaviour.Properties.of()));
    public static final RegistryObject<EphyraGrass> EPHYRA_GRASS = registerBlock("ephyra_grass", () -> new EphyraGrass(BlockBehaviour.Properties.of()));
    public static final RegistryObject<EphyraTallGrass> EPHYRA_TALL_GRASS = registerBlock("ephyra_tall_grass", () -> new EphyraTallGrass(BlockBehaviour.Properties.of()));
    public static final RegistryObject<EphyraSprout> EPHYRA_SPROUT = registerBlock("ephyra_sprout", () -> new EphyraSprout(() -> MobEffects.DARKNESS, 20, BlockBehaviour.Properties.of()));
    public static final RegistryObject<GlowingEphyraGrass> GLOWING_EPHYRA_GRASS = registerBlock("glowing_ephyra_grass", () -> new GlowingEphyraGrass(BlockBehaviour.Properties.of()));
    public static final RegistryObject<GlowingEphyraTallGrass> GLOWING_EPHYRA_TALL_GRASS = registerBlock("glowing_ephyra_tall_grass", () -> new GlowingEphyraTallGrass(BlockBehaviour.Properties.of()));

    //Starlit Variants
    public static final BlockType STARLIT = registerBlockType("starlit", StarlitBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(150f, 3600f)
                    .sound(SoundType.METAL)
                    .lightLevel(level -> 4),
            false, BlockSetType.IRON, null, 40, false
    );

    public static final BlockType RAW_STARLIT = registerBlockType("raw_starlit", StarlitBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(150f, 3600f)
                    .sound(SoundType.METAL)
                    .lightLevel(level -> 4),
            false, BlockSetType.IRON, null, 40, false
    );

    public static final RegistryObject<Block> STARLIT_ORE = registerBlock("starlit_ore", () -> new DropExperienceBlock(BlockBehaviour.Properties.of()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(90f, 3600f)
            .lightLevel(level -> 4)
    ));

    public static final RegistryObject<TorchBlock> STARLIT_TORCH = registerBlock("starlit_torch", () -> new TorchBlock(BlockBehaviour.Properties.copy(Blocks.TORCH).strength(90f, 1500f), ParticleTypes.END_ROD));
    public static final RegistryObject<WallTorchBlock> STARLIT_WALL_TORCH = registerOnlyBlock("starlit_wall_torch", () -> new WallTorchBlock(BlockBehaviour.Properties.copy(Blocks.TORCH).strength(90f, 1500f), ParticleTypes.END_ROD));
    public static final RegistryObject<RedstoneLampBlock> STARLIT_LAMP = registerBlock("starlit_lamp", () -> new RedstoneLampBlock(BlockBehaviour.Properties.copy(Blocks.REDSTONE_LAMP).strength(90f, 3600f)));
    public static final RegistryObject<LanternBlock> STARLIT_LANTERN = registerBlock("starlit_lantern", () -> new LanternBlock(BlockBehaviour.Properties.copy(Blocks.LANTERN).strength(90f, 3600f)));
    public static final RegistryObject<ChainBlock> STARLIT_CHAIN = registerBlock("starlit_chain", () -> new ChainBlock(BlockBehaviour.Properties.copy(Blocks.CHAIN).strength(90f, 3600f)));
    public static final RegistryObject<IronBarsBlock> STARLIT_BARS = registerBlock("starlit_bars", () -> new IronBarsBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BARS).strength(90f, 3600f)));

    //Luminite Variants
    public static final BlockType LUMINITE = registerBlockType("luminite", LuminiteBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(150f, 3600f)
                    .sound(SoundType.METAL)
                    .lightLevel(level -> 8),
            false, BlockSetType.IRON, null, 40, false
    );

    public static final BlockType RAW_LUMINITE = registerBlockType("raw_starlit", StarlitBlock::new, BlockBehaviour.Properties.of()
                    .mapColor(MapColor.SAND)
                    .instrument(NoteBlockInstrument.IRON_XYLOPHONE)
                    .requiresCorrectToolForDrops()
                    .strength(150f, 3600f)
                    .sound(SoundType.METAL)
                    .lightLevel(level -> 8),
            false, BlockSetType.IRON, null, 40, false
    );

    public static final RegistryObject<Block> LUMINITE_ORE = registerBlock("luminite_ore", () -> new DropExperienceBlock(BlockBehaviour.Properties.of()
            .sound(SoundType.STONE)
            .requiresCorrectToolForDrops()
            .strength(90f, 3600f)
            .lightLevel(level -> 8)
    ));

    public static final RegistryObject<TorchBlock> LUMINITE_TORCH = registerBlock("lumiunite_torch", () -> new TorchBlock(BlockBehaviour.Properties.copy(Blocks.TORCH).strength(90f, 1500f), ParticleTypes.END_ROD));
    public static final RegistryObject<WallTorchBlock> LUMINITE_WALL_TORCH = registerOnlyBlock("luminite_wall_torch", () -> new WallTorchBlock(BlockBehaviour.Properties.copy(Blocks.TORCH).strength(90f, 1500f), ParticleTypes.END_ROD));
    public static final RegistryObject<RedstoneLampBlock> LUMINITE_LAMP = registerBlock("luminite_lamp", () -> new RedstoneLampBlock(BlockBehaviour.Properties.copy(Blocks.REDSTONE_LAMP).strength(90f, 3600)));
    public static final RegistryObject<LanternBlock> LUMINITE_LANTERN = registerBlock("luminite_lantern", () -> new LanternBlock(BlockBehaviour.Properties.copy(Blocks.LANTERN).strength(90f, 3600f)));
    public static final RegistryObject<ChainBlock> LUMINITE_CHAIN = registerBlock("luminite_chain", () -> new ChainBlock(BlockBehaviour.Properties.copy(Blocks.CHAIN).strength(90f, 3600f)));
    public static final RegistryObject<IronBarsBlock> LUMINITE_BARS = registerBlock("luminite_bars", () -> new IronBarsBlock(BlockBehaviour.Properties.copy(Blocks.IRON_BARS).strength(90f, 3600f)));

    private static <T extends Block> BlockType registerBlockType(String name, Function<BlockBehaviour.Properties, Block> block, BlockBehaviour.Properties properties, boolean genDoors, BlockSetType blockSetType, @Nullable WoodType woodType, int pTicksToStayPressed, boolean pArrowsCanPress) {
        var blockBase = registerMainTabBlock(name + (woodType != null ? "_planks" : ""), () -> block.apply(properties), tRegistryObject -> () -> new BlockItem(tRegistryObject.get(), new Item.Properties()));
        var blockSlab = registerMainTabBlock(name + "_slab", blockBase, block1 -> new SlabBlock(BlockBehaviour.Properties.copy(block1)), block2 -> new BlockItem(block2, new Item.Properties()));
        var blockWall = woodType == null ? registerMainTabBlock(name + "_wall", blockBase, block1 -> new WallBlock(BlockBehaviour.Properties.copy(block1)), block2 -> new BlockItem(block2, new Item.Properties())) : null;
        var blockFence = woodType != null ? registerMainTabBlock(name + "_fence", blockBase, block1 -> new FenceBlock(BlockBehaviour.Properties.copy(block1)), block2 -> new BlockItem(block2, new Item.Properties())) : null;
        var blockGateBlock = woodType != null ? registerMainTabBlock(name + "_fence_gate", blockBase, block1 -> new FenceGateBlock(BlockBehaviour.Properties.copy(block1), woodType), block2 -> new BlockItem(block2, new Item.Properties())) : null;
        var blockStairs = registerMainTabBlock(name + "_stairs", blockBase, block1 -> new StairBlock(block1::defaultBlockState, BlockBehaviour.Properties.copy(block1)), block2 -> new BlockItem(block2, new Item.Properties()));
        var blockDoor = genDoors ? registerMainTabBlock(name + "_door", blockBase, block1 -> new DoorBlock(BlockBehaviour.Properties.copy(block1), blockSetType), block2 -> new BlockItem(block2, new Item.Properties())) : null;
        var blockTrapDoor = genDoors ? registerMainTabBlock(name + "_trapdoor", blockBase, block1 -> new TrapDoorBlock(BlockBehaviour.Properties.copy(block1), blockSetType), block2 -> new BlockItem(block2, new Item.Properties())) : null;
        var blockButton = registerMainTabBlock(name + "_button", blockBase, block1 -> new ButtonBlock(BlockBehaviour.Properties.copy(block1), blockSetType, pTicksToStayPressed, pArrowsCanPress), block2 -> new BlockItem(block2, new Item.Properties()));
        var pressurePlate = registerMainTabBlock(name + "_pressure_plate", blockBase, block1 -> new PressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, BlockBehaviour.Properties.copy(block1), blockSetType), block2 -> new BlockItem(block2, new Item.Properties()));
        return BlockType.of(blockBase, blockSlab, blockWall, blockFence, blockGateBlock, blockStairs, blockDoor, blockTrapDoor, blockButton, pressurePlate);
    }

    private static <B extends Block> RegistryObject<B> registerBlock(String name, Supplier<B> block) {
        return registerMainTabBlock(name, block, b -> () -> new BlockItem(b.get(), new Item.Properties()));
    }

    public static <B extends Block> RegistryObject<B> registerOnlyBlock(String name, Supplier<B> block) {
        return BLOCKS.register(name, block);
    }

    private static <B extends Block, I extends BlockItem> RegistryObject<B> registerMainTabBlock(String name, Supplier<B> block, Function<RegistryObject<B>, Supplier<I>> item) {
        var reg = BLOCKS.register(name, block);
        CreativeMenuInit.addToMainTab(ItemInit.ITEMS.register(name, () -> item.apply(reg).get()));
        return reg;
    }

    private static <B extends Block, C extends Block, I extends BlockItem> RegistryObject<C> registerMainTabBlock(String name, Supplier<B> block, Function<B, C> blockFunction, Function<C, I> item) {
        var reg = BLOCKS.register(name, () -> blockFunction.apply(block.get()));
        CreativeMenuInit.addToMainTab(ItemInit
                .ITEMS.register(name, () ->
                        item.apply(reg.get())));
        return reg;
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
