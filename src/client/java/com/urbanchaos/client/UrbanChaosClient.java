package com.urbanchaos.client;

import com.urbanchaos.UrbanChaos;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public final class UrbanChaosClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(UrbanChaos.CAR, UrbanCarRenderer::new);
    }
}
