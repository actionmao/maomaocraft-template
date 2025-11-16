package com.actionmao.maomaocraft.datagen;

import com.actionmao.maomaocraft.block.ModBlockFamilies;
import com.actionmao.maomaocraft.block.ModBlocks;
import com.actionmao.maomaocraft.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.minecraft.data.family.BlockFamily;
import net.minecraft.item.ArmorItem;

public class ModModelsProvider extends FabricModelProvider {
    //构造方法
    public ModModelsProvider(FabricDataOutput output) {
        super(output);
    }


    //成员方法
    //针对于block
    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        //小特性
        //同时对resources/blockstates和resources/models生效
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CAT_CORE_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.RAW_CAT_CORE_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CAT_CORE_ORE);
        ModBlockFamilies.getFamilies()
                .filter(BlockFamily::shouldGenerateModels)
                .forEach(blockFamily -> blockStateModelGenerator.registerCubeAllModelTexturePool(blockFamily.getBaseBlock())
                        .family(blockFamily));


    }
    //针对于item
    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.CAT_CORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_CAT_CORE, Models.GENERATED);
        itemModelGenerator.register(ModItems.CATNIP, Models.GENERATED);
        itemModelGenerator.register(ModItems.CATNIP_COOKIE_FOOD, Models.GENERATED);
        itemModelGenerator.register(ModItems.CATNIP_COOKIE_FOOD_WITH_FEATHER, Models.GENERATED);
        itemModelGenerator.register(ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_PICKAXE, Models.GENERATED);
        itemModelGenerator.register(ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_SWORD, Models.GENERATED);
        itemModelGenerator.register(ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_SHOVEL, Models.GENERATED);
        itemModelGenerator.register(ModItems.CATNIP_COOKIE_FOOD_WITH_WIND_CHARGE, Models.GENERATED);
        itemModelGenerator.register(ModItems.CATNIP_COOKIE_FOOD_WITH_LAVA_BUCKET, Models.GENERATED);
        itemModelGenerator.register(ModItems.CATNIP_COOKIE_FOOD_WITH_TNT, Models.GENERATED);
        itemModelGenerator.register(ModItems.MINER, Models.GENERATED);
        itemModelGenerator.register(ModItems.INTERLOCK_MINER, Models.GENERATED);
        itemModelGenerator.register(ModItems.BLUE_ICE_UPGRADE_SMITHING_TEMPLATE, Models.GENERATED);

        itemModelGenerator.register(ModItems.BLUE_ICE_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.BLUE_ICE_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.BLUE_ICE_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.BLUE_ICE_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.BLUE_ICE_HOE, Models.HANDHELD);

        itemModelGenerator.registerArmor((ArmorItem) ModItems.BLUE_ICE_BOOTS);
    }
}
