package co.com.gym.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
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

    public static final String PAGOS_QUEUE = "pagos-queue";
    public static final String PAGOS_DLQ = "pagos-dlq";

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
    public Queue pagosQueue() {
        return org.springframework.amqp.core.QueueBuilder.durable(PAGOS_QUEUE)
                .withArgument("x-dead-letter-exchange", "")
                .withArgument("x-dead-letter-routing-key", PAGOS_DLQ)
                .withArgument("x-message-ttl", 30000)
                .build();
    }

    @Bean
    public Queue pagosDLQ() {
        return org.springframework.amqp.core.QueueBuilder.durable(PAGOS_DLQ).build();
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

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(messageConverter());
        return factory;
    }
}


