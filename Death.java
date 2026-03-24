package me.thekrazyturkey.chezpasfrr;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.scheduler.BukkitRunnable;
import java.io.File;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Death implements Listener {
    Logger log = Logger.getLogger("chezPasFrr.Death");
    private final Main plugin = Main.getInstance();

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player joueurMort = event.getEntity();

        if(!Main.deathCount.containsKey(joueurMort.getUniqueId())){
            Main.deathCount.put(joueurMort.getUniqueId(), 0);
        }
        Main.deathCount.put(joueurMort.getUniqueId(), Main.deathCount.get(joueurMort.getUniqueId())+1);

            //Drop EC
        for(int i=0; i<27; i++){
            if(joueurMort.getEnderChest().getItem(i) != null)
                joueurMort.getWorld().dropItemNaturally(joueurMort.getLocation(), Objects.requireNonNull(joueurMort.getEnderChest().getItem(i)));
        }

        //Changer La couleur du message de mort
        event.setDeathMessage("§c<< " + event.getDeathMessage());

        new BukkitRunnable() {
            @Override
            public void run(){

                //Kick joueur mort et affiche message pour le joueur
                int multiplier = Main.deathCount.get(joueurMort.getUniqueId()) * Main.timeout;
                if (multiplier > Main.timeoutMax){
                    multiplier = Main.timeoutMax;
                }
                joueurMort.kickPlayer("§f§lMessage de mort:\n§6§l§n" + event.getDeathMessage() + "\n\n§f§ltu ne peux pas te reco pendant §6§l§n"
                        + (multiplier - multiplier % 60)/60 + "h" + (multiplier % 60) + "min");

                //Suprime le player data
                File f = new File( "plugins/../world/playerdata/" + joueurMort.getUniqueId() + ".dat");
                if(f.delete()){
                    //System.out.println(f.getName() + " deleted"); //vérifie que le player data a été suprimer
                    log.log(Level.INFO, f.getName() + " deleted");
                }
                else {
                    //System.out.println("failed");
                    log.log(Level.WARNING, f.getName() + " not deleted");
                }
            }
        }.runTaskLater(plugin, 60);

            //lance le cooldown
        Main.coolDown.put(joueurMort.getUniqueId(), System.currentTimeMillis());
    }
}