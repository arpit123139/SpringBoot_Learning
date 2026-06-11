package com.coddingshuttle.arpit.SpringBoot.dto;

import com.coddingshuttle.arpit.SpringBoot.entities.UserEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostDTO {

    private Long id;

    private String title;
    private String description;

    private UserDTO user;

}
