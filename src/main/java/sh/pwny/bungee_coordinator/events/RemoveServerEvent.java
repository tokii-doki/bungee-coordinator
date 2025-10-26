package sh.pwny.bungee_coordinator.events;

import net.md_5.bungee.api.plugin.Event;

/*
 * {
 *   "type": "REMOVE_SERVER",
 *   "data": {
 *      "uuid": "uuid", // name
 *   }
 * }
 * */
public class RemoveServerEvent extends Event {
    private final String uuid;

    public RemoveServerEvent(String uuid) {
        this.uuid = uuid;
    }

    public String getUuid() {
        return uuid;
    }
}
