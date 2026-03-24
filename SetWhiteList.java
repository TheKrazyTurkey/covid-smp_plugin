package me.thekrazyturkey.chezpasfrr;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class SetWhiteList implements CommandExecutor {
    Main main;
    public SetWhiteList(Main main){
        this.main = main;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        OfflinePlayer target = Bukkit.getServer().getOfflinePlayer(args[0]);

        if(target != null){
            if(args.length == 1){
                if(!target.isWhitelisted()){
                    target.setWhitelisted(true);
                    sender.sendMessage(ChatColor.GOLD + target.getName() +" peut maintenant rejoindre le serveur");
                    return true;
                }
                else{
                    sender.sendMessage(ChatColor.GOLD + target.getName() +" peut déja rejoindre le serveur");
                    return true;
                }
            }
        }
        return false;
    }
}