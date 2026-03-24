package me.thekrazyturkey.chezpasfrr;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import java.util.Objects;

public class DeathCounter implements CommandExecutor {
    Main main;

    public DeathCounter(Main main){
        this.main = main;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if(sender.isOp()){
            if(args.length >= 2){
                OfflinePlayer target = Bukkit.getServer().getOfflinePlayer(args[1]);
                if(Main.deathCount.containsKey(target.getUniqueId())){
                    if(Objects.equals(args[0], "get")){
                        sender.sendMessage(ChatColor.GOLD + target.getName() + " a " + Main.deathCount.get(target.getUniqueId()) + " morts");
                        return true;
                    }else{
                        if(args.length == 3){
                            if(Objects.equals(args[0], "set")){
                                Main.deathCount.put(target.getUniqueId(), Integer.valueOf(args[2]));
                                sender.sendMessage(ChatColor.GOLD + target.getName() + " a maintenant " + args[2] + " morts");
                                return true;
                            }
                        }

                    }

                }
            }

        }
        return false;
    }
}