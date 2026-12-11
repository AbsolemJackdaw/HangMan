package subaraki.hangman.mod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import subaraki.hangman.registry.HangManBlock;
import subaraki.hangman.registry.HangManEntity;
import subaraki.hangman.registry.HangManItem;
import subaraki.hangman.util.EntityHangableListReader;

public class HangMan extends Constants implements ModInitializer {

    @Override
    public void onInitialize() {
        HangManBlock.register();
        HangManItem.register();
        HangManEntity.register();
        Constants.registerConfig();
        ResourceManagerHelper.get(PackType.SERVER_DATA).registerReloadListener(new EntityHangableListReaderFabricImpl());
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(content -> {
            content.insertAfter(() -> Items.SPECTRAL_ARROW, HangManBlock.NOOSE); // bad
        });
    }

    public static class EntityHangableListReaderFabricImpl extends EntityHangableListReader implements SimpleSynchronousResourceReloadListener {

        //no need to add more code here, this'll do the job and call the parent's class
        @Override
        public Identifier getFabricId() {
            return Identifier.fromNamespaceAndPath(Constants.MODID, "resource_reloader");
        }

        @Override
        public void onResourceManagerReload(ResourceManager resourceManager) {
        }
    }
}
