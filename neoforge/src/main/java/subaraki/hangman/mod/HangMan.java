package subaraki.hangman.mod;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import subaraki.hangman.registry.*;

@Mod(HangManCommon.MODID)
public class HangMan extends HangManCommon {

    public HangMan(IEventBus eventBus, ModContainer container) {
        HangManForgeRegistries.Items.REGISTER.register(eventBus);
        HangManForgeRegistries.Blocks.REGISTER.register(eventBus);
        HangManForgeRegistries.Entities.REGISTER.register(eventBus);

        container.registerConfig(ModConfig.Type.SYNCED, ConfigData.SERVER_SPEC);
        eventBus.addListener(this::modConfig);
    }

    public void modConfig(ModConfigEvent.Reloading event) {
        ModConfig config = event.getConfig();
        if (config.getSpec() == ConfigData.SERVER_SPEC)
            ConfigData.refreshServer();
    }
}