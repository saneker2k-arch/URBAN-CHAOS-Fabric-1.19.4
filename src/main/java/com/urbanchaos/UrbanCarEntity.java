package com.urbanchaos;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/** First playable vehicle prototype. Visuals and handling will be expanded in later builds. */
public class UrbanCarEntity extends Entity {
    private static final double MAX_SPEED = 0.42;
    private static final double ACCELERATION = 0.035;

    public UrbanCarEntity(EntityType<? extends UrbanCarEntity> type, World world) {
        super(type, world);
        this.setNoGravity(false);
    }

    @Override
    protected void initDataTracker() { }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) { }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) { }

    @Override
    public void tick() {
        super.tick();
        if (this.hasPassengers() && this.getFirstPassenger() instanceof PlayerEntity driver) {
            this.setYaw(driver.getYaw());
            this.setPitch(0.0f);
            float input = driver.forwardSpeed;
            Vec3d forward = this.getRotationVector().multiply(1.0, 0.0, 1.0).normalize();
            Vec3d horizontal = new Vec3d(this.getVelocity().x, 0, this.getVelocity().z);
            if (Math.abs(input) > 0.01f) {
                horizontal = horizontal.add(forward.multiply(input * ACCELERATION));
            }
            if (horizontal.length() > MAX_SPEED) horizontal = horizontal.normalize().multiply(MAX_SPEED);
            this.setVelocity(horizontal.x, this.getVelocity().y, horizontal.z);
        } else {
            Vec3d v = this.getVelocity();
            this.setVelocity(v.x * 0.94, v.y, v.z * 0.94);
        }
        if (!this.isOnGround()) this.setVelocity(this.getVelocity().add(0, -0.08, 0));
        else if (this.getVelocity().y < 0) this.setVelocity(this.getVelocity().x, 0, this.getVelocity().z);
        this.move(MovementType.SELF, this.getVelocity());
    }

    @Override
    public ActionResult interact(PlayerEntity player, net.minecraft.util.Hand hand) {
        if (!this.getWorld().isClient) {
            if (this.getFirstPassenger() == player) player.stopRiding();
            else if (!this.hasPassengers()) player.startRiding(this);
        }
        return ActionResult.success(this.getWorld().isClient);
    }

    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return this.getPassengerList().isEmpty() && passenger instanceof PlayerEntity;
    }

    @Override
    public double getMountedHeightOffset() { return 0.55; }
}
