package com.coddingshuttle.arpit.SpringBoot.services;

import com.coddingshuttle.arpit.SpringBoot.dto.LoginDTO;
import com.coddingshuttle.arpit.SpringBoot.dto.SignUpDTO;
import com.coddingshuttle.arpit.SpringBoot.dto.UserDTO;
import com.coddingshuttle.arpit.SpringBoot.entities.UserEntity;
import com.coddingshuttle.arpit.SpringBoot.exceptions.ResourceNotFoundException;
import com.coddingshuttle.arpit.SpringBoot.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {  //the username is
        // comming from the Authentication obj defined in Auth service during login
        return userRepository.findByEmail(username)
                .orElseThrow(()->new BadCredentialsException("Credential not correct"));
    }

    public UserEntity getUserById(Long userId){
        return userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User not Found"));
    }

    public UserDTO signUp(SignUpDTO signUpDTO) {

        Optional< UserEntity > user = userRepository.findByEmail(signUpDTO.getEmail());
        if(user.isPresent()){
            throw new BadCredentialsException("User with email already exsist");
        }

        UserEntity tocreate = modelMapper.map(signUpDTO,UserEntity.class);
        tocreate.setPassword(passwordEncoder.encode(tocreate.getPassword()));
        UserEntity createdUser= userRepository.save(tocreate);

        return modelMapper.map(createdUser,UserDTO.class);
    }


    public UserEntity findByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    public UserEntity save(UserEntity newUser) {
        return userRepository.save(newUser);
    }
}
