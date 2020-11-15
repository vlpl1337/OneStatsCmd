package ua.darkphantom1337.onestatscmd;

import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin implements Listener {

	public ConfigFile cfg;

	public void onEnable() {
		cfg = new ConfigFile(this);
		Bukkit.getPluginManager().registerEvents(this, this);
		getCommand("onestats").setExecutor(new StatsCmd(this));
		this.getLogger().info("Plugin succesfully enabled! // by DarkPhantom1337, 2020");

	}

	public void onDisable() {
		this.getLogger().info("Plugin succesfully disabled! // by DarkPhantom1337, 2020");
	}

	@EventHandler
	public void cmd(PlayerCommandPreprocessEvent e) {
		cfg.addCmd(e.getMessage().split(" ")[0]);
	}
}
