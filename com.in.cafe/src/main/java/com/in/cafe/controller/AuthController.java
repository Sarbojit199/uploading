package com.in.cafe.controller;


import com.in.cafe.dto.request.LoginRequest;
import com.in.cafe.dto.request.UserRequest;
import com.in.cafe.dto.response.LoginResponse;
import com.in.cafe.dto.response.MessageResponse;
import com.in.cafe.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")

public class AuthController {

    @Autowired
    private AuthService authService;
    @PostMapping("/signup")

    public ResponseEntity<MessageResponse> signup(@RequestBody UserRequest userRequest){

        return ResponseEntity.ok(authService.signup(userRequest));

        // message resonse from
        //dto response we add valid menthod for userrequest, we can add validatio logic to the field6666666666666

    }

    /*@GetMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest){
        LoginResponse response = authService.login(loginRequest.getEmail(), loginRequest.getPassowrd());
        return ResponseEntity.ok(response);
    }*/




}
