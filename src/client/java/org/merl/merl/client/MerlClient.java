package org.merl.merl.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import org.merl.merl.Init;

public class MerlClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(Init.MERL, MerlRenderer::new);

        ModelLayerRegistry.registerModelLayer(MerlRenderer.MERL_LOCATION, MerlModel::createBodyLayer);
        // This entrypoint is suitable for setting up client-specific logic, such as rendering.
    }
}