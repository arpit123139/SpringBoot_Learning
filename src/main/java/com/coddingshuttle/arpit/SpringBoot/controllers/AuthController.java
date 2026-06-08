package com.coddingshuttle.arpit.SpringBoot.controllers;

import com.coddingshuttle.arpit.SpringBoot.dto.LoginDTO;
import com.coddingshuttle.arpit.SpringBoot.dto.SignUpDTO;
import com.coddingshuttle.arpit.SpringBoot.dto.UserDTO;
import com.coddingshuttle.arpit.SpringBoot.services.AuthService;
import com.coddingshuttle.arpit.SpringBoot.services.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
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
    public ResponseEntity<String> login (@RequestBody LoginDTO loginDTO , HttpServletResponse res)
    {
        String token=authService.login(loginDTO);
        Cookie cookie=new Cookie("token",token);
        cookie.setHttpOnly(true);
        res.addCookie(cookie);

        return new ResponseEntity<>(token,HttpStatus.OK);
    }
}
