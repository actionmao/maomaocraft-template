package com.actionmao.maomaocraft.recipe;

import com.actionmao.maomaocraft.MaoMaoCraft;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModRecipes {
    public static final RecipeSerializer<BlueIceUpgradeRecipe> BLUE_ICE_UPGRADE_SERIALIZER =
            Registry.register(Registries.RECIPE_SERIALIZER,
                    Identifier.of(MaoMaoCraft.MOD_ID, "blue_ice_upgrade"),
                    new BlueIceUpgradeRecipe.Serializer());

    public static void registerRecipes() {
        // 注册已经在上面完成
        MaoMaoCraft.LOGGER.info("Registering Mod Recipes for " + MaoMaoCraft.MOD_ID);
    }
}