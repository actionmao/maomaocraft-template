package com.actionmao.maomaocraft.datagen;

import com.actionmao.maomaocraft.block.ModBlocks;
import com.actionmao.maomaocraft.item.ModItemGroups;
import com.actionmao.maomaocraft.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModZHCNLanguageProvider extends FabricLanguageProvider {
    public ModZHCNLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput,"zh_cn", registryLookup);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(ModItems.CAT_CORE, "猫猫核心");
        translationBuilder.add(ModItems.RAW_CAT_CORE, "猫猫核心粗矿");
        translationBuilder.add(ModItems.CATNIP, "猫薄荷");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD, "猫薄荷饼干");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_FEATHER, "羽毛味猫薄荷饼干");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_PICKAXE, "木镐味猫薄荷饼干");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_SWORD, "木剑味猫薄荷饼干");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_SHOVEL, "木锹味猫薄荷饼干");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_WIND_CHARGE, "风弹味猫薄荷饼干");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_LAVA_BUCKET, "岩浆桶味猫薄荷饼干");
        translationBuilder.add(ModItems.CATNIP_COOKIE_FOOD_WITH_TNT, "TNT味猫薄荷饼干");
        translationBuilder.add(ModItems.MINER, "采矿器");
        translationBuilder.add(ModItems.INTERLOCK_MINER, "连锁采矿器");

        translationBuilder.add(ModItems.BLUE_ICE_SWORD, "蓝冰剑");
        translationBuilder.add(ModItems.BLUE_ICE_SHOVEL, "蓝冰铲");
        translationBuilder.add(ModItems.BLUE_ICE_PICKAXE, "蓝冰镐");
        translationBuilder.add(ModItems.BLUE_ICE_AXE, "蓝冰斧");
        translationBuilder.add(ModItems.BLUE_ICE_HOE, "蓝冰锄");
        translationBuilder.add(ModItems.BLUE_ICE_BOOTS, "蓝冰靴");

        translationBuilder.add(ModBlocks.CAT_CORE_BLOCK, "猫猫核心块");
        translationBuilder.add(ModBlocks.RAW_CAT_CORE_BLOCK, "猫猫核心粗矿块");
        translationBuilder.add(ModBlocks.CAT_CORE_ORE, "猫猫核心矿石");

        translationBuilder.add(ModBlocks.BLUE_ICE_STAIRS, "蓝冰台阶");
        translationBuilder.add(ModBlocks.BLUE_ICE_SLAB, "蓝冰半砖");
        translationBuilder.add(ModBlocks.BLUE_ICE_BUTTON, "蓝冰按钮");
        translationBuilder.add(ModBlocks.BLUE_ICE_PRESSURE_PLATE, "蓝冰压力板");
        translationBuilder.add(ModBlocks.BLUE_ICE_FENCE, "蓝冰栅栏");
        translationBuilder.add(ModBlocks.BLUE_ICE_FENCE_GATE, "蓝冰栅栏门");
        translationBuilder.add(ModBlocks.BLUE_ICE_WALL, "蓝冰墙");
        translationBuilder.add(ModBlocks.BLUE_ICE_DOOR, "蓝冰门");
        translationBuilder.add(ModBlocks.BLUE_ICE_TRAPDOOR, "蓝冰活板门");

        translationBuilder.add(ModItemGroups.CAT_GROUP, "猫猫物品组");
        translationBuilder.add(ModItemGroups.CAT_GROUP_FOR_FOOD, "猫猫食品组");

        translationBuilder.add("item.maomaocraft.miner.shift_tooltip", "\u00A7a隔空采集矿物\u00A7r");
        translationBuilder.add("item.maomaocraft.miner.tooltip", "按下\u00A7a[SHIFT]\u00A7r查看更多信息");
        translationBuilder.add(ModItems.BLUE_ICE_UPGRADE_SMITHING_TEMPLATE, "蓝冰锻造模板");
        translationBuilder.add("item.maomaocraft.blue_ice_upgrade_smithing_template.applies_to", "装备");
        translationBuilder.add("item.maomaocraft.blue_ice_upgrade_smithing_template.ingredients", "蓝冰");
        translationBuilder.add("item.maomaocraft.blue_ice_upgrade_smithing_template.base_slot_description", "放入盔甲");
        translationBuilder.add("item.maomaocraft.blue_ice_upgrade_smithing_template.additions_slot_description", "放入蓝冰");
        translationBuilder.add("upgrade.maomaocraft.blue_ice_upgrade", "蓝冰嵌入");
        translationBuilder.add("item.maomaocraft.blue_ice_embedded", "%s（蓝冰）");
    }
}
