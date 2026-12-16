package com.urbanchaos;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.util.ActionResult;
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
            new CarItem(new Item.Settings().maxCount(1))
    );

    /** Places a car entity. A normal Item is used because SpawnEggItem in 1.19.4
     * only accepts EntityType<? extends MobEntity>, while vehicles extend Entity. */
    private static final class CarItem extends Item {
        private CarItem(Settings settings) { super(settings); }

        @Override
        public ActionResult useOnBlock(ItemUsageContext context) {
            var world = context.getWorld();
            if (!world.isClient) {
                UrbanCarEntity car = CAR.create(world);
                if (car == null) return ActionResult.FAIL;
                var pos = context.getBlockPos().offset(context.getSide());
                car.refreshPositionAndAngles(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5,
                        context.getPlayer() == null ? 0.0f : context.getPlayer().getYaw(), 0.0f);
                world.spawnEntity(car);
                if (context.getPlayer() != null && !context.getPlayer().getAbilities().creativeMode) {
                    context.getStack().decrement(1);
                }
            }
            return ActionResult.success(world.isClient);
        }
    }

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
