package com.actionmao.maomaocraft.block;

import com.actionmao.maomaocraft.MaoMaoCraft;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {
    //具体方块注册
    public static final Block CAT_CORE_BLOCK = register("cat_core_block", new Block(AbstractBlock.Settings.create().requiresTool().strength(3.0F, 4.0F)));
    public static final Block RAW_CAT_CORE_BLOCK = register("raw_cat_core_block", new Block(AbstractBlock.Settings.create().requiresTool().strength(3.0F, 3.0F)));
    public static final Block CAT_CORE_ORE = register("cat_core_ore", new Block(AbstractBlock.Settings.create().requiresTool().strength(4.5F, 6.0F)));
    //蓝冰建筑方块
    public static final Block BLUE_ICE_STAIRS = register("blue_ice_stairs", new StairsBlock(Blocks.BLUE_ICE.getDefaultState(), AbstractBlock.Settings.copy(Blocks.BLUE_ICE)));
    public static final Block BLUE_ICE_SLAB = register("blue_ice_slab", new SlabBlock(AbstractBlock.Settings.copy(Blocks.BLUE_ICE)));
    public static final Block BLUE_ICE_BUTTON = register("blue_ice_button", new ButtonBlock(BlockSetType.OAK, 10, AbstractBlock.Settings.copy(Blocks.BLUE_ICE)));
    public static final Block BLUE_ICE_PRESSURE_PLATE = register("blue_ice_pressure_plate", new PressurePlateBlock(BlockSetType.OAK, AbstractBlock.Settings.copy(Blocks.BLUE_ICE)));
    public static final Block BLUE_ICE_FENCE = register("blue_ice_fence", new FenceBlock(AbstractBlock.Settings.copy(Blocks.BLUE_ICE)));
    public static final Block BLUE_ICE_FENCE_GATE = register("blue_ice_fence_gate", new FenceGateBlock(WoodType.OAK, AbstractBlock.Settings.copy(Blocks.BLUE_ICE)));
    public static final Block BLUE_ICE_WALL = register("blue_ice_wall", new WallBlock(AbstractBlock.Settings.copy(Blocks.BLUE_ICE)));
    public static final Block BLUE_ICE_DOOR = register("blue_ice_door", new DoorBlock(BlockSetType.STONE, AbstractBlock.Settings.copy(Blocks.BLUE_ICE).nonOpaque()));
    public static final Block BLUE_ICE_TRAPDOOR = register("blue_ice_trapdoor", new TrapdoorBlock(BlockSetType.STONE, AbstractBlock.Settings.copy(Blocks.BLUE_ICE).nonOpaque()));
    



    //注册方块方法(BlockItem)
    public static void registerBlockItems(String id, Block block) {
        Item item = Registry.register(Registries.ITEM, Identifier.of(MaoMaoCraft.MOD_ID, id), new BlockItem(block, new Item.Settings()));
        if (item instanceof BlockItem) {
            ((BlockItem)item).appendBlocks(Item.BLOCK_ITEMS, item);
        }
    }

    //注册方块方法(Block)
    //要想注册一个新的方块物品,请使用该方法
    public static Block register(String id, Block block) {
        registerBlockItems(id, block);
        return Registry.register(Registries.BLOCK, Identifier.of(MaoMaoCraft.MOD_ID, id), block);
    }


    //静态初始化
    //目的:加载所有static关键字
    public static void registerModBlocks() {
        MaoMaoCraft.LOGGER.info("Registering Mod Blocks");

    }

}
