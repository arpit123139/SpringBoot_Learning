package com.coddingshuttle.arpit.SpringBoot.dto;

import com.coddingshuttle.arpit.SpringBoot.entities.enums.Permission;
import com.coddingshuttle.arpit.SpringBoot.entities.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SignUpDTO {

    private String email;
    private String password;
    private String name;
    private Set<Role> roles;
    private Set<Permission> permissions;
}
