package subaraki.hangman.events;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import subaraki.hangman.entity.EmptyEntityRenderer;
import subaraki.hangman.mod.HangManCommon;
import subaraki.hangman.registry.HangManForgeRegistries;

@EventBusSubscriber(modid = HangManCommon.MODID, value = Dist.CLIENT)
public class ClientSetupEvent {

    @SubscribeEvent
    public static void reg(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(HangManForgeRegistries.Entities.NOOSE_ENTITY_TYPE.get(), EmptyEntityRenderer::new);
        event.registerEntityRenderer(HangManForgeRegistries.Entities.CAMERA_ENTITY_TYPE.get(), EmptyEntityRenderer::new);
    }
}
