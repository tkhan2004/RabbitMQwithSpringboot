package com.rabbitmqwithspringboot.publisher;

import com.rabbitmqwithspringboot.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;


@Service
@RequiredArgsConstructor
public class RabbitMQJsonProducer {
    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.binding.json.name}")
    private String binding;

    private Logger LOGGER = Logger.getLogger(RabbitMQProducer.class.getName());

    private final RabbitTemplate rabbitTemplate;

    public void sendJsonMessage(User user) {
        LOGGER.info(String.format("Sending JSON message to RabbitMQ -> %s", user.toString()));
        rabbitTemplate.convertAndSend(exchange, binding, user);
    }

}
