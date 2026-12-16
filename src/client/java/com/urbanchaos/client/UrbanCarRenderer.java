package com.urbanchaos.client;

import com.urbanchaos.UrbanCarEntity;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.Identifier;

/** Temporary block-based placeholder renderer; replaced by a detailed car model in the next milestone. */
public class UrbanCarRenderer extends EntityRenderer<UrbanCarEntity> {
    private final BlockRenderManager blockRenderManager;

    public UrbanCarRenderer(EntityRendererFactory.Context context) {
        super(context);
        this.blockRenderManager = context.getBlockRenderManager();
        this.shadowRadius = 0.8f;
    }

    @Override
    public void render(UrbanCarEntity entity, float yaw, float tickDelta, MatrixStack matrices,
                       VertexConsumerProvider vertexConsumers, int light) {
        matrices.push();
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0f - entity.getYaw()));
        matrices.translate(-0.5, 0.0, -0.5);
        matrices.scale(1.45f, 0.65f, 2.15f);
        blockRenderManager.renderBlockAsEntity(Blocks.RED_CONCRETE.getDefaultState(), matrices, vertexConsumers, light, 0);
        matrices.pop();
        super.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Override
    public Identifier getTexture(UrbanCarEntity entity) {
        return new Identifier("minecraft", "textures/block/red_concrete.png");
    }
}
