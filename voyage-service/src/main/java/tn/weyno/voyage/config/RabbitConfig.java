package tn.weyno.voyage.config;

import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Noms partagés avec notification-service + conversion des messages en JSON. */
@Configuration
public class RabbitConfig {

    public static final String EXCHANGE = "weyno.exchange";
    public static final String RK_RETARD = "voyage.retard";
    public static final String RK_DEPART = "voyage.depart";

    @Bean
    public MessageConverter jsonMessageConverter() {
        // RabbitTemplate utilise automatiquement ce bean pour sérialiser VoyageEvent en JSON
        return new JacksonJsonMessageConverter();
    }
}
