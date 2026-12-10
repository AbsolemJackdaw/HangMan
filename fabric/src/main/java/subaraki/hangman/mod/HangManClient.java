package subaraki.hangman.mod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import subaraki.hangman.entity.EmptyEntityRenderer;
import subaraki.hangman.registry.HangManEntity;

public class HangManClient extends HangManCommon implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(HangManEntity.NOOSE_ENTITY_TYPE, EmptyEntityRenderer::new);
        EntityRendererRegistry.register(HangManEntity.CAMERA_ENTITY_TYPE, EmptyEntityRenderer::new);
    }
}
