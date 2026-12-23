package tn.weyno.notification.config;

import tn.weyno.notification.event.VoyageEvent;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.DefaultClassMapper;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE = "weyno.exchange";
    public static final String QUEUE = "voyage.notification.queue";
    public static final String ROUTING_PATTERN = "voyage.*"; // reçoit voyage.retard ET voyage.depart

    /** 1. L'exchange de type topic (routage par motif de clé). */
    @Bean
    public TopicExchange weynoExchange() {
        return new TopicExchange(EXCHANGE);
    }

    /** 2. La file durable : les messages survivent à un redémarrage. */
    @Bean
    public Queue voyageQueue() {
        return QueueBuilder.durable(QUEUE).build();
    }

    /** 3. Le binding : relie la file à l'exchange pour les clés voyage.* */
    @Bean
    public Binding voyageBinding(Queue voyageQueue, TopicExchange weynoExchange) {
        return BindingBuilder.bind(voyageQueue).to(weynoExchange).with(ROUTING_PATTERN);
    }

    /**
     * 4. Le convertisseur JSON -> objet : le message porte le type du producteur
     * (tn.weyno.voyage.event.VoyageEvent), qu'on associe à notre classe locale.
     */
    @Bean
    public MessageConverter jsonMessageConverter() {
        JacksonJsonMessageConverter converter = new JacksonJsonMessageConverter();
        DefaultClassMapper classMapper = new DefaultClassMapper();
        classMapper.setTrustedPackages("tn.weyno.voyage.event");
        classMapper.setIdClassMapping(Map.of("tn.weyno.voyage.event.VoyageEvent", VoyageEvent.class));
        converter.setClassMapper(classMapper);
        return converter;
    }
}
