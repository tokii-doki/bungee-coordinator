package sh.pwny.bungee_coordinator;

import net.md_5.bungee.api.plugin.Plugin;
import sh.pwny.bungee_coordinator.commands.JoinGameCommand;
import sh.pwny.bungee_coordinator.stream.Notifier;
import sh.pwny.bungee_coordinator.stream.Sender;

import java.util.concurrent.TimeUnit;

public class BungeeCoordinator extends Plugin {
    @Override
    public void onEnable() {
        new Sender();

        getProxy().getPluginManager().registerListener(this, new EventListener());
        getProxy().getPluginManager().registerCommand(this, new JoinGameCommand());
        getProxy().getScheduler().schedule(this, new Notifier(), 0, 50, TimeUnit.MILLISECONDS);
    }
}
