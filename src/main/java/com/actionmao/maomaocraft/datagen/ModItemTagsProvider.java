package com.actionmao.maomaocraft.datagen;

import com.actionmao.maomaocraft.MaoMaoCraft;
import com.actionmao.maomaocraft.item.ModItems;
import com.actionmao.maomaocraft.tags.ModItemTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends FabricTagProvider.ItemTagProvider {


    public ModItemTagsProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.BLUE_ICE_BOOTS);
        // 蓝冰升级基础标签 - 包含所有可升级的盔甲
        getOrCreateTagBuilder(ModItemTags.BLUE_ICE_UPGRADE_BASE)
                // 皮革盔甲
                .add(Items.LEATHER_BOOTS)
                .add(Items.LEATHER_LEGGINGS)
                .add(Items.LEATHER_CHESTPLATE)
                .add(Items.LEATHER_HELMET)
                // 锁链盔甲
                .add(Items.CHAINMAIL_BOOTS)
                .add(Items.CHAINMAIL_LEGGINGS)
                .add(Items.CHAINMAIL_CHESTPLATE)
                .add(Items.CHAINMAIL_HELMET)
                // 铁盔甲
                .add(Items.IRON_BOOTS)
                .add(Items.IRON_LEGGINGS)
                .add(Items.IRON_CHESTPLATE)
                .add(Items.IRON_HELMET)
                // 金盔甲
                .add(Items.GOLDEN_BOOTS)
                .add(Items.GOLDEN_LEGGINGS)
                .add(Items.GOLDEN_CHESTPLATE)
                .add(Items.GOLDEN_HELMET)
                // 钻石盔甲
                .add(Items.DIAMOND_BOOTS)
                .add(Items.DIAMOND_LEGGINGS)
                .add(Items.DIAMOND_CHESTPLATE)
                .add(Items.DIAMOND_HELMET)
                // 下界合金盔甲
                .add(Items.NETHERITE_BOOTS)
                .add(Items.NETHERITE_LEGGINGS)
                .add(Items.NETHERITE_CHESTPLATE)
                .add(Items.NETHERITE_HELMET);

        // 原版的可修剪盔甲标签（如果需要）
        getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.BLUE_ICE_BOOTS);

        MaoMaoCraft.LOGGER.info("Generated mod item tags");
    }
}
