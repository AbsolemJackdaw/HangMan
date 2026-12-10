package subaraki.hangman.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import subaraki.hangman.entity.CameraPlayerOnNoose;
import subaraki.hangman.entity.NooseEntity;
import subaraki.hangman.mod.HangManCommon;

public class HangManEntity {
    public static final EntityType<NooseEntity> NOOSE_ENTITY_TYPE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            HangManCommon.Reslocs.NOOSE,
            EntityType.Builder.<NooseEntity>of(NooseEntity::new, MobCategory.MISC)
                    .sized(0.001F, 0.001F)
                    .updateInterval(20)
                    .clientTrackingRange(256)
                    .noSummon()
                    .build(HangManCommon.Keys.ENTITY_NOOSE_KEY));

    public static final EntityType<CameraPlayerOnNoose> CAMERA_ENTITY_TYPE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE, HangManCommon.Reslocs.CAMERA,
            EntityType.Builder.<CameraPlayerOnNoose>of(CameraPlayerOnNoose::new, MobCategory.MISC)
                    .sized(0.001F, 0.001F)
                    .updateInterval(20)
                    .clientTrackingRange(256)
                    .noSummon()
                    .noSave()
                    .build(HangManCommon.Keys.ENTITY_CAMERA_KEY));

    public static void register() {
        //classloader to init static final fields
    }


}
