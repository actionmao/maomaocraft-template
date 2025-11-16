package com.actionmao.maomaocraft.item;

import com.actionmao.maomaocraft.MaoMaoCraft;
import com.actionmao.maomaocraft.block.ModBlocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    //物品栏组的属性值
    public static final RegistryKey<ItemGroup> CAT_GROUP = register("cat_group");
    public static final RegistryKey<ItemGroup> CAT_GROUP_FOR_FOOD = register("cat_group_for_food");


    //要想注册一个新的物品栏,请使用该方法
    private static RegistryKey<ItemGroup> register(String id) {
        return RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.of(MaoMaoCraft.MOD_ID,id));
    }

    //向物品栏添加物品
    public static void registerItemsToItemGroup(){
        Registry.register(
                Registries.ITEM_GROUP,
                CAT_GROUP,
                ItemGroup.create(ItemGroup.Row.TOP, -1)
                        .displayName(Text.translatable("itemGroup.cat_group"))
                        .icon(() -> new ItemStack(ModItems.CAT_CORE))
                        .entries((displayContext, entries) -> {
                            //cat_group中会展示的物品
                            entries.add(ModItems.CAT_CORE);
                            entries.add(ModItems.RAW_CAT_CORE);
                            entries.add(ModItems.CATNIP);
                            entries.add(ModItems.CATNIP_COOKIE_FOOD);
                            entries.add(ModItems.MINER);
                            entries.add(ModItems.INTERLOCK_MINER);

                            entries.add(ModItems.BLUE_ICE_SWORD);
                            entries.add(ModItems.BLUE_ICE_SHOVEL);
                            entries.add(ModItems.BLUE_ICE_PICKAXE);
                            entries.add(ModItems.BLUE_ICE_AXE);
                            entries.add(ModItems.BLUE_ICE_HOE);
                            entries.add(ModItems.BLUE_ICE_BOOTS);
                            entries.add(ModItems.BLUE_ICE_UPGRADE_SMITHING_TEMPLATE);

                            entries.add(ModBlocks.CAT_CORE_BLOCK);
                            entries.add(ModBlocks.RAW_CAT_CORE_BLOCK);
                            entries.add(ModBlocks.CAT_CORE_ORE);

                            entries.add(ModBlocks.BLUE_ICE_STAIRS);
                            entries.add(ModBlocks.BLUE_ICE_SLAB);
                            entries.add(ModBlocks.BLUE_ICE_BUTTON);
                            entries.add(ModBlocks.BLUE_ICE_PRESSURE_PLATE);
                            entries.add(ModBlocks.BLUE_ICE_FENCE);
                            entries.add(ModBlocks.BLUE_ICE_FENCE_GATE);
                            entries.add(ModBlocks.BLUE_ICE_WALL);
                            entries.add(ModBlocks.BLUE_ICE_DOOR);
                            entries.add(ModBlocks.BLUE_ICE_TRAPDOOR);

                        })
                        .build()
        );

        Registry.register(
                Registries.ITEM_GROUP,
                CAT_GROUP_FOR_FOOD,
                ItemGroup.create(ItemGroup.Row.TOP, -1)
                        .displayName(Text.translatable("itemGroup.cat_group_for_food"))
                        .icon(() -> new ItemStack(ModItems.CATNIP_COOKIE_FOOD))
                        .entries((displayContext, entries) -> {
                            //cat_group_for_food中会展示的物品
                            entries.add(ModItems.CATNIP);
                            entries.add(ModItems.CATNIP_COOKIE_FOOD);
                            entries.add(ModItems.CATNIP_COOKIE_FOOD_WITH_FEATHER);
                            entries.add(ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_PICKAXE);
                            entries.add(ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_SWORD);
                            entries.add(ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_SHOVEL);
                            entries.add(ModItems.CATNIP_COOKIE_FOOD_WITH_WIND_CHARGE);
                            entries.add(ModItems.CATNIP_COOKIE_FOOD_WITH_LAVA_BUCKET);
                            entries.add(ModItems.CATNIP_COOKIE_FOOD_WITH_TNT);
                        })
                        .build()
        );



    }

    //初始化方法
    public static void registerModItemGroups() {
        registerItemsToItemGroup();
        MaoMaoCraft.LOGGER.info("Registering Item Groups");

    }





}
