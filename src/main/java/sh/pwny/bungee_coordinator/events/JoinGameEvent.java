package sh.pwny.bungee_coordinator.events;

import com.fasterxml.jackson.databind.node.ObjectNode;
import net.md_5.bungee.api.plugin.Event;
import sh.pwny.bungee_coordinator.stream.Message;
import sh.pwny.bungee_coordinator.stream.MessageType;

public class JoinGameEvent extends Event {
    private final String player;

    public JoinGameEvent(String player) {
        this.player = player;
    }

    public String getPlayer() {
        return player;
    }

    public Message toMessage() {
        Message message = new Message();
        message.type = MessageType.JOIN_GAME;
        ((ObjectNode) message.data).put("player", this.player);
        return message;
    }
}
