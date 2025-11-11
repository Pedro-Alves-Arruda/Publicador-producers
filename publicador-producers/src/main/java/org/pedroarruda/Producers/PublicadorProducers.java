package org.pedroarruda.Producers;

import jakarta.inject.Inject;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.pedroarruda.DTO.PublicadorDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Properties;

public class PublicadorProducers {


    private final KafkaProducer<String, PublicadorDTO> producer;

    @Inject
    public PublicadorProducers(Properties props){
        this.producer = new KafkaProducer<>(props);
    }


    private static final Logger log = LoggerFactory.getLogger(PublicadorProducers.class);

    public String enviarMensagemPublicadorSalvar(PublicadorDTO publicador){
        try{

            ProducerRecord<String, PublicadorDTO> record = new ProducerRecord<>("publicador-salvar", publicador);

            producer.send(record, (metadata, ex) -> {
                if (ex != null) {
                    log.error("Erro ao enviar mensagem para Kafka: " + ex.getMessage());
                } else {
                    log.info("✅ Mensagem enviada para %s [%d] offset %d%n",
                            metadata.topic(), metadata.partition(), metadata.offset());
                }
            });
            return "Publicador cadastrado com sucesso";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
