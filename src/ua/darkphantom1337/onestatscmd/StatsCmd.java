package ua.darkphantom1337.onestatscmd;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

public class StatsCmd implements CommandExecutor {

	private Main plugin;

	public StatsCmd(Main plugin) {
		this.plugin = plugin;
	}

	@Override
	public boolean onCommand(CommandSender sender, Command arg1, String arg2, String[] args) {
		if (sender.hasPermission("onestatscmd")) {
			if (args.length == 0) {
				String s1 = "§e[OneStatsCmd] §f-> §aСтатистика использования команд:\n";
				int i = 1;
				for (String s : plugin.cfg.getAllCmds().keySet()) {
					s1 += "§f" + i + ". §e" + s + " §f- §6" + plugin.cfg.getN(s) + " раз(а)\n";
					i++;
				}
				sender.sendMessage(s1);
				return true;
			} else {
				if (args.length == 1) {
					try {
						Integer ln = Integer.parseInt(args[0]);
						String s1 = "§e[OneStatsCmd] §f-> §aСтатистика использования команд:\n";
						int i = 1;
						for (String s : plugin.cfg.getAllCmds().keySet()) {
							if (i >= (ln * 10) - 10 && i <= (ln * 10))
								s1 += "§f" + i + ". §e" + s + " §f- §6" + plugin.cfg.getN(s) + " раз(а)\n";
							i++;
						}
						s1 += "§a-> Страница №§e" + ln;
						sender.sendMessage(s1);
						return true;
					} catch (Exception e) {
						sender.sendMessage("§cВведите номер страницы правильно!");
					}
				}
			}
		} else {
			sender.sendMessage("§cУ вас нет доступа к этой команде!");
		}
		return false;
	}

}
