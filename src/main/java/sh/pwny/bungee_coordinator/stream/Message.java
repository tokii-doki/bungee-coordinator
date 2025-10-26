package sh.pwny.bungee_coordinator.stream;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;

public class Message {
    @JsonProperty("type")
    public MessageType type;

    @JsonProperty("data")
    public JsonNode data;

    public Message() {
        this.data = JsonNodeFactory.instance.objectNode();
    }
}