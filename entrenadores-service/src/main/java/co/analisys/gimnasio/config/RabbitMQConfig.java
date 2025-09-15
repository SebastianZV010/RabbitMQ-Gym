package co.analisys.gimnasio.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;

@Configuration
@EnableRabbit
public class RabbitMQConfig {
    public static final String NOTIFICACION_QUEUE = "notificacion.queue";
    public static final String NOTIFICACION_EXCHANGE = "notificacion.exchange";
    public static final String NOTIFICACION_ROUTING_KEY = "notificacion.routingkey";
    public static final String CLASES_EXCHANGE = "clases.exchange";
    public static final String CLASES_ENTRENADORES_QUEUE = "clases.horarios.entrenadores";
    public static final String CLASES_ROUTING_KEY = "clases.horario.actualizacion";

    @Bean
    public Queue notificacionQueue() {
        return new Queue(NOTIFICACION_QUEUE, true);
    }

    @Bean
    public TopicExchange notificacionExchange() {
        return new TopicExchange(NOTIFICACION_EXCHANGE);
    }

    @Bean
    public Binding notificacionBinding(Queue notificacionQueue, TopicExchange notificacionExchange) {
        return BindingBuilder.bind(notificacionQueue).to(notificacionExchange).with(NOTIFICACION_ROUTING_KEY);
    }

    @Bean
    public TopicExchange clasesExchange() {
        return new TopicExchange(CLASES_EXCHANGE);
    }

    @Bean
    public Queue clasesEntrenadoresQueue() {
        return new Queue(CLASES_ENTRENADORES_QUEUE, true);
    }

    @Bean
    public Binding clasesBinding(Queue clasesEntrenadoresQueue, TopicExchange clasesExchange) {
        return BindingBuilder.bind(clasesEntrenadoresQueue).to(clasesExchange).with(CLASES_ROUTING_KEY);
    }

    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}

