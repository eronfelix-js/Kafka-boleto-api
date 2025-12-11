package com.devFelix.Api.Boleto.Service.kafka;

import br.com.rocha.avro.Boleto;
import com.devFelix.Api.Boleto.Entity.BoletoEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BoletoProducer {


    @Value("${spring.kafka.topico-boleto}")
    private String topic;

    private final KafkaTemplate<String, Boleto> kafkaTemplate;

    public void sendMessage(Boleto boleto){
        int partition = getPartition(boleto);
        kafkaTemplate.send(topic, partition, getKey(boleto), boleto);
    }

    public int getPartition(Boleto boleto) {
        if (boleto.getCodigoBarras().toString().length() > 10) {
            return 0; // partition 0
        }
        return 1; // partition 1
    }

    public String getKey(Boleto boleto) {
        return boleto.getCodigoBarras().toString();
    }
}
