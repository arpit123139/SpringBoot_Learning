package com.coddingshuttle.arpit.SpringBoot.dto;

import com.coddingshuttle.arpit.SpringBoot.annotation.EmployeRoleValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.websocket.server.ServerEndpoint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private Long id;
    @NotNull(message = "Name is Required")
    private String name;
    private String email;
    private int age;

    @EmployeRoleValidation
    private String role;

    private LocalDate join_date;
    @JsonProperty("isActive")
    private boolean isActive;
}
