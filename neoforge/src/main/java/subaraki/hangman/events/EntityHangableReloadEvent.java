package subaraki.hangman.events;

import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
import subaraki.hangman.mod.Constants;
import subaraki.hangman.util.EntityHangable;
import subaraki.hangman.util.EntityHangableListReader;

import java.util.HashMap;

@EventBusSubscriber(modid = Constants.MODID)
public class EntityHangableReloadEvent {

    private static final HashMap<Identifier, EntityHangable> mappedEntities = new HashMap<>();
    private static final Identifier KEY = Identifier.fromNamespaceAndPath(Constants.MODID, Constants.LISTENER_STR);

    @SubscribeEvent
    public static void registerReloadListener(AddServerReloadListenersEvent event) {
        event.addListener(KEY, new EntityHangableListReader());
    }
}
