package com.amadou.auth_api.auth.controller;


import com.amadou.auth_api.auth.dto.RegisterRequest;
import com.amadou.auth_api.auth.dto.RegisterResponse;
import com.amadou.auth_api.auth.service.AuthService;
import com.amadou.auth_api.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {


    private final AuthService authService;


    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @RequestBody RegisterRequest request
    ){

        RegisterResponse response = authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

}
