package me.thekrazyturkey.chezpasfrr;

import org.bukkit.plugin.java.JavaPlugin;
import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.logging.Level;

public final class Main extends JavaPlugin {
    static int timeout;
    static int timeoutMax;
    public static HashMap<UUID, Long> coolDown = new HashMap<>();
    public static HashMap<UUID, Integer> deathCount = new HashMap<>();
    private static Main instance;


    public static Main getInstance(){
        return Main.instance;
    }

    @Override
    public void onEnable() {
        getLogger().log(Level.INFO, "this shit's running");
        Main.instance = this;

        //Setup config
        getConfig().options().copyDefaults();
        saveDefaultConfig();
        timeout = getConfig().getInt("timeout");
        timeoutMax = getConfig().getInt("timeoutMax");

        //setup HashMap coolDown
        BufferedReader br = null;
        try {
            // create file object
            File file = new File("plugins/ChezPasFrr/hashMap.");
            if(file.exists()){
                // create BufferedReader object from the File
                br = new BufferedReader(new FileReader(file));
                String line;
                // read file line by line
                while ((line = br.readLine()) != null) {
                    // split the line by :
                    String[] parts = line.split(":");
                    // first part is name, second is number
                    UUID uuid = UUID.fromString(parts[0].trim());
                    Long time = Long.parseLong(parts[1].trim());
                    // put name, number in HashMap if they are not empty
                    if (!uuid.equals("") && !time.equals(""))
                        coolDown.put(uuid, time);
                }
                br = null;
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        //setup HashMap deathCount
        try {
            // create file object
            File file = new File("plugins/ChezPasFrr/deathCount.");
            if(file.exists()){
                // create BufferedReader object from the File
                br = new BufferedReader(new FileReader(file));
                String line;
                // read file line by line
                while ((line = br.readLine()) != null) {
                    // split the line by :
                    String[] parts = line.split(":");
                    // first part is name, second is number
                    UUID uuid = UUID.fromString(parts[0].trim());
                    Integer count = Integer.parseInt(parts[1].trim());
                    // put name, number in HashMap if they are not empty
                    if (!uuid.equals("") && !count.equals(""))
                        deathCount.put(uuid, count);
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            // Always close the BufferedReader
            if (br != null) {
                try {
                    br.close();
                }
                catch (Exception ignored) {
                }
            }
        }

        //itegrates classes
        getServer().getPluginManager().registerEvents(new Death(), this);
        getServer().getPluginManager().registerEvents(new Disconnect(), this);
        getServer().getPluginManager().registerEvents(new Login(), this);
        Objects.requireNonNull(getServer().getPluginCommand("resetcd")).setExecutor(new ResetCooldown( this));
        Objects.requireNonNull(getServer().getPluginCommand("wl")).setExecutor(new SetWhiteList( this));
        Objects.requireNonNull(getServer().getPluginCommand("deathcount")).setExecutor(new DeathCounter( this));
        Objects.requireNonNull(getServer().getPluginCommand("info")).setExecutor(new Info( this));
    }

    @Override
    public void onDisable() {
        getLogger().log(Level.INFO, "this shit's stopping...");

        File file = new File("plugins/ChezPasFrr/hashMap.");
        File file2 = new File("plugins/ChezPasFrr/deathCount.");
        BufferedWriter bf = null;

        //saving coolDown to file
        try{
            // create new BufferedWriter for the output file
            bf = new BufferedWriter(new FileWriter(file));
            // iterate map entries
            for(Map.Entry<UUID, Long> entry : coolDown.entrySet()){
                // put key and value separated by a colon
                bf.write(entry.getKey() + ":" + entry.getValue());
                // new line
                bf.newLine();
            }
            bf.flush();
            bf = null;
        }
        catch(IOException e){
            e.printStackTrace();
        }

        //saving deathCount to file
        try{
            // create new BufferedWriter for the output file
            bf = new BufferedWriter(new FileWriter(file2));
            // iterate map entries
            for(Map.Entry<UUID, Integer> entry : deathCount.entrySet()){
                // put key and value separated by a colon
                bf.write(entry.getKey() + ":" + entry.getValue());
                // new line
                bf.newLine();
            }
            bf.flush();
        }
        catch(IOException e){
            e.printStackTrace();
        }
        finally{
            try{
                // always close the writer
                assert bf != null;
                bf.close();
            }
            catch (Exception ignored){
            }
        }
    }
}