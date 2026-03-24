package me.thekrazyturkey.chezpasfrr;

import org.bukkit.GameMode;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;

public class Disconnect implements Listener {

    @EventHandler
    public void onQuit(PlayerQuitEvent e){

        if(e.getPlayer().isDead() || (e.getPlayer().getGameMode() == GameMode.SPECTATOR)){
            e.setQuitMessage("");
        }else{
            e.setQuitMessage("§c<< " + e.getPlayer().getDisplayName() + " left the game");
        }
    }
}