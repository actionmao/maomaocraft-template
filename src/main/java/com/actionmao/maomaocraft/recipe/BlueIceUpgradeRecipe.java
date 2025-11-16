package com.actionmao.maomaocraft.recipe;

import com.actionmao.maomaocraft.component.ModDataComponents;
import com.actionmao.maomaocraft.item.ModItems;
import com.actionmao.maomaocraft.tags.ModItemTags;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.SmithingTransformRecipe;
import net.minecraft.recipe.input.SmithingRecipeInput;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

import java.util.Optional;

public class BlueIceUpgradeRecipe extends SmithingTransformRecipe {
    private static final Ingredient TEMPLATE = Ingredient.ofItems(ModItems.BLUE_ICE_UPGRADE_SMITHING_TEMPLATE);
    private static final Ingredient BASE = Ingredient.fromTag(ModItemTags.BLUE_ICE_UPGRADE_BASE);
    private static final Ingredient ADDITION = Ingredient.ofItems(Items.BLUE_ICE);

    // 用于显示的基础结果
    private static final ItemStack DISPLAY_RESULT = createDisplayStack();

    public BlueIceUpgradeRecipe() {
        super(TEMPLATE, BASE, ADDITION, DISPLAY_RESULT);
    }

    @Override
    public ItemStack craft(SmithingRecipeInput input, RegistryWrapper.WrapperLookup registriesLookup) {
        ItemStack baseStack = input.base();
        ItemStack result = baseStack.copyWithCount(1);

        // 复制原版组件的正确方式
        result.applyUnvalidatedChanges(baseStack.getComponentChanges());

        // 添加蓝冰嵌入组件
        result.set(ModDataComponents.BLUE_ICE_EMBEDDED, true);

        // 添加自定义名称
        Text originalName = baseStack.getName();
        Text customName = Text.translatable("item.maomaocraft.blue_ice_embedded", originalName);
        result.set(DataComponentTypes.CUSTOM_NAME, customName);

        return result;
    }

    @Override
    public boolean matches(SmithingRecipeInput input, World world) {
        // 确保所有槽位都有物品
        if (input.template().isEmpty() || input.base().isEmpty() || input.addition().isEmpty()) {
            return false;
        }

        return TEMPLATE.test(input.template()) &&
                BASE.test(input.base()) &&
                ADDITION.test(input.addition());
    }

    private static ItemStack createDisplayStack() {
        ItemStack stack = new ItemStack(Items.DIAMOND_BOOTS);
        stack.set(ModDataComponents.BLUE_ICE_EMBEDDED, true);
        stack.set(DataComponentTypes.CUSTOM_NAME,
                Text.translatable("item.maomaocraft.blue_ice_embedded",
                        Text.translatable("item.minecraft.diamond_boots")));
        return stack;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.BLUE_ICE_UPGRADE_SERIALIZER;
    }

    public static class Serializer implements RecipeSerializer<BlueIceUpgradeRecipe> {
        public static final MapCodec<BlueIceUpgradeRecipe> CODEC = MapCodec.unit(BlueIceUpgradeRecipe::new);
        public static final PacketCodec<RegistryByteBuf, BlueIceUpgradeRecipe> PACKET_CODEC =
                PacketCodec.unit(new BlueIceUpgradeRecipe());

        @Override
        public MapCodec<BlueIceUpgradeRecipe> codec() {
            return CODEC;
        }

        @Override
        public PacketCodec<RegistryByteBuf, BlueIceUpgradeRecipe> packetCodec() {
            return PACKET_CODEC;
        }
    }
}