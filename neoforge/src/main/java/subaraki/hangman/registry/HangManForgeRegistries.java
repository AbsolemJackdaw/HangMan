package subaraki.hangman.registry;


import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import subaraki.hangman.blocks.NooseBlock;
import subaraki.hangman.entity.CameraPlayerOnNoose;
import subaraki.hangman.entity.ForgeNooseEntity;
import subaraki.hangman.mod.Constants;

import java.util.function.Supplier;

public class HangManForgeRegistries {

    public static class Blocks {
        public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(Constants.MODID);
        public static final DeferredBlock<Block> NOOSE_BLOCK = REGISTER.register("noose", NooseBlock::new);
    }

    public static class Items {
        public static final DeferredRegister<Item> REGISTER = DeferredRegister.createItems(Constants.MODID);
        public static final Supplier<BlockItem> NOOSE_ITEM = REGISTER.register("noose", () -> new BlockItem(Blocks.NOOSE_BLOCK.get(), new Item.Properties().setId(Constants.Keys.ITEM_KEY)));
    }

    public static class Entities {
        public static final DeferredRegister<EntityType<?>> REGISTER = DeferredRegister.create(Registries.ENTITY_TYPE, Constants.MODID);

        public static final DeferredHolder<EntityType<?>, EntityType<ForgeNooseEntity>> NOOSE_ENTITY_TYPE = REGISTER.register(Constants.NOOSE_ENTITY_STR,
                () -> EntityType.Builder.of(ForgeNooseEntity::new, MobCategory.MISC)
                        .setTrackingRange(256).setUpdateInterval(20).noSummon().sized(0.001F, 0.001F).build(Constants.Keys.ENTITY_NOOSE_KEY));

        public static final DeferredHolder<EntityType<?>, EntityType<CameraPlayerOnNoose>> CAMERA_ENTITY_TYPE = REGISTER.register(Constants.CAMERA_ENTITY_STR,
                () -> EntityType.Builder.<CameraPlayerOnNoose>of(CameraPlayerOnNoose::new, MobCategory.MISC)
                        .setTrackingRange(256).setUpdateInterval(20).noSave().noSummon().sized(0.001F, 0.001F).build(Constants.Keys.ENTITY_CAMERA_KEY));
    }
}
