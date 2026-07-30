package com.example.learnKafka.user_service.event;

import lombok.Data;
import org.hibernate.annotations.EmbeddedTable;

@Data
public class UserCreatedEvent {
    private Long id;
    private String email;

}

