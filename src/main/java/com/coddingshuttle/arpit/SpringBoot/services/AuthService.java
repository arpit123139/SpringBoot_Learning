package com.coddingshuttle.arpit.SpringBoot.services;

import com.coddingshuttle.arpit.SpringBoot.dto.LoginDTO;
import com.coddingshuttle.arpit.SpringBoot.dto.LoginResponseDTO;
import com.coddingshuttle.arpit.SpringBoot.entities.UserEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {


    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;
    private final UserService userService;
    private final SessionService sessionService;

    public LoginResponseDTO login(LoginDTO loginDTO) {
        log.info("Entered Service!!!");
        Authentication authentication=
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getEmail(),
                        loginDTO.getPassword()));
        UserEntity user=(UserEntity) authentication.getPrincipal();

        String accessToken= jwtService.generateAccessToken(user);
        String refreshToken= jwtService.generateRefreshToken(user);

        sessionService.generateNewSession(user,refreshToken);

        log.info(accessToken);
        log.info("Exited Service!!!");
        return  new LoginResponseDTO(user.getId(), accessToken,refreshToken);

    }

    public LoginResponseDTO refreshToken(String refreshToken) {

        Long userId=jwtService.getUserIdFromToken(refreshToken);
        sessionService.validateSession(refreshToken);
        UserEntity user=userService.getUserById(userId);

        String accessToken=jwtService.generateAccessToken(user);

        return new LoginResponseDTO(userId,accessToken,refreshToken);
    }
}
