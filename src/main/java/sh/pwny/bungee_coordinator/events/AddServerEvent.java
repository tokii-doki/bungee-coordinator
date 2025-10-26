package sh.pwny.bungee_coordinator.events;

import net.md_5.bungee.api.plugin.Event;

/*
 * {
 *   "type": "ADD_SERVER",
 *   "data": {
 *      "uuid": "uuid", // name
 *      "address": "localhost",
 *      "port": 25565,
 *   }
 * }
 * */
public class AddServerEvent extends Event {
    private final String uuid;
    private final String address;
    private final Integer port;

    public AddServerEvent(String uuid, String address, Integer port) {
        this.uuid = uuid;
        this.address = address;
        this.port = port;
    }

    public String getUuid() {
        return uuid;
    }

    public String getAddress() {
        return address;
    }

    public Integer getPort() {
        return port;
    }
}
