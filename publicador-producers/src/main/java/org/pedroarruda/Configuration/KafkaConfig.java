package org.pedroarruda.Configuration;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.internals.Topic;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.Properties;

@ApplicationScoped
public class KafkaConfig {


    //configurações do kafka, listeners e etc

    @Produces
    @ApplicationScoped
    public Properties properties(
            @ConfigProperty(name = "kafka.bootstrap.servers") String bootstrapServers,
            @ConfigProperty(name = "kafka.client.id", defaultValue = "quarkus-producer") String clientId,
            @ConfigProperty(name = "kafka.acks", defaultValue = "all") String acks,
            @ConfigProperty(name = "kafka.key.serializer") String keySerializer,
            @ConfigProperty(name = "kafka.value.serializer") String valueSerializer
    ) {
        Properties props = new Properties();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        props.put(ProducerConfig.CLIENT_ID_CONFIG, clientId);
        props.put(ProducerConfig.ACKS_CONFIG, acks);
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, keySerializer);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, valueSerializer);

        return props;
    }



    @Produces
    public NewTopic publicadorSalvar() {
        return new NewTopic("publicador-salvar", 0, (short) 1);
    }

    @Produces
    public NewTopic publicadorSalvarFotoPerfil(){
        return new NewTopic("publicador-salvar-foto-perfil", 0, (short) 2);
    }

}
