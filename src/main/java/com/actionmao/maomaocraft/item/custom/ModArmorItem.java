package com.actionmao.maomaocraft.item.custom;

import com.actionmao.maomaocraft.MaoMaoCraft;
import com.actionmao.maomaocraft.component.ModDataComponents;
import com.actionmao.maomaocraft.item.ModArmorMaterials;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ModArmorItem extends ArmorItem {

    // 配置参数 - 可根据需要调整
    private static final double MAX_SPEED = 0.5D; // 最大速度
    private static final double ACCELERATION_RATE = 0.005D; // 加速度
    private static final double DECELERATION_RATE = 0.01D; // 减速度
    private int tntUseCount = 0;

    // 标识符定义
    private static final Identifier SPEED_MODIFIER_ID = Identifier.of(MaoMaoCraft.MOD_ID, "boots_with_blue_ice_speed");

    // 修复：使用Map存储每个玩家的速度状态，解决状态共享问题
    private final Map<UUID, PlayerSpeedData> playerSpeedMap = new HashMap<>();

    // 玩家速度数据内部类
    private static class PlayerSpeedData {
        double currentSpeed;
        long lastUpdateTime;

        PlayerSpeedData(double speed) {
            this.currentSpeed = speed;
            this.lastUpdateTime = System.currentTimeMillis();
        }
    }

    public ModArmorItem(RegistryEntry<ArmorMaterial> material, Type type, Settings settings) {
        super(material, type, settings);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (!world.isClient() && entity instanceof PlayerEntity player) {
            // 检查是否穿着蓝冰靴子
            if (hasCorrectBoots(player, ModArmorMaterials.BLUE_ICE.value())) {
                //主手上有木板 -> 替换脚下方块
                handlePlanksReplacement(player);
                //有木板的同时副手有TNT
                handleTNTReplacement(player);
                handleBootsEffects(player, world);
            } else {
                // 没穿蓝冰靴时重置速度并清理数据
                resetSpeedModifier(player);
                cleanUpOldData(); // 定期清理过期数据
            }
        }
        super.inventoryTick(stack, world, entity, slot, selected);
    }

    private void handleTNTReplacement(PlayerEntity player) {
        World world = player.getWorld();

        // 1. 检查副手是否持有TNT
        ItemStack offHandStack = player.getOffHandStack();
        if (offHandStack.getItem() != Items.TNT) {
            return; // 副手不是TNT，退出
        }

        //2. 检查玩家x/z轴四周是否至少有一个方块（东、西、南、北）
        BlockPos playerPos = player.getBlockPos(); // 玩家所在方块坐标
        if (!hasAdjacentBlock(world, playerPos)) {
            return; // 四周无方块，不满足条件
        }
        // 获取玩家脚下方块的位置
        BlockPos blockPos = BlockPos.ofFloored(player.getX(), player.getY() - 0.01D, player.getZ());

        breakBlocksIn3x3x3(world, player, blockPos);
        tntUseCount++;


        // 5. 消耗副手的TNT（减少1个）
        if (tntUseCount % 4 == 0) {
            offHandStack.decrement(1);
            tntUseCount = 0;
        }

    }

    // 破坏3×3×3范围内的方块
    private void breakBlocksIn3x3x3(World world, PlayerEntity player, BlockPos centerPos) {
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                for (int dz = -2; dz <= 2; dz++) {
                    // 计算当前遍历的方块坐标
                    BlockPos targetPos = centerPos.add(dx, dy + 2, dz);

                    // 检查方块是否在世界建造范围内
                    if (!world.isInBuildLimit(targetPos)) {
                        continue;
                    }

                    // 6. 检查玩家是否有权限修改该位置（如禁止破坏区域）
                    if (!world.canPlayerModifyAt(player, centerPos)) {
                        return;
                    }

                    // 7. 替换脚下方块为目标木板
                    if (dy == 0 && (dx == 2 || dx == -2 || dz == 2 || dz == -2)) {
                        world.setBlockState(targetPos, Blocks.SEA_LANTERN.getDefaultState(),
                                Block.NOTIFY_ALL | Block.REDRAW_ON_MAIN_THREAD); // 同步到客户端
                    } else {
                        world.setBlockState(targetPos, Blocks.BLUE_ICE.getDefaultState(),
                                Block.NOTIFY_ALL | Block.REDRAW_ON_MAIN_THREAD); // 同步到客户端
                    }


                }
            }
        }
        // 遍历x从-1到1，y从-1到1，z从-1到1（共3×3×3=27个方块）
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                for (int dz = -1; dz <= 1; dz++) {
                    // 计算当前遍历的方块坐标
                    BlockPos targetPos = centerPos.add(dx, dy + 2, dz);

                    // 检查方块是否在世界建造范围内
                    if (!world.isInBuildLimit(targetPos)) {
                        continue;
                    }

                    // 检查玩家是否有权限破坏该方块（如禁止破坏区域）
                    if (!world.canPlayerModifyAt(player, targetPos)) {
                        continue;
                    }

                    // 破坏方块（会自动掉落物品，与玩家手动破坏行为一致）
                    // 第二个参数：是否播放破坏音效；第三个参数：破坏者（用于经验掉落等）
                    world.breakBlock(targetPos, true, player);
                }
            }
        }
    }

    // 检查玩家x/z轴四周（东、西、南、北）是否有至少一个非空气方块
    private boolean hasAdjacentBlock(World world, BlockPos playerPos) {
        // 东（x+1）、西（x-1）、南（z+1）、北（z-1）四个方向的方块
        BlockPos east = playerPos.east();
        BlockPos west = playerPos.west();
        BlockPos south = playerPos.south();
        BlockPos north = playerPos.north();

        // 只要有一个方向不是空气，就满足条件
        return !world.getBlockState(east).isAir()
                || !world.getBlockState(west).isAir()
                || !world.getBlockState(south).isAir()
                || !world.getBlockState(north).isAir();
    }

    private void handleBootsEffects(PlayerEntity player, World world) {
        boolean isOnCorrectPlanks = isOnCorrectPlanks(player, world);

        if (isOnCorrectPlanks) {
            // 在上：加速到最大速度
            acceleratePlayer(player);
        } else {
            // 不在木板上：减速到0
            deceleratePlayer(player);
        }
    }

    private boolean isOnCorrectPlanks(PlayerEntity player, World world) {
        // 获取玩家脚下方块的位置
        BlockPos blockPos = BlockPos.ofFloored(player.getX(), player.getY() - 0.01D, player.getZ());
        BlockState blockState = world.getBlockState(blockPos);

        // 检查是否是木板方块（使用标签系统，兼容所有木板变种）
        return blockState.isIn(BlockTags.PLANKS);
    }

    private void acceleratePlayer(PlayerEntity player) {
        // 获取或创建玩家的速度数据
        PlayerSpeedData data = getPlayerSpeedData(player);

        // 增加速度，但不超过最大值
        data.currentSpeed = Math.min(data.currentSpeed + ACCELERATION_RATE, MAX_SPEED);
        data.lastUpdateTime = System.currentTimeMillis();

        applySpeedModifier(player, data.currentSpeed);
    }

    private void deceleratePlayer(PlayerEntity player) {
        // 获取玩家的速度数据
        PlayerSpeedData data = playerSpeedMap.get(player.getUuid());
        if (data == null) {
            // 如果没有数据，说明玩家之前没有加速，直接返回
            resetSpeedModifier(player);
            return;
        }

        // 减少速度，但不低于0
        data.currentSpeed = Math.max(data.currentSpeed - DECELERATION_RATE, 0.0D);
        data.lastUpdateTime = System.currentTimeMillis();

        if (data.currentSpeed > 0) {
            //表示速度大于0

            applySpeedModifier(player, data.currentSpeed);
        } else {
            // 速度为0时重置并移除数据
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

    private void handlePlanksReplacement(PlayerEntity player) {
        // 1. 检查主手是否持有木板（通过标签匹配所有木板类型）
        ItemStack mainHandStack = player.getMainHandStack();
        if (mainHandStack.isEmpty() || !mainHandStack.isIn(ItemTags.PLANKS)) {
            return; // 主手无木板，退出
        }

        // 2. 计算玩家脚下的方块位置
        // 获取玩家脚下方块的位置
        World world = player.getWorld();
        BlockPos blockPos = BlockPos.ofFloored(player.getX(), player.getY() - 0.01D, player.getZ());

        // 3. 检查位置是否在世界边界内
        if (!world.isInBuildLimit(blockPos)) {
            return;
        }

        // 4. 获取手中木板对应的方块（如橡木木板对应橡木方块）
        Block targetBlock = Block.getBlockFromItem(mainHandStack.getItem());
        if (targetBlock == Blocks.AIR) { // 防御性检查（理论上木板都对应方块）
            return;
        }

        // 5. 检查脚下方块是否已为目标木板（避免重复替换消耗）
        BlockState currentState = world.getBlockState(blockPos);
        if (currentState.isOf(targetBlock)) {
            return;
        }

        // 6. 检查玩家是否有权限修改该位置（如禁止破坏区域）
        if (!world.canPlayerModifyAt(player, blockPos)) {
            return;
        }

        // 7. 替换脚下方块为目标木板
        world.setBlockState(blockPos, targetBlock.getDefaultState(),
                Block.NOTIFY_ALL | Block.REDRAW_ON_MAIN_THREAD); // 同步到客户端

        // 8. 消耗主手木板（减少1个）
        mainHandStack.decrement(1);
    }


    private void resetSpeedModifier(PlayerEntity player) {
        EntityAttributeInstance movementSpeed = player.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);
        if (movementSpeed != null) {
            movementSpeed.removeModifier(SPEED_MODIFIER_ID);
        }

        // 移除玩家的速度数据
        playerSpeedMap.remove(player.getUuid());
    }

    // 在 ModArmorItem.java 中更新 hasCorrectBoots 方法
    private boolean hasCorrectBoots(PlayerEntity player, ArmorMaterial material) {
        ItemStack boots = player.getInventory().getArmorStack(0);

        // 检查是否是蓝冰材质的靴子
        boolean isBlueIceMaterial = boots.getItem() instanceof ArmorItem armorItem &&
                armorItem.getMaterial().value() == material;

        // 检查是否有蓝冰嵌入组件（1.21新方式）
        boolean hasBlueIceEmbedded = boots.contains(ModDataComponents.BLUE_ICE_EMBEDDED) &&
                Boolean.TRUE.equals(boots.get(ModDataComponents.BLUE_ICE_EMBEDDED));

        return isBlueIceMaterial || hasBlueIceEmbedded;
    }

    // 新增方法：获取玩家的速度数据
    private PlayerSpeedData getPlayerSpeedData(PlayerEntity player) {
        return playerSpeedMap.computeIfAbsent(player.getUuid(),
                uuid -> new PlayerSpeedData(0.0D));
    }

    // 新增方法：清理过期数据（防止内存泄漏）
    private void cleanUpOldData() {
        long currentTime = System.currentTimeMillis();
        long CLEANUP_THRESHOLD = 5 * 60 * 1000; // 5分钟

        // 移除超过5分钟未更新的数据
        playerSpeedMap.entrySet().removeIf(entry ->
                currentTime - entry.getValue().lastUpdateTime > CLEANUP_THRESHOLD
        );
    }
}