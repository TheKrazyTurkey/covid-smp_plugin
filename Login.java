package me.thekrazyturkey.chezpasfrr;

import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.UUID;

public class Login implements Listener {
    private final Main plugin = Main.getInstance();
    String timeLeft;

    @EventHandler
    public void onPreLogin(AsyncPlayerPreLoginEvent event){
        UUID uuid = event.getUniqueId();
        if(Main.coolDown.containsKey(uuid)){
            int multiplier = Main.deathCount.get(uuid) * Main.timeout;
            if (multiplier > Main.timeoutMax){
                multiplier = Main.timeoutMax;
            }
            long secondsLeft = ((Main.coolDown.get(uuid) / 1000) + multiplier* 60L) - (System.currentTimeMillis() / 1000);
            if(secondsLeft > 0){
                timeLeft = "''" + ((int) secondsLeft % 60) + "'''";
                secondsLeft = (secondsLeft - ((int) secondsLeft % 60))/60;
                timeLeft = "'" + ((int) secondsLeft % 60) + timeLeft;
                secondsLeft = (secondsLeft - ((int) secondsLeft % 60))/60;
                timeLeft = secondsLeft + timeLeft;
                event.disallow(AsyncPlayerPreLoginEvent.Result.KICK_OTHER, "§f§lTu pourras rejoindre dans §6§l§n" + timeLeft);
            }
        }
    }

    @EventHandler
    public void onLogin(PlayerJoinEvent event){
        event.setJoinMessage("§a>> " + event.getPlayer().getDisplayName() + " joined the game");
        new BukkitRunnable(){
            @Override
            public void run(){
                event.getPlayer().sendMessage(ChatColor.GOLD + "Fait /info pour connaitre les règles et particularités du serveur!");
            }
        }.runTaskLater(plugin, 60);
    }
}

