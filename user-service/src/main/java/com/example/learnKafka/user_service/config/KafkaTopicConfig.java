package com.example.learnKafka.user_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic userRandomTopic(){
        return new NewTopic("user-random-topic",3,(short)1);
    }

    @Bean
    public NewTopic userCreatedTopic(){
        return new NewTopic("user-topic",3,(short)1);
    }
}
