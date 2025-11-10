package nl.itsmejasperr.helpOP.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.*;
import nl.itsmejasperr.helpOP.HelpOP;
import nl.itsmejasperr.helpOP.utils.BanUtils;
import nl.itsmejasperr.helpOP.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.UUID;

@CommandAlias("helpop|report")
public class HelpOPCommand extends BaseCommand {

    @Default
    public void helpOP(Player player, String message){

        UUID uuid = player.getUniqueId();

        if(BanUtils.isBanned(uuid)){
            long remaining = BanUtils.getBanTime(uuid);
            player.sendMessage(Utils.color(HelpOP.getInstance().getConfig().getString("helpop-blocked")
                    .replace("%time%", Utils.formatTime(remaining))));
            return;
        }

        Bukkit.broadcast(Utils.color(HelpOP.getInstance().getConfig().getString("helpop-message")
                .replace("%player%", player.getName())
                .replace("%message%", message)), "helpop.see");
        player.sendMessage(Utils.color(HelpOP.getInstance().getConfig().getString("helpop-send")));
    }

    @Subcommand("ban")
    @CommandCompletion("@players")
    @CommandPermission("helpop.ban")
    public void ban(Player player, String targetPlayer){
        Player target = Bukkit.getPlayer(targetPlayer);
        UUID targetUUID = target.getUniqueId();

        if(target == null){
            player.sendMessage(Utils.color(HelpOP.getInstance().getConfig().getString("no-player")));
            return;
        }

        if(BanUtils.isBanned(targetUUID)){
            player.sendMessage(Utils.color(HelpOP.getInstance().getConfig().getString("helpop-alreadyban")
                    .replace("%target%", target.getName())
                    .replace("%time%", Utils.formatTime(BanUtils.getBanTime(targetUUID)))
            ));
            return;
        }

        BanUtils.addBan(targetUUID);
        target.sendMessage(Utils.color(HelpOP.getInstance().getConfig().getString("helpop-ban-player")
                .replace("%time%", Utils.formatTime(BanUtils.getBanTime(targetUUID)))));
        player.sendMessage(Utils.color(HelpOP.getInstance().getConfig().getString("helpop-ban-staff")
                .replace("%target%", target.getName())
                .replace("%time%", Utils.formatTime(BanUtils.getBanTime(targetUUID)))
                .replace("%player%", player.getName())
                .replace("%strike%", String.valueOf(BanUtils.getStrike(targetUUID))
                )));
    }

    @Subcommand("unban")
    @CommandCompletion("@players")
    @CommandPermission("helpop.unban")
    public void unban(Player player, String targetName){
        Player target = Bukkit.getPlayer(targetName);
        UUID targetUUID = target.getUniqueId();


        if(target == null){
            player.sendMessage(Utils.color(HelpOP.getInstance().getConfig().getString("no-player")));
            return;
        }

        if(!BanUtils.isBanned(targetUUID)){
            player.sendMessage(Utils.color(HelpOP.getInstance().getConfig().getString("helpop-noban")
                    .replace("%target%", target.getName())
            ));
            return;
        }

        BanUtils.removeBan(targetUUID);
        player.sendMessage(Utils.color(HelpOP.getInstance().getConfig().getString("helpop-unban-staff")
                .replace("%target%", target.getName())
                .replace("%player%", player.getName())));
        target.sendMessage(Utils.color(HelpOP.getInstance().getConfig().getString("helpop-unban-player")));
    }
}