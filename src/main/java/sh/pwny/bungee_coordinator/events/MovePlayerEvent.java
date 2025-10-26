package sh.pwny.bungee_coordinator.events;

import net.md_5.bungee.api.plugin.Event;


/*
 * {
 *   "type": "MOVE_PLAYER",
 *   "data": {
 *     "player": "SandwichAuThon",
 *     "target": "uuid"
 *   }
 * }
 * */
public class MovePlayerEvent extends Event {
    private final String playerName;
    private final String target;

    public MovePlayerEvent(String playerName, String target) {
        this.playerName = playerName;
        this.target = target;
    }

    public String getPlayerName() {
        return this.playerName;
    }

    public String getTarget() {
        return this.target;
    }
}