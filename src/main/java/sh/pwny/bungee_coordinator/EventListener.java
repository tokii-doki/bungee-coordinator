package sh.pwny.bungee_coordinator;

import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.PostLoginEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;
import sh.pwny.bungee_coordinator.events.AddServerEvent;
import sh.pwny.bungee_coordinator.events.JoinGameEvent;
import sh.pwny.bungee_coordinator.events.MovePlayerEvent;
import sh.pwny.bungee_coordinator.events.RemoveServerEvent;
import sh.pwny.bungee_coordinator.stream.Sender;

import java.net.InetSocketAddress;

public class EventListener implements Listener {
    @EventHandler
    public void onPostLogin(PostLoginEvent event) {

    }

    @EventHandler
    public void onJoinGame(JoinGameEvent event) {
        try {
            Sender.getInstance().addMessage(event.toMessage());
        } catch (Exception exception) {
            System.err.println(exception);
        }
    }

    @EventHandler
    public void onMovePlayer(MovePlayerEvent event) {
        ProxyServer instance = ProxyServer.getInstance();
        ProxiedPlayer player = instance.getPlayer(event.getPlayerName());

        player.connect(instance.getServerInfo(event.getTarget()));
    }

    @EventHandler
    public void onAddServer(AddServerEvent event) {
        ProxyServer instance = ProxyServer.getInstance();
        InetSocketAddress address = new InetSocketAddress(
                event.getAddress(),
                event.getPort()
        );

        instance.getServers().put(event.getUuid(), instance.constructServerInfo(
                event.getUuid(),
                address,
                "",
                false
        ));
    }

    @EventHandler
    public void onRemoveServer(RemoveServerEvent event) {
        ProxyServer.getInstance().getServers().remove(event.getUuid());
    }
}