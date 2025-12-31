package pt.ulusofona.cd.notification.events;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import pt.ulusofona.cd.notification.dto.RestaurantNotifiedEvent;

@Service
public class RestaurantNotifiedProducer {

    private final KafkaTemplate<String, Object> kafka;

    public RestaurantNotifiedProducer(KafkaTemplate<String, Object> kafka) {
        this.kafka = kafka;
    }

    public void publish(RestaurantNotifiedEvent event) {
        kafka.send("restaurant.notified", event);
    }
}
