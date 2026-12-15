package fuzs.dyedflames.common.client;

import fuzs.dyedflames.common.client.handler.FireOverlayHandler;
import fuzs.dyedflames.common.client.particle.FireParticleProvider;
import fuzs.dyedflames.common.init.ModRegistry;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v1.context.BuiltInClientContentContext;
import fuzs.puzzleslib.common.api.client.event.v1.renderer.ExtractEntityRenderStateCallback;
import fuzs.puzzleslib.common.api.client.event.v1.renderer.ExtractLevelRenderStateCallback;
import net.minecraft.client.particle.LavaParticle;

public class DyedFlamesClient implements ClientModConstructor {

    @Override
    public void onConstructMod() {
        registerEventHandlers();
    }

    private static void registerEventHandlers() {
        ExtractEntityRenderStateCallback.EVENT.register(FireOverlayHandler::onExtractEntityRenderState);
        ExtractLevelRenderStateCallback.EVENT.register(FireOverlayHandler::onExtractLevelRenderState);
    }

    @Override
    public void onRegisterBuiltInClientContent(BuiltInClientContentContext context) {
        context.registerParticleProvider(ModRegistry.SOUL_LAVA_PARTICLE_TYPE, LavaParticle.Provider::new);
        context.registerParticleProvider(ModRegistry.FIRE_PARTICLE_TYPE, new FireParticleProvider());
    }
}
