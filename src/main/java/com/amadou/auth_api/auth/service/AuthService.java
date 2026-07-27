package com.amadou.auth_api.auth.service;


import com.amadou.auth_api.auth.dto.RegisterRequest;
import com.amadou.auth_api.auth.dto.RegisterResponse;
import com.amadou.auth_api.user.entity.Role;
import com.amadou.auth_api.user.entity.User;
import com.amadou.auth_api.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthService {


    private final UserService userService;

    private final PasswordEncoder passwordEncoder;


    public RegisterResponse register(RegisterRequest request){


        if(userService.existsByEmail(request.getEmail())){
            throw new RuntimeException(
                    "Email déjà utilisé"
            );
        }


        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );


        user.setRole(Role.USER);

        // activation email plus tard
        user.setEnabled(false);
        user.setEmailVerified(false);


        User savedUser = userService.save(user);


        return RegisterResponse.builder()
                .id(savedUser.getId())
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .email(savedUser.getEmail())
                .message("Compte créé avec succès")
                .build();
    }
}