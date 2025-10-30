package com.actionmao.maomaocraft.item.custom;

import com.actionmao.maomaocraft.MaoMaoCraft;
import com.actionmao.maomaocraft.item.ModArmorMaterials;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.UUID;

public class ModArmorItem extends ArmorItem {

    // 配置参数 - 可根据需要调整
    private static final double MAX_SPEED = 0.5D; // 最大速度：10格/秒
    private static final double ACCELERATION_RATE = 0.005D; // 加速度：每tick增加的速度
    private static final double DECELERATION_RATE = 0.003D; // 减速度：每tick减少的速度

    // 现在（1.21）
    private static final Identifier SPEED_MODIFIER_ID = Identifier.of(MaoMaoCraft.MOD_ID, "blue_ice_boots_speed");
    private static final TagKey<Block> WOODEN_PLANKS_TAG = TagKey.of(RegistryKeys.BLOCK, Identifier.of("minecraft", "planks"));
    // 存储每个玩家的当前速度
    // 在实际项目中，建议使用更持久化的存储方式
    private double currentSpeed = 0.0D;

    public ModArmorItem(RegistryEntry<ArmorMaterial> material, Type type, Settings settings) {
        super(material, type, settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (!world.isClient() && entity instanceof PlayerEntity player) {
            // 检查是否穿着蓝冰靴子
            if (hasCorrectBoots(player, ModArmorMaterials.BLUE_ICE.value())) {
                handleBootsEffects(player, world);
            } else {
                // 没穿蓝冰靴时重置速度
                resetSpeedModifier(player);
            }
        }
        super.inventoryTick(stack, world, entity, slot, selected);
    }

    private void handleBootsEffects(PlayerEntity player, World world) {
        boolean isSneakingOnPlanks = isSneakingOnWoodenPlanks(player, world);

        if (isSneakingOnPlanks) {
            // 在木板上潜行：加速到最大速度
            acceleratePlayer(player);
        } else {
            // 不在木板上：减速到0
            deceleratePlayer(player);
        }
    }

    private boolean isSneakingOnWoodenPlanks(PlayerEntity player, World world) {
        // 检查玩家是否潜行
        if (!player.isSneaking()) {
            return false;
        }

        // 获取玩家脚下方块的位置
        BlockPos blockPos = BlockPos.ofFloored(player.getX(), player.getY() - 0.1D, player.getZ());
        BlockState blockState = world.getBlockState(blockPos);

        // 检查是否是木板（使用标签系统，兼容所有木板变种）
        return blockState.isIn(WOODEN_PLANKS_TAG);
    }

    private void acceleratePlayer(PlayerEntity player) {
        // 增加速度，但不超过最大值
        currentSpeed = Math.min(currentSpeed + ACCELERATION_RATE, MAX_SPEED);
        applySpeedModifier(player, currentSpeed);
    }

    private void deceleratePlayer(PlayerEntity player) {
        // 减少速度，但不低于0
        currentSpeed = Math.max(currentSpeed - DECELERATION_RATE, 0.0D);

        if (currentSpeed > 0) {
            applySpeedModifier(player, currentSpeed);
        } else {
            resetSpeedModifier(player);
        }
    }

    private void applySpeedModifier(PlayerEntity player, double speed) {
        EntityAttributeInstance movementSpeed = player.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);

        if (movementSpeed != null) {
            // 移除旧的修改器
            movementSpeed.removeModifier(SPEED_MODIFIER_ID);

            // 添加新的速度修改器
            EntityAttributeModifier speedModifier = new EntityAttributeModifier(
                    SPEED_MODIFIER_ID,
                    speed,
                    EntityAttributeModifier.Operation.ADD_VALUE
            );

            movementSpeed.addPersistentModifier(speedModifier);
        }
    }

    private void resetSpeedModifier(PlayerEntity player) {
        EntityAttributeInstance movementSpeed = player.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);
        if (movementSpeed != null) {
            movementSpeed.removeModifier(SPEED_MODIFIER_ID);
        }
        currentSpeed = 0.0D;
    }

    private boolean hasCorrectBoots(PlayerEntity player, ArmorMaterial material) {
        ItemStack boots = player.getInventory().getArmorStack(0);
        return boots.getItem() instanceof ArmorItem armorItem &&
                armorItem.getMaterial().value() == material;
    }
}