package subaraki.hangman.entity;


public class ForgeNooseEntity extends NooseEntity {


    public ForgeNooseEntity(net.minecraft.world.entity.EntityType type, net.minecraft.world.level.Level level) {
        super(type, level);
    }

    @Override
    public boolean shouldRiderSit() {
        return shouldHangedEntitySit();
    }
}
