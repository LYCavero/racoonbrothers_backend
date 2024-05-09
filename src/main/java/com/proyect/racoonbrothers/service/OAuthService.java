package com.proyect.racoonbrothers.service;


import com.proyect.racoonbrothers.controller.rest.LoginRequest;
import com.proyect.racoonbrothers.controller.rest.LoginResponse;

public interface OAuthService {
    LoginResponse login(LoginRequest loginRequest);
}
