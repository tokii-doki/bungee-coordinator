package sh.pwny.bungee_coordinator.commands;

import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Command;
import sh.pwny.bungee_coordinator.events.JoinGameEvent;

public class JoinGameCommand extends Command {
    public JoinGameCommand() {
        super("join");
    }

    @Override
    public void execute(CommandSender commandSender, String[] strings) {
        if ((commandSender instanceof ProxiedPlayer player)) {
            ProxyServer.getInstance().getPluginManager().callEvent(new JoinGameEvent(player.getName()));
        }
    }
}
