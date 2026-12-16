package com.urbanchaos;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class UrbanChaos implements ModInitializer {
    public static final String MOD_ID = "urbanchaos";

    public static final EntityType<UrbanCarEntity> CAR = Registry.register(
            Registries.ENTITY_TYPE,
            id("car"),
            FabricEntityTypeBuilder.<UrbanCarEntity>create(SpawnGroup.MISC, UrbanCarEntity::new)
                    .dimensions(EntityDimensions.changing(1.45f, 0.9f))
                    .trackRangeBlocks(TrackingRange.CAR)
                    .trackedUpdateRate(2)
                    .build()
    );

    public static final Item CAR_SPAWN_EGG = Registry.register(
            Registries.ITEM,
            id("car_spawn_egg"),
            new SpawnEggItem(CAR, 0x30343B, 0xD43B32, new Item.Settings())
    );

    @Override
    public void onInitialize() {
        System.out.println("[URBAN CHAOS] City systems starting...");
    }

    public static Identifier id(String path) {
        return new Identifier(MOD_ID, path);
    }

    private static final class TrackingRange {
        private static final int CAR =  trackingRange();
        private static int trackingRange() { return 64; }
    }
}
