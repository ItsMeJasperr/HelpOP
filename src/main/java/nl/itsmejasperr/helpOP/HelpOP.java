package nl.itsmejasperr.helpOP;

import co.aikar.commands.MessageType;
import co.aikar.commands.PaperCommandManager;
import lombok.Getter;
import nl.itsmejasperr.helpOP.commands.HelpOPCommand;
import nl.itsmejasperr.helpOP.utils.ConfigurationFile;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public final class HelpOP extends JavaPlugin {

    private static @Getter HelpOP instance;
    private @Getter PaperCommandManager commandManager;
    private @Getter ConfigurationFile banConfig;

    @Override
    public void onEnable() {
        instance = this;

        getConfig().options().copyDefaults();
        saveDefaultConfig();

        banConfig = new ConfigurationFile(this, "bans.yml", false);
        commandManager = new PaperCommandManager(this);

        commandManager.registerCommand(new HelpOPCommand());

        commandManager.enableUnstableAPI("help");
        commandManager.setFormat(MessageType.HELP, ChatColor.DARK_AQUA);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
