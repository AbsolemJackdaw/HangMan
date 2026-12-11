package subaraki.hangman.mod;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import subaraki.hangman.registry.*;

@Mod(Constants.MODID)
public class HangMan extends Constants {

    public HangMan(IEventBus eventBus, ModContainer container) {
        HangManForgeRegistries.Items.REGISTER.register(eventBus);
        HangManForgeRegistries.Blocks.REGISTER.register(eventBus);
        HangManForgeRegistries.Entities.REGISTER.register(eventBus);
        Constants.registerConfig();
    }
}