package com.rabbitmqwithspringboot.publisher;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
public class RabbitMQProducer {

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.binding.name}")
    private String binding;

    private final RabbitTemplate rabbitTemplate;

    private static final Logger LOGGER = Logger.getLogger(RabbitMQProducer.class.getName());

    public void sendMessage(String message) {
        LOGGER.info(String.format("Sending message to RabbitMQ: %s", message));
        rabbitTemplate.convertAndSend(exchange, binding, message);
    }


}
