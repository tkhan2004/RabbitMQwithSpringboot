package com.rabbitmqwithspringboot.consumer;

import com.rabbitmqwithspringboot.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
@RequiredArgsConstructor
public class RabbitMQJsonConsumer {

    private Logger LOGGER = Logger.getLogger(RabbitMQConsumer.class.getName());

    @RabbitListener(queues = "${rabbitmq.queue.json.name}")
    public void receiveMessage(User user) {
        LOGGER.info(String.format("Received JSON message from RabbitMQ -> %s", user));

    }
}
