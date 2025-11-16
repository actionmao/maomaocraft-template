package com.actionmao.maomaocraft.datagen;

import com.actionmao.maomaocraft.block.ModBlocks;
import com.actionmao.maomaocraft.item.ModItems;
import com.actionmao.maomaocraft.tags.ModBlockTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

//数据生成 -> 简化tags
public class ModBlockTagsProvider extends FabricTagProvider.BlockTagProvider {
    //构造方法
    public ModBlockTagsProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        //原版Tag添加
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(ModBlocks.CAT_CORE_BLOCK)
                .add(ModBlocks.CAT_CORE_ORE)
                .add(ModBlocks.RAW_CAT_CORE_BLOCK);
        getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.RAW_CAT_CORE_BLOCK);
        getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.CAT_CORE_ORE);
        getOrCreateTagBuilder(BlockTags.FENCES)
                .add(ModBlocks.BLUE_ICE_FENCE);
        getOrCreateTagBuilder(BlockTags.FENCE_GATES)
                .add(ModBlocks.BLUE_ICE_FENCE_GATE);
        getOrCreateTagBuilder(BlockTags.WALLS)
                .add(ModBlocks.BLUE_ICE_WALL);
        getOrCreateTagBuilder(BlockTags.BUTTONS)
                .add(ModBlocks.BLUE_ICE_BUTTON);

        //ModTag添加
        getOrCreateTagBuilder(ModBlockTags.ORE_LIST)
                .add(ModBlocks.CAT_CORE_ORE)
                .add(Blocks.ANCIENT_DEBRIS)
                .add(Blocks.NETHER_QUARTZ_ORE)
                .add(Blocks.RAW_COPPER_BLOCK)
                .add(Blocks.RAW_IRON_BLOCK)
                .add(Blocks.RAW_GOLD_BLOCK)
                .forceAddTag(BlockTags.COAL_ORES)
                .forceAddTag(BlockTags.COPPER_ORES)
                .forceAddTag(BlockTags.DIAMOND_ORES)
                .forceAddTag(BlockTags.GOLD_ORES)
                .forceAddTag(BlockTags.EMERALD_ORES)
                .forceAddTag(BlockTags.IRON_ORES)
                .forceAddTag(BlockTags.LAPIS_ORES)
                .forceAddTag(BlockTags.REDSTONE_ORES);
        getOrCreateTagBuilder(ModBlockTags.ICE_LIST)
                .forceAddTag(BlockTags.ICE)
                .add(ModBlocks.BLUE_ICE_STAIRS)
                .add(ModBlocks.BLUE_ICE_SLAB)
                .add(ModBlocks.BLUE_ICE_BUTTON)
                .add(ModBlocks.BLUE_ICE_PRESSURE_PLATE)
                .add(ModBlocks.BLUE_ICE_FENCE)
                .add(ModBlocks.BLUE_ICE_FENCE_GATE)
                .add(ModBlocks.BLUE_ICE_WALL)
                .add(ModBlocks.BLUE_ICE_DOOR)
                .add(ModBlocks.BLUE_ICE_TRAPDOOR);


    }
}
