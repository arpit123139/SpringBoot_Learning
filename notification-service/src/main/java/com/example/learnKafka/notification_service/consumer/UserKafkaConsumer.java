package com.example.learnKafka.notification_service.consumer;

import com.example.learnKafka.user_service.event.UserCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserKafkaConsumer {

    @KafkaListener(topics = "user-random-topic")
    public void handleUserRandomTopic(String message){
        log.info("message received {}",message);
    }
    @KafkaListener(topics = "user-random-topic")
    public void handleUserRandomTopic1(String message){
        log.info("message received {}",message);
    }
    @KafkaListener(topics = "user-random-topic")
    public void handleUserRandomTopic2(String message){
        log.info("message received {}",message);
    }
    @KafkaListener(topics = "user-random-topic")
    public void handleUserRandomTopic3(String message){
        log.info("message received {}",message);
    }


    @KafkaListener(topics = "user-topic")
    public void handleUserCreatedTopic(UserCreatedEvent userCreatedEvent){
        log.info("handle User Created Event {}",userCreatedEvent);
    }
}
