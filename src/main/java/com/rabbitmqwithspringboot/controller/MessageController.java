package com.rabbitmqwithspringboot.controller;
import com.rabbitmqwithspringboot.entity.User;
import com.rabbitmqwithspringboot.publisher.RabbitMQJsonProducer;
import com.rabbitmqwithspringboot.publisher.RabbitMQProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class MessageController {

    private final RabbitMQProducer rabbitMQProducer;

    private final RabbitMQJsonProducer rabbitMQJsonProducer;

    @GetMapping("/publish")
    public ResponseEntity<String> publishMessage(@RequestParam String message) {
        rabbitMQProducer.sendMessage(message);
        return ResponseEntity.status(HttpStatus.OK).body(message);
    }

    @GetMapping("/user")
    public ResponseEntity<String> user(@RequestParam Long id,@RequestParam String username, @RequestParam String password) {

        User user = new User(id, username, password);

        rabbitMQJsonProducer.sendJsonMessage(user);
        return ResponseEntity.status(HttpStatus.OK).body(user.toString());
    }

}
