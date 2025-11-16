package com.actionmao.maomaocraft.datagen;

import com.actionmao.maomaocraft.MaoMaoCraft;
import com.actionmao.maomaocraft.block.ModBlocks;
import com.actionmao.maomaocraft.component.ModDataComponents;
import com.actionmao.maomaocraft.item.ModItems;
import com.actionmao.maomaocraft.recipe.BlueIceUpgradeRecipe;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.*;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.CampfireCookingRecipe;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.concurrent.CompletableFuture;

//数据生成 -> 简化所有与原版合成有关(如:工作台,熔炉,高炉)操作
public class ModRecipesProvider extends FabricRecipeProvider {
    //放入炉内的物品就是list集合中的每一个参数, 预期的生成物叫做cat_core
    //list集合中的元素就在list.of()的括号中
    public static final List<ItemConvertible> CAT_CORE = List.of(ModItems.RAW_CAT_CORE, ModBlocks.CAT_CORE_ORE);


    //构造方法
    public ModRecipesProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }


    //数据生成用于合成的成员方法
    @Override
    public void generate(RecipeExporter recipeExporter) {
        //mao_core与mao_core_block可逆合成
        offerReversibleCompactingRecipes(recipeExporter, RecipeCategory.MISC, ModItems.CAT_CORE,
                RecipeCategory.BUILDING_BLOCKS, ModBlocks.CAT_CORE_BLOCK);
        //raw_mao_core与raw_mao_core_block可逆合成
        offerReversibleCompactingRecipes(recipeExporter, RecipeCategory.MISC, ModItems.RAW_CAT_CORE,
                RecipeCategory.BUILDING_BLOCKS, ModBlocks.RAW_CAT_CORE_BLOCK);

        //冶炼raw_mao_core
        //ModItems中的mao_core ->生成物
        //1.熔炉
        offerSmelting(recipeExporter, CAT_CORE, RecipeCategory.MISC, ModItems.CAT_CORE, 0.5F, 20, "mao_core");
        //2.高炉
        offerBlasting(recipeExporter, CAT_CORE, RecipeCategory.MISC, ModItems.CAT_CORE, 0.5F, 10, "mao_core");
        //3.营火
        offerFoodCookingRecipe(recipeExporter, "campfire_cooking", RecipeSerializer.CAMPFIRE_COOKING, CampfireCookingRecipe::new,
                60, ModItems.RAW_CAT_CORE, ModItems.CAT_CORE, 0.35F);


        //有序合成
        //Miner
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.MINER, 1)
                .pattern("###")
                .pattern("#*#")
                .pattern("###")
                .input('#', Ingredient.ofItems(Items.IRON_BLOCK))
                .input('*', Ingredient.ofItems(Items.NETHERITE_INGOT))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.NETHERITE_INGOT))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "miner"));
        //Interlock Miner
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.INTERLOCK_MINER, 1)
                .pattern("###")
                .pattern("#*#")
                .pattern("###")
                .input('*', Ingredient.ofItems(ModItems.MINER))
                .input('#', Ingredient.ofItems(Items.END_CRYSTAL))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.NETHERITE_INGOT))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "interlock_miner"));

        //Blue Ice Boots
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.BLUE_ICE_BOOTS, 1)
                .pattern("# #")
                .pattern("# #")
                .input('#', Ingredient.ofItems(Items.BLUE_ICE))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.BLUE_ICE))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "blue_ice_boots"));

        //Clay
        //合成方式:3个mud排成一排
        //clay ->生成物
        //criterion -> 解锁配方条件是:玩家拥有mud
        //offerTo -> 确保解锁配方的json文件生成在data/maomaocraft/recipe下
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, Items.CLAY, 3)
                .pattern("###").input('#', Ingredient.ofItems(Items.MUD))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.MUD))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "mud_to_clay"));

        //无序合成

        //Mao Core Ore
        //合成方式:1个stone和一个raw_mao_core
        //生成物:mao_core_ore(就是原矿方块)
        //criterion -> 解锁配方条件是:玩家拥有raw_mao_core或stone中的一个
        //offerTo -> 确保解锁配方的json文件生成在data/maomaocraft/recipe下
        ShapelessRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CAT_CORE_ORE)
                .input(ModItems.RAW_CAT_CORE)
                .input(Items.STONE)
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.RAW_CAT_CORE))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.STONE))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "cat_core_ore"));

        //Catnip Cookie Food
        //合成方式:1个wheat和1个catnip
        //生成物:catnip_cookie_food
        //criterion -> 解锁配方条件是:玩家拥有raw_mao_core或stone中的一个
        //offerTo -> 确保解锁配方的json文件生成在data/maomaocraft/recipe下
        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CATNIP_COOKIE_FOOD)
                .input(ModItems.CATNIP)
                .input(Items.WHEAT)
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CATNIP))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.WHEAT))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "catnip_cookie_food"));

        //Catnip Cookie Food With Feather
        //catnip,wheat,wooden pickaxe,cat core
        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CATNIP_COOKIE_FOOD_WITH_FEATHER)
                .input(ModItems.CATNIP).input(Items.WHEAT).input(Items.FEATHER).input(ModItems.CAT_CORE)
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CATNIP))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.WHEAT))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.FEATHER))
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CAT_CORE))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "catnip_cookie_food_with_feather"));

        //Catnip Cookie Food With Wooden Pickaxe
        //catnip,wheat,wooden pickaxe,cat core
        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_PICKAXE)
                .input(ModItems.CATNIP).input(Items.WHEAT).input(Items.WOODEN_PICKAXE).input(ModItems.CAT_CORE)
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CATNIP))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.WHEAT))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.WOODEN_PICKAXE))
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CAT_CORE))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "catnip_cookie_food_with_wooden_pickaxe"));


        //Catnip Cookie Food With Wooden Sword
        //catnip,wheat,wooden sword,cat core
        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_SWORD)
                .input(ModItems.CATNIP).input(Items.WHEAT).input(Items.WOODEN_SWORD).input(ModItems.CAT_CORE)
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CATNIP))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.WHEAT))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.WOODEN_SWORD))
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CAT_CORE))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "catnip_cookie_food_with_wooden_sword"));

        //Catnip Cookie Food With Wooden Shovel
        //catnip,wheat,wooden shovel,cat core
        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CATNIP_COOKIE_FOOD_WITH_WOODEN_SHOVEL)
                .input(ModItems.CATNIP).input(Items.WHEAT).input(Items.WOODEN_SHOVEL).input(ModItems.CAT_CORE)
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CATNIP))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.WHEAT))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.WOODEN_SHOVEL))
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CAT_CORE))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "catnip_cookie_food_with_wooden_shovel"));

        //Catnip Cookie Food With Wind Charge
        //catnip,wheat,wind charge,cat core
        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CATNIP_COOKIE_FOOD_WITH_WIND_CHARGE)
                .input(ModItems.CATNIP).input(Items.WHEAT).input(Items.WIND_CHARGE).input(ModItems.CAT_CORE)
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CATNIP))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.WHEAT))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.WIND_CHARGE))
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CAT_CORE))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "catnip_cookie_food_with_wind_charge"));

        //Catnip Cookie Food With Lava Bucket
        //catnip,wheat,lava bucket,cat core
        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CATNIP_COOKIE_FOOD_WITH_LAVA_BUCKET)
                .input(ModItems.CATNIP).input(Items.WHEAT).input(Items.LAVA_BUCKET).input(ModItems.CAT_CORE)
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CATNIP))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.WHEAT))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.LAVA_BUCKET))
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CAT_CORE))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "catnip_cookie_food_with_lava_bucket"));

        //Catnip Cookie Food With TNT
        //catnip,wheat,tnt,cat core
        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.CATNIP_COOKIE_FOOD_WITH_TNT)
                .input(ModItems.CATNIP).input(Items.WHEAT).input(Items.TNT).input(ModItems.CAT_CORE)
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CATNIP))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.WHEAT))
                .criterion("has_item", RecipeProvider.conditionsFromItem(Items.TNT))
                .criterion("has_item", RecipeProvider.conditionsFromItem(ModItems.CAT_CORE))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "catnip_cookie_food_with_tnt"));

        generateSmithingRecipes(recipeExporter);


    }

    /**
     * 1.21 新增：生成锻造配方数据
     * 为所有支持的装备生成蓝冰升级配方
     */
    private void generateSmithingRecipes(RecipeExporter recipeExporter) {
        // 为每种装备类型生成单独的锻造配方
        generateSmithingRecipeForItem(recipeExporter, Items.LEATHER_BOOTS);
        generateSmithingRecipeForItem(recipeExporter, Items.LEATHER_LEGGINGS);
        generateSmithingRecipeForItem(recipeExporter, Items.LEATHER_CHESTPLATE);
        generateSmithingRecipeForItem(recipeExporter, Items.LEATHER_HELMET);

        generateSmithingRecipeForItem(recipeExporter, Items.CHAINMAIL_BOOTS);
        generateSmithingRecipeForItem(recipeExporter, Items.CHAINMAIL_LEGGINGS);
        generateSmithingRecipeForItem(recipeExporter, Items.CHAINMAIL_CHESTPLATE);
        generateSmithingRecipeForItem(recipeExporter, Items.CHAINMAIL_HELMET);

        generateSmithingRecipeForItem(recipeExporter, Items.IRON_BOOTS);
        generateSmithingRecipeForItem(recipeExporter, Items.IRON_LEGGINGS);
        generateSmithingRecipeForItem(recipeExporter, Items.IRON_CHESTPLATE);
        generateSmithingRecipeForItem(recipeExporter, Items.IRON_HELMET);

        generateSmithingRecipeForItem(recipeExporter, Items.GOLDEN_BOOTS);
        generateSmithingRecipeForItem(recipeExporter, Items.GOLDEN_LEGGINGS);
        generateSmithingRecipeForItem(recipeExporter, Items.GOLDEN_CHESTPLATE);
        generateSmithingRecipeForItem(recipeExporter, Items.GOLDEN_HELMET);

        generateSmithingRecipeForItem(recipeExporter, Items.DIAMOND_BOOTS);
        generateSmithingRecipeForItem(recipeExporter, Items.DIAMOND_LEGGINGS);
        generateSmithingRecipeForItem(recipeExporter, Items.DIAMOND_CHESTPLATE);
        generateSmithingRecipeForItem(recipeExporter, Items.DIAMOND_HELMET);

        generateSmithingRecipeForItem(recipeExporter, Items.NETHERITE_BOOTS);
        generateSmithingRecipeForItem(recipeExporter, Items.NETHERITE_LEGGINGS);
        generateSmithingRecipeForItem(recipeExporter, Items.NETHERITE_CHESTPLATE);
        generateSmithingRecipeForItem(recipeExporter, Items.NETHERITE_HELMET);
    }

    /**
     * 为单个装备生成蓝冰升级锻造配方
     */
    private void generateSmithingRecipeForItem(RecipeExporter recipeExporter, ItemConvertible baseItem) {
        String itemName = baseItem.asItem().toString().replace("minecraft:", "");

        SmithingTransformRecipeJsonBuilder.create(
                        Ingredient.ofItems(ModItems.BLUE_ICE_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.ofItems(baseItem),
                        Ingredient.ofItems(Items.BLUE_ICE),
                        RecipeCategory.COMBAT,
                        baseItem.asItem() // 使用基础物品作为结果，实际结果在代码中处理
                )
                .criterion("has_blue_ice", conditionsFromItem(Items.BLUE_ICE))
                .criterion("has_template", conditionsFromItem(ModItems.BLUE_ICE_UPGRADE_SMITHING_TEMPLATE))
                .criterion("has_base_item", conditionsFromItem(baseItem))
                .offerTo(recipeExporter, Identifier.of(MaoMaoCraft.MOD_ID, "blue_ice_upgrade_" + itemName));
    }
}
