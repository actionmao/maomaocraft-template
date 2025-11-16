// ModDataComponents.java
package com.actionmao.maomaocraft.component;

import com.actionmao.maomaocraft.MaoMaoCraft;
import com.mojang.serialization.Codec;
import net.minecraft.component.ComponentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModDataComponents {
    public static final ComponentType<Boolean> BLUE_ICE_EMBEDDED = register(
            "blue_ice_embedded",
            Codec.BOOL
    );

    private static <T> ComponentType<T> register(String name, Codec<T> codec) {
        return Registry.register(Registries.DATA_COMPONENT_TYPE,
                Identifier.of(MaoMaoCraft.MOD_ID, name),
                ComponentType.<T>builder().codec(codec).build());
    }

    public static void registerComponents() {
        MaoMaoCraft.LOGGER.info("Registering Mod Data Components for " + MaoMaoCraft.MOD_ID);
    }
}