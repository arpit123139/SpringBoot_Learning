package com.coddingshuttle.arpit.SpringBoot.utils;

import com.coddingshuttle.arpit.SpringBoot.entities.enums.Permission;
import com.coddingshuttle.arpit.SpringBoot.entities.enums.Permission.*;
import com.coddingshuttle.arpit.SpringBoot.entities.enums.Role;
import com.coddingshuttle.arpit.SpringBoot.entities.enums.Role.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static com.coddingshuttle.arpit.SpringBoot.entities.enums.Permission.*;
import static com.coddingshuttle.arpit.SpringBoot.entities.enums.Role.ADMIN;
import static com.coddingshuttle.arpit.SpringBoot.entities.enums.Role.USER;
@Slf4j
public class roleToPermission {

    private static Map<Role, Set<Permission>> map= Map.of(
            USER,Set.of(USER_VIEW,POST_VIEW),
            ADMIN,Set.of(POST_CREATE,USER_CREATE)
    );


    public static Set<SimpleGrantedAuthority> getAuthoritiesForRole(Role role)
    {
        log.info("role to permission mapping");
        log.info("role to permission mapping "+map.get(role));
        return map.get(role).stream().map(permission -> new SimpleGrantedAuthority(permission.name())).collect(Collectors.toSet());
    }

}
