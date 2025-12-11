package dev.felix.validate_boleto.Service.kafka;

import br.com.rocha.avro.Boleto;
import dev.felix.validate_boleto.Mapper.BoletoMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BoletoConsumer  {

    private final ValidacaoService service;

    public static Logger LOGGER = LoggerFactory.getLogger(BoletoConsumer.class);

    @KafkaListener(topics = "topico-boleto", groupId = "validate-boleto-group")
    public void consumeMessage(@Payload Boleto boleto, Acknowledgment ack) throws InterruptedException {
        LOGGER.info("Boleto recebido no tópico de validação: {}", boleto);
        Thread.sleep(3000);
        ack.acknowledge();
        service.validarBoleto(BoletoMapper.toEntity(boleto));
    }


}
