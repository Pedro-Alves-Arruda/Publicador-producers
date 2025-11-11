package org.pedroarruda.Configuration;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@ApplicationScoped
public class KafkaTopicInitializer {

    private final AdminClient adminClient;
    private final Set<NewTopic> topics;

    @Inject
    public KafkaTopicInitializer(Set<NewTopic> topics) {
        this.topics = topics;

        Map<String, Object> props = new HashMap<>();
        props.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        this.adminClient = AdminClient.create(props);
    }

    void onStart(@Observes StartupEvent ev) {
        if (topics.isEmpty()) return;

        try {
            adminClient.createTopics(topics).all().get();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
