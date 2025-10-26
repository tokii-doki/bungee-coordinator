package sh.pwny.bungee_coordinator.stream;

import com.fasterxml.jackson.databind.ObjectMapper;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Event;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import sh.pwny.bungee_coordinator.events.AddServerEvent;
import sh.pwny.bungee_coordinator.events.MovePlayerEvent;
import sh.pwny.bungee_coordinator.events.RemoveServerEvent;

import java.time.Duration;
import java.util.Arrays;
import java.util.Properties;

public class Notifier implements Runnable {
    private final KafkaConsumer<String, String> consumer;

    public Notifier() {
        Properties properties = new Properties();
        Thread.currentThread().setContextClassLoader(null);
        properties.setProperty(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "127.0.0.1:9092");
        properties.setProperty(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        properties.setProperty(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName());
        properties.setProperty(ConsumerConfig.GROUP_ID_CONFIG, "bungee_coordinator");
        properties.setProperty(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");

        consumer = new KafkaConsumer<>(properties);
        consumer.subscribe(Arrays.asList("coordinator"));
    }

    @Override
    public void run() {
        try {
            ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(10));

            for (ConsumerRecord<String, String> record : records) {
                Event event = null;
                ObjectMapper mapper = new ObjectMapper();
                Message message = mapper.readValue(record.value(), Message.class);

                switch (message.type) {
                    case MOVE_PLAYER -> event = new MovePlayerEvent(
                            message.data.get("player").asText(),
                            message.data.get("target").asText()
                    );
                    case ADD_SERVER -> event = new AddServerEvent(
                            message.data.get("uuid").asText(),
                            message.data.get("address").asText(),
                            message.data.get("port").asInt()
                    );
                    case REMOVE_SERVER -> event = new RemoveServerEvent(
                            message.data.get("uuid").asText()
                    );
                }
                if (event != null)
                    ProxyServer.getInstance().getPluginManager().callEvent(event);
            }
            Sender.getInstance().run();
        } catch (Exception exception) {
            System.err.println(exception);
        }
    }
}
