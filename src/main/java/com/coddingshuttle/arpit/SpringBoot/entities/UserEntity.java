package com.coddingshuttle.arpit.SpringBoot.entities;

import com.coddingshuttle.arpit.SpringBoot.entities.enums.Permission;
import com.coddingshuttle.arpit.SpringBoot.entities.enums.Role;
import com.coddingshuttle.arpit.SpringBoot.utils.roleToPermission;
import jakarta.persistence.*;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "user")
@Slf4j
public class UserEntity implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(unique = true)
    private String email;

    private String password;

    private String name;

    @Enumerated(EnumType.STRING)
    @ElementCollection(fetch = FetchType.EAGER)
    private Set<Role> roles ;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<SimpleGrantedAuthority>authorities= new HashSet<>();
        log.info("GET AUTHORITIES");
        this.roles.stream().forEach(role -> {
            Set<SimpleGrantedAuthority> permission= roleToPermission.getAuthoritiesForRole(role);
            authorities.addAll(permission);
            authorities.add(new SimpleGrantedAuthority("ROLE_"+role));
        });
        return authorities;

    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.email;
    }
}
