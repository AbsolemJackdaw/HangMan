package subaraki.hangman.config;

import com.teamresourceful.resourcefulconfig.api.annotations.ConfigEntry;
import com.teamresourceful.resourcefulconfig.api.annotations.ConfigInfo;
import com.teamresourceful.resourcefulconfig.api.annotations.ConfigOption;
import subaraki.hangman.mod.Constants;

@com.teamresourceful.resourcefulconfig.api.annotations.Config(value = Constants.MODID)
@ConfigInfo(titleTranslation = "config.title")
public class Config {
    @ConfigEntry(
            id = "can_hurt_player",
            translation = "config.can_hurt_player"
    )
    public static boolean CAN_HURT_PLAYER = false;
    @ConfigEntry(
            id = "can_hurt_mob",
            translation = "config.can_hurt_mob"
    )
    public static boolean CAN_HURT_MOB = true;
    @ConfigEntry(
            id = "player_dmg",
            translation = "config.player_dmg"
    )
    @ConfigOption.Range(min = 0, max = 100)
    public static int PLAYER_DMG = 0;

    @ConfigEntry(
            id = "mob_dmg",
            translation = "config.mob_dmg"
    )
    @ConfigOption.Range(min = 0, max = 100)
    public static int MOB_DMG = 5;
}
