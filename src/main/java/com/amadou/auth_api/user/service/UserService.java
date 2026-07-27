package com.amadou.auth_api.user.service;

import com.amadou.auth_api.user.entity.User;
import com.amadou.auth_api.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public User findByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Utilisateur non trouvé"
                        )
                );
    }


    public boolean existsByEmail(String email){

        return userRepository.existsByEmail(email);
    }


    public User save(User user){

        return userRepository.save(user);
    }
}