package co.analisys.gimnasio.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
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
    public Binding binding(Queue notificacionQueue, TopicExchange notificacionExchange) {
        return BindingBuilder.bind(notificacionQueue).to(notificacionExchange).with(NOTIFICACION_ROUTING_KEY);
    }

    @Bean
    public TopicExchange clasesExchange() {
        return new TopicExchange(CLASES_EXCHANGE);
    }

    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter());
        return rabbitTemplate;
    }
}


