package subaraki.hangman.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import subaraki.hangman.mod.Constants;

public class HangManItem {

    public static void register() {
        Registry.register(
                BuiltInRegistries.ITEM,
                Constants.Keys.ITEM_KEY,
                new BlockItem(HangManBlock.NOOSE, new Item.Properties().setId(Constants.Keys.ITEM_KEY)));
    }
}
