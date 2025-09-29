package com.rabbitmqwithspringboot.consumer;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
public class RabbitMQConsumer {

    private static final Logger LOGGER = Logger.getLogger(RabbitMQConsumer.class.getName());

    private final RabbitTemplate rabbitTemplate;

    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void receiveMessage(String message) {
        LOGGER.info(String.format("Received message from RabbitMQ: %s", message));
    }
}
