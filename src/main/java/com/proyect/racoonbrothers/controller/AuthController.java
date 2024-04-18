package com.proyect.racoonbrothers.controller;

import com.proyect.racoonbrothers.exception.RacoonBrohterException;
import com.proyect.racoonbrothers.rest.LoginRequest;
import com.proyect.racoonbrothers.service.AuthService;
import com.proyect.racoonbrothers.validator.AuthValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/auth")
public class AuthController {

    @Autowired
    AuthValidator authValidator;
    @Autowired
    AuthService authService;

    @GetMapping(value = "/hello")
    public void hello(){
        System.out.println("Hola");
    }

    @PostMapping(value = "/login", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> login(/*@RequestBody MultiValueMap<String,String>paramMap*/
            @RequestBody LoginRequest loginRequest) throws RacoonBrohterException {
        authValidator.validateLogin(loginRequest);
        return ResponseEntity.ok(authService.login(loginRequest));
    }

}
