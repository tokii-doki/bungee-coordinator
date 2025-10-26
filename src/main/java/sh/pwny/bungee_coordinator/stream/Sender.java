package sh.pwny.bungee_coordinator.stream;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public final class Sender {
    private static Sender instance;
    private final KafkaProducer<String, String> producer;
    private List<Message> queue = new ArrayList<>();

    public Sender() {
        Properties properties = new Properties();
        Thread.currentThread().setContextClassLoader(null);
        properties.setProperty(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "127.0.0.1:9092");
        properties.setProperty(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
        properties.setProperty(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());

        producer = new KafkaProducer<>(properties);
    }

    public void run() {
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            for (int i = queue.size() - 1; i >= 0; i--) {
                ProducerRecord<String, String> record = new ProducerRecord<>("events", objectMapper.writeValueAsString(queue.get(i)));
                producer.send(record);
                queue.remove(i);
            }
            producer.flush();
        } catch (Exception exception) {
            System.err.println(exception);
        }
    }

    public static Sender getInstance() {
        if (instance == null) {
            instance = new Sender();
        }
        return instance;
    }

    public void addMessage(Message message) {
        this.queue.add(message);
    }
}
