package com.coddingshuttle.arpit.SpringBoot.services;

import com.coddingshuttle.arpit.SpringBoot.dto.LoginDTO;
import com.coddingshuttle.arpit.SpringBoot.entities.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {


    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;

    public String login(LoginDTO loginDTO) {
        Authentication authentication=
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getEmail(),
                        loginDTO.getPassword()));
        UserEntity user=(UserEntity) authentication.getPrincipal();

        return jwtService.generateToken(user);

    }
}
