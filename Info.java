package me.thekrazyturkey.chezpasfrr;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class Info implements CommandExecutor {
    Main main;
    public Info(Main main){
        this.main = main;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        sender.sendMessage(ChatColor.GOLD + "-Règles du serveur:");
        sender.sendMessage(ChatColor.GOLD + "   -Pas d'atteinte au bon fonctionnement du serveur (lag machine, ect...)");
        sender.sendMessage(ChatColor.GOLD + "   -Respecter les autres joueurs");
        sender.sendMessage(ChatColor.GOLD + "   -Les chats sont autorisées mais seront restreints");
        sender.sendMessage(ChatColor.GOLD + "-Hardcore:");
        sender.sendMessage(ChatColor.GOLD + "   -Quand tu meurs tu perd tes objets + les objets de ton enderChest");
        sender.sendMessage(ChatColor.GOLD + "   -Tu ne pourras pas rejoindre le serveur pendent 5*(nb de morts)min (max 2h30)");
        sender.sendMessage(ChatColor.GOLD + "   -Ton point de respawn tu apparais dans un rayon de 1000 bloks autour de x:0 y:0");
        sender.sendMessage(ChatColor.GOLD + "-Tu peux autoriser d'autres joueur a rejoindre le serveur avec la commande /wl <NomDuJoueur>");
        sender.sendMessage(ChatColor.GOLD + "-Le toit du nether est désactiver");
        return true;
    }
}
