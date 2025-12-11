package dev.felix.validate_boleto.Service.kafka;

import br.com.rocha.avro.Boleto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificaçãoProducer {

    @Value("${spring.kafka.topico-notificacao}")
    public String notificacaoTopic;

    private final KafkaTemplate<String, Boleto> kafkaTemplate;

    public void enviarMensagem(Boleto boleto){
        kafkaTemplate.send(notificacaoTopic, boleto);
    }
}
