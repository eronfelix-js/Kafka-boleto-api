package com.devFelix.Api.Boleto.Service.kafka;

import br.com.rocha.avro.Boleto;
import com.devFelix.Api.Boleto.Dto.BoletoMapper;
import com.devFelix.Api.Boleto.Service.BoletoService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificacaoConsumer {

    private final KafkaTemplate<String, Boleto> kafkaTemplate;
    private final BoletoService service;

    Logger LOGGER = LoggerFactory.getLogger(NotificacaoConsumer.class);

    @KafkaListener(topics = "topico-notificacoes")
    public void consumirNotificacao(@Payload Boleto boleto){
        LOGGER.info("Notificação recebida no tópico de notificações: {}", boleto);
        service.atualizarBoleto(BoletoMapper.toEntity(boleto));


    }
}
