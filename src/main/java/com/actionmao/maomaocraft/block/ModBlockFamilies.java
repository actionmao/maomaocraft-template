package com.actionmao.maomaocraft.block;

import com.google.common.collect.Maps;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.data.family.BlockFamily;
import net.minecraft.registry.Registries;

import java.util.Map;
import java.util.stream.Stream;

public class ModBlockFamilies {
    private static final Map<Block, BlockFamily> BASE_BLOCKS_TO_FAMILIES = Maps.<Block, BlockFamily>newHashMap();
    public static final BlockFamily BLUE_ICE = register(Blocks.BLUE_ICE)
            .stairs(ModBlocks.BLUE_ICE_STAIRS)
            .slab(ModBlocks.BLUE_ICE_SLAB)
            .button(ModBlocks.BLUE_ICE_BUTTON)
            .pressurePlate(ModBlocks.BLUE_ICE_PRESSURE_PLATE)
            .fence(ModBlocks.BLUE_ICE_FENCE)
            .fenceGate(ModBlocks.BLUE_ICE_FENCE_GATE)
            .wall(ModBlocks.BLUE_ICE_WALL)
            .door(ModBlocks.BLUE_ICE_DOOR)
            .trapdoor(ModBlocks.BLUE_ICE_TRAPDOOR)
            .unlockCriterionName("has.blue_ice_block")
            .build();
    public static BlockFamily.Builder register(Block baseBlock) {
        BlockFamily.Builder builder = new BlockFamily.Builder(baseBlock);
        BlockFamily blockFamily = (BlockFamily)BASE_BLOCKS_TO_FAMILIES.put(baseBlock, builder.build());
        if (blockFamily != null) {
            throw new IllegalStateException("Duplicate family definition for " + Registries.BLOCK.getId(baseBlock));
        } else {
            return builder;
        }
    }
    public static Stream<BlockFamily> getFamilies() {
        return BASE_BLOCKS_TO_FAMILIES.values().stream();
    }

}
