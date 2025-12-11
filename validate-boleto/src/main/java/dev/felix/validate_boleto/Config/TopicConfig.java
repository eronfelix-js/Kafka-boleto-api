package dev.felix.validate_boleto.Config;

import br.com.rocha.avro.Boleto;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;

@Configuration
@RequiredArgsConstructor
public class TopicConfig {

    @Value("${spring.kafka.topico-notificacao}")
    public String notificacaoTopic;

    @Bean
    public NewTopic newTopic(){
        return TopicBuilder.name(notificacaoTopic).build();
    }

}
