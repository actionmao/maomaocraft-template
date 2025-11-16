package com.actionmao.maomaocraft.item;

import com.actionmao.maomaocraft.MaoMaoCraft;
import com.actionmao.maomaocraft.item.custom.CatnipCookieFoodWithTnt;
import com.actionmao.maomaocraft.item.custom.Miner;
import com.actionmao.maomaocraft.item.custom.ModArmorItem;
import net.fabricmc.fabric.api.item.v1.FabricItem;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;

public class ModItems {
    //物品注册
    public static final Item CAT_CORE = registerItems("cat_core", new Item(new Item.Settings()));
    public static final Item RAW_CAT_CORE = registerItems("raw_cat_core", new Item(new Item.Settings()));
    public static final Item CATNIP_COOKIE_FOOD = registerItems("catnip_cookie_food", new Item(new Item.Settings().food(ModFoodComponents.CATNIP_COOKIE_FOOD)));
    public static final Item CATNIP_COOKIE_FOOD_WITH_FEATHER = registerItems("catnip_cookie_food_with_feather", new Item(new Item.Settings().food(ModFoodComponents.CATNIP_COOKIE_FOOD_WITH_FEATHER)));
    public static final Item CATNIP_COOKIE_FOOD_WITH_WOODEN_PICKAXE = registerItems("catnip_cookie_food_with_wooden_pickaxe", new Item(new Item.Settings().food(ModFoodComponents.CATNIP_COOKIE_FOOD_WITH_WOODEN_PICKAXE)));
    public static final Item CATNIP_COOKIE_FOOD_WITH_WOODEN_SWORD = registerItems("catnip_cookie_food_with_wooden_sword", new Item(new Item.Settings().food(ModFoodComponents.CATNIP_COOKIE_FOOD_WITH_WOODEN_SWORD)));
    public static final Item CATNIP_COOKIE_FOOD_WITH_WOODEN_SHOVEL = registerItems("catnip_cookie_food_with_wooden_shovel", new Item(new Item.Settings().food(ModFoodComponents.CATNIP_COOKIE_FOOD_WITH_WOODEN_SHOVEL)));
    public static final Item CATNIP_COOKIE_FOOD_WITH_WIND_CHARGE = registerItems("catnip_cookie_food_with_wind_charge", new Item(new Item.Settings().food(ModFoodComponents.CATNIP_COOKIE_FOOD_WITH_WIND_CHARGE)));
    public static final Item CATNIP_COOKIE_FOOD_WITH_LAVA_BUCKET = registerItems("catnip_cookie_food_with_lava_bucket", new Item(new Item.Settings().food(ModFoodComponents.CATNIP_COOKIE_FOOD_WITH_LAVA_BUCKET)));
    public static final Item CATNIP_COOKIE_FOOD_WITH_TNT = registerItems("catnip_cookie_food_with_tnt", new CatnipCookieFoodWithTnt(new Item.Settings().food(ModFoodComponents.CATNIP_COOKIE_FOOD_WITH_TNT)));
    public static final Item CATNIP = registerItems("catnip", new Item(new Item.Settings()));
    public static final Item MINER = registerItems("miner", new Miner(new Item.Settings().maxDamage(127), false, 1, 64));
    public static final Item INTERLOCK_MINER = registerItems("interlock_miner", new Miner(new Item.Settings().maxDamage(2047), true, 1, 128));
    // ModItems.java - 在物品注册类中添加
    // ModItems.java - 在物品注册类中添加
    // 在 ModItems.java 中确保正确注册锻造模板
    public static final Item BLUE_ICE_UPGRADE_SMITHING_TEMPLATE = registerItems("blue_ice_upgrade_smithing_template",
            new SmithingTemplateItem(
                    Text.translatable("item.maomaocraft.blue_ice_upgrade_smithing_template.applies_to"),
                    Text.translatable("item.maomaocraft.blue_ice_upgrade_smithing_template.ingredients"),
                    Text.translatable("upgrade.maomaocraft.blue_ice_upgrade"),
                    Text.translatable("item.maomaocraft.blue_ice_upgrade_smithing_template.base_slot_description"),
                    Text.translatable("item.maomaocraft.blue_ice_upgrade_smithing_template.additions_slot_description"),
                    getBlueIceUpgradeEmptyBaseSlotTextures(),
                    getBlueIceUpgradeEmptyAdditionsSlotTextures()
            ));

    private static List<Identifier> getBlueIceUpgradeEmptyBaseSlotTextures() {
        return List.of(
                Identifier.ofVanilla("item/empty_armor_slot_helmet"),
                Identifier.ofVanilla("item/empty_armor_slot_chestplate"),
                Identifier.ofVanilla("item/empty_armor_slot_leggings"),
                Identifier.ofVanilla("item/empty_armor_slot_boots")
        );
    }

    private static List<Identifier> getBlueIceUpgradeEmptyAdditionsSlotTextures() {
        return List.of(Identifier.ofVanilla("item/empty_slot_ice"));
    }

    public static final Item BLUE_ICE_SWORD = registerItems("blue_ice_sword", new SwordItem(ModToolMaterials.BLUE_ICE,
            new Item.Settings().attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.BLUE_ICE, 3, -2.0f))));

    public static final Item BLUE_ICE_SHOVEL = registerItems("blue_ice_shovel", new ShovelItem(ModToolMaterials.BLUE_ICE,
            new Item.Settings().attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials.BLUE_ICE, 1.5f, -3.0f))));

    public static final Item BLUE_ICE_PICKAXE = registerItems("blue_ice_pickaxe", new PickaxeItem(ModToolMaterials.BLUE_ICE,
            new Item.Settings().attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials.BLUE_ICE, 1.5f, -2.8f))));

    public static final Item BLUE_ICE_AXE = registerItems("blue_ice_axe", new AxeItem(ModToolMaterials.BLUE_ICE,
            new Item.Settings().attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials.BLUE_ICE, 6.0f, -3.2f))));

    public static final Item BLUE_ICE_HOE = registerItems("blue_ice_hoe", new HoeItem(ModToolMaterials.BLUE_ICE,
            new Item.Settings().attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials.BLUE_ICE, -4.0f, 0.0f))));

    public static final Item BLUE_ICE_BOOTS = registerItems("blue_ice_boots", new ModArmorItem(ModArmorMaterials.BLUE_ICE, ArmorItem.Type.BOOTS,
            new Item.Settings().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(1))));
    //普通物品注册
    //要想注册一个新的物品,请使用该方法
    public static Item registerItems(String id, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MaoMaoCraft.MOD_ID, id), item);
    }

    //将物品加入到物品栏中(通过Fabric API)
    public static void addItemToIG(FabricItemGroupEntries fabricItemGroupEntries) {
        fabricItemGroupEntries.add(CAT_CORE);
    }

    //静态初始化方法
    //模组调用时被调用
    //特性:加载该方法,使本类的所有static关键字加载进Minecraft中
    public static void registerModItems() {
        //Fabric实现添加物品至原版物品栏中(分类:原材料)
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItems::addItemToIG);


        //输出日志
        MaoMaoCraft.LOGGER.info("Registering Items");
    }
}
