package com.actionmao.maomaocraft.datagen;

import com.actionmao.maomaocraft.block.ModBlocks;
import com.actionmao.maomaocraft.item.ModItemGroups;
import com.actionmao.maomaocraft.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;
//数据生成 -> 简化语言文件的生成
//Translate -> English(US)
public class ModENUSLanguageProvider extends FabricLanguageProvider {
    //构造方法
    public ModENUSLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, "en_us", registryLookup);
    }

    //成员方法
    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup wrapperLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(ModItems.CAT_CORE, "Cat Core");
        translationBuilder.add(ModItems.RAW_CAT_CORE, "Raw Cat Core");
        translationBuilder.add(ModItems.CATNIP, "Catnip");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD, "Catnip Cookie Food");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_FEATHER, "Catnip Cookie Food With Feather");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_PICKAXE, "Catnip Cookie Food With Wooden Pickaxe");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_SWORD, "Catnip Cookie Food With Wooden Sword");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_SHOVEL, "Catnip Cookie Food With Wooden Shovel");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_WIND_CHARGE, "Catnip Cookie Food With Wind Charge");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_LAVA_BUCKET, "Catnip Cookie Food With Lava Bucket");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_TNT, "Catnip Cookie Food With TNT");
        translationBuilder.add(ModItems.MINER, "Miner");
        translationBuilder.add(ModItems.INTERLOCK_MINER, "Interlock Miner");

        translationBuilder.add(ModItems.BLUE_ICE_SWORD, "Blue Ice Sword");
        translationBuilder.add(ModItems.BLUE_ICE_SHOVEL, "Blue Ice Shovel");
        translationBuilder.add(ModItems.BLUE_ICE_PICKAXE, "Blue Ice Pickaxe");
        translationBuilder.add(ModItems.BLUE_ICE_AXE, "Blue Ice Axe");
        translationBuilder.add(ModItems.BLUE_ICE_HOE, "Blue Ice Hoe");
        translationBuilder.add(ModItems.BLUE_ICE_BOOTS, "Blue Ice Boots");

        translationBuilder.add(ModBlocks.CAT_CORE_BLOCK, "Cat Core Block");
        translationBuilder.add(ModBlocks.RAW_CAT_CORE_BLOCK, "Raw Cat Core Block");
        translationBuilder.add(ModBlocks.CAT_CORE_ORE, "Cat Core Ore");

        translationBuilder.add(ModBlocks.BLUE_ICE_STAIRS, "Blue Ice Stairs");
        translationBuilder.add(ModBlocks.BLUE_ICE_SLAB, "Blue Ice Slab");
        translationBuilder.add(ModBlocks.BLUE_ICE_BUTTON, "Blue Ice Button");
        translationBuilder.add(ModBlocks.BLUE_ICE_PRESSURE_PLATE, "Blue Ice Pressure Plate");
        translationBuilder.add(ModBlocks.BLUE_ICE_FENCE, "Blue Ice Fence");
        translationBuilder.add(ModBlocks.BLUE_ICE_FENCE_GATE, "Blue Ice Fence Gate");
        translationBuilder.add(ModBlocks.BLUE_ICE_WALL, "Blue Ice Wall");
        translationBuilder.add(ModBlocks.BLUE_ICE_DOOR, "Blue Ice Door");
        translationBuilder.add(ModBlocks.BLUE_ICE_TRAPDOOR, "Blue Ice Trapdoor");

        translationBuilder.add(ModItemGroups.CAT_GROUP, "Cat Group");
        translationBuilder.add(ModItemGroups.CAT_GROUP_FOR_FOOD, "Cat Group For Food");

        translationBuilder.add("item.maomaocraft.miner.shift_tooltip", "\u00A7aA tool used to mine ores without touching the ore.\u00A7r");
        translationBuilder.add("item.maomaocraft.miner.tooltip", "Hold \u00A7a[SHIFT]\u00A7r for more information.");
        translationBuilder.add(ModItems.BLUE_ICE_UPGRADE_SMITHING_TEMPLATE, "Blue Ice Upgrade Smithing Template");
        translationBuilder.add("item.maomaocraft.blue_ice_upgrade_smithing_template.applies_to", "Equipment");
        translationBuilder.add("item.maomaocraft.blue_ice_upgrade_smithing_template.ingredients", "Blue Ice");
        translationBuilder.add("item.maomaocraft.blue_ice_upgrade_smithing_template.base_slot_description", "Put armor");
        translationBuilder.add("item.maomaocraft.blue_ice_upgrade_smithing_template.additions_slot_description", "Put Blue Ice");
        translationBuilder.add("upgrade.maomaocraft.blue_ice_upgrade", "Blue Ice Embedding");
        translationBuilder.add("item.maomaocraft.blue_ice_embedded", "%s (Blue Ice)");
    }
}
