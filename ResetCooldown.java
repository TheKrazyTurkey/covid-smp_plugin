package me.thekrazyturkey.chezpasfrr;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class ResetCooldown implements CommandExecutor {
    Main main;

    public ResetCooldown(Main main){
        this.main = main;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if(sender.isOp()){
            OfflinePlayer target = Bukkit.getServer().getOfflinePlayer(args[0]);

            if(target != null){
                if(args.length == 1){

                    if(Main.coolDown.containsKey(target.getUniqueId())){

                        int multiplier = Main.deathCount.get(target.getUniqueId()) * Main.timeout;
                        if (multiplier > Main.timeoutMax){
                            multiplier = Main.timeoutMax;
                        }

                        Main.coolDown.put(target.getUniqueId(), System.currentTimeMillis() - multiplier*60*1000);
                        sender.sendMessage(ChatColor.GOLD + "le joueur a été reset");
                        return true;
                    }
                }
            }
        }
        return false;
    }
}