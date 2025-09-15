package co.analisys.gimnasio.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;

@Configuration
@EnableRabbit
public class RabbitMQConfig {
    public static final String CLASES_EXCHANGE = "clases.exchange";
    public static final String CLASES_EQUIPOS_QUEUE = "clases.horarios.equipos";
    public static final String CLASES_ROUTING_KEY = "clases.horario.actualizacion";

    @Bean
    public TopicExchange clasesExchange() {
        return new TopicExchange(CLASES_EXCHANGE);
    }

    @Bean
    public Queue clasesEquiposQueue() {
        return new Queue(CLASES_EQUIPOS_QUEUE, true);
    }

    @Bean
    public Binding clasesBinding(Queue clasesEquiposQueue, TopicExchange clasesExchange) {
        return BindingBuilder.bind(clasesEquiposQueue).to(clasesExchange).with(CLASES_ROUTING_KEY);
    }

    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}

