package ua.darkphantom1337.onestatscmd;

import java.io.File;
import java.io.IOException;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class ConfigFile {

	private FileConfiguration filecfg;
	private Main plugin;
	private File file;

	public ConfigFile(Main plugin) {
		this.plugin = plugin;
		setupCfgFile();
		if (getCfgFile().isSet("OneStatsCmd"))
			saveCfgFile();
		else
			firstFill();
	}

	private void setupCfgFile() {
		if (!plugin.getDataFolder().exists()) {
			plugin.getDataFolder().mkdir();
		}
		file = new File(plugin.getDataFolder(), "config.yml");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException localIOException) {
			}
		}
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private FileConfiguration getCfgFile() {
		return filecfg;
	}

	public void saveCfgFile() {
		try {
			filecfg.save(file);
		} catch (IOException localIOException) {
		}
	}

	public void reloadCfgFile() {
		new YamlConfiguration();
		filecfg = YamlConfiguration.loadConfiguration(file);
	}

	private void firstFill() {
		getCfgFile().set("OneStatsCmd", " File: config.yml || Author: DarkPhantom1337");
		saveCfgFile();
	}

	public void addCmd(String cmd) {
		if (getCfgFile().isSet("Commands." + cmd)) {
			getCfgFile().set("Commands." + cmd, getCfgFile().getInt("Commands." + cmd) + 1);
		} else {
			getCfgFile().set("Commands." + cmd, 1);
		}
		saveCfgFile();
	}

	public Set<String> getAllCmd() {
		return getCfgFile().getConfigurationSection("Commands").getKeys(false);
	}

	public Map<String, Integer> getAllCmds() {
		HashMap<String, Integer> cmd = new HashMap<String, Integer>();
		Set<String> all_cmd = plugin.cfg.getAllCmd();
		all_cmd.forEach(str -> cmd.put(str, plugin.cfg.getN(str)));
		Map<String, Integer> result = cmd.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).collect(Collectors
				.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldValue, newValue) -> oldValue, LinkedHashMap::new));

		return result;
	}

	public int getN(String cmd) {
		return getCfgFile().getInt("Commands." + cmd);
	}


}
