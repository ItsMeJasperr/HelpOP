package nl.itsmejasperr.helpOP.utils;

import lombok.Getter;
import lombok.experimental.UtilityClass;
import nl.itsmejasperr.helpOP.HelpOP;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.UUID;

@UtilityClass
public class BanUtils {

    public boolean isBanned(UUID uuid){
        long expire = HelpOP.getInstance().getBanConfig().getConfig().getLong("bans." + uuid.toString() + ".expire", 0L);
        return expire > System.currentTimeMillis();
    }

    public long getBanTime(UUID uuid){
        return HelpOP.getInstance().getBanConfig().getConfig().getLong("bans." + uuid.toString() + ".expire", 0L) - System.currentTimeMillis();
    }

    public int getStrike(UUID uuid){
        return HelpOP.getInstance().getBanConfig().getConfig().getInt("bans." + uuid.toString() + ".strike", 0);
    }

    public void addBan(UUID uuid){
        int newStrike = getStrike(uuid) + 1;
        long newTime = newStrike * 60L * 60L * 24L * 1000L + System.currentTimeMillis();

        HelpOP.getInstance().getBanConfig().getConfig().set("bans." + uuid.toString() + ".strike", newStrike);
        HelpOP.getInstance().getBanConfig().getConfig().set("bans." + uuid.toString() + ".expire", newTime);

        HelpOP.getInstance().getBanConfig().saveConfig();
    }

    public void removeBan(UUID uuid){
        HelpOP.getInstance().getBanConfig().getConfig().set("bans." + uuid.toString() + ".expire", 0L);
        HelpOP.getInstance().getBanConfig().saveConfig();
    }
}
