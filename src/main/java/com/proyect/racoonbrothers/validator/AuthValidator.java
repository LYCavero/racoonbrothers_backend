package com.proyect.racoonbrothers.validator;

import com.proyect.racoonbrothers.rest.LoginRequest;

public interface AuthValidator {

    void validateLogin(LoginRequest loginRequest) ;

}
