package com.coddingshuttle.arpit.SpringBoot.controllers;

import com.coddingshuttle.arpit.SpringBoot.dto.LoginDTO;
import com.coddingshuttle.arpit.SpringBoot.dto.LoginResponseDTO;
import com.coddingshuttle.arpit.SpringBoot.dto.SignUpDTO;
import com.coddingshuttle.arpit.SpringBoot.dto.UserDTO;
import com.coddingshuttle.arpit.SpringBoot.services.AuthService;
import com.coddingshuttle.arpit.SpringBoot.services.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final UserService userService;
    private final AuthService authService;


    @PostMapping("/signup")
    public ResponseEntity<UserDTO> signup (@RequestBody SignUpDTO signUpDTO)
    {
        UserDTO userDTO=userService.signUp(signUpDTO);
        return new ResponseEntity<>(userDTO, HttpStatus.OK);

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login (@RequestBody LoginDTO loginDTO , HttpServletResponse res)
    {
        log.info("Entered Controller!!!");
        LoginResponseDTO resp=authService.login(loginDTO);
        Cookie cookie=new Cookie("refreshToken",resp.getRefreshToken());
        cookie.setHttpOnly(true);
        res.addCookie(cookie);
        log.info("Exited Controller!!!");
        return new ResponseEntity<>(resp,HttpStatus.OK);
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponseDTO> refresh (HttpServletRequest request)
    {
        Cookie cookie[]= request.getCookies();

       String refreshToken=
               Arrays.stream(cookie).filter(cookie1 -> "refreshToken".equals(cookie1.getName()))
                       .findFirst()
                       .map(Cookie::getValue)
                       .orElseThrow(()->new AuthenticationServiceException("Refresh token not found"));



       LoginResponseDTO loginResponseDTO= authService.refreshToken(refreshToken);


        return new ResponseEntity<>(loginResponseDTO,HttpStatus.OK);
    }
}
