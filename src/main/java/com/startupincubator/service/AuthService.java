package com.startupincubator.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.startupincubator.dto.JwtResponse;
import com.startupincubator.dto.LoginRequest;
import com.startupincubator.dto.RegisterRequest;
import com.startupincubator.entity.Role;
import com.startupincubator.entity.User;
import com.startupincubator.repository.UserRepository;
import com.startupincubator.security.JwtService;


@Service
public class AuthService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;

    }



    // Register User
    public String register(RegisterRequest request) {


        if(userRepository.existsByEmail(request.getEmail())){

            return "Email already exists!";

        }


        User user = new User();

        user.setFullName(request.getFullName());

        user.setEmail(request.getEmail());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );


        if(request.getRole()!=null){

            user.setRole(request.getRole());

        }
        else{

            user.setRole(Role.STARTUP);

        }


        user.setVerified(false);


        userRepository.save(user);


        return "User registered successfully!";

    }





    // Login User
    public JwtResponse login(LoginRequest request) {


        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(
                    () -> new RuntimeException(
                        "Invalid email or password"
                    )
                );


        if(!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )){

            throw new RuntimeException(
                    "Invalid email or password"
            );

        }


        String token = jwtService.generateToken(
                user.getEmail()
        );                


        return new JwtResponse(
                token,
                user.getEmail(),
                user.getRole().name()
        );

    }

}