package com.proyect.racoonbrothers.service;

import com.proyect.racoonbrothers.rest.LoginRequest;
import com.proyect.racoonbrothers.rest.LoginResponse;

public interface AuthService {


    LoginResponse login(LoginRequest loginRequest);
}
