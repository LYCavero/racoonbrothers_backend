package com.proyect.racoonbrothers.service;

import com.proyect.racoonbrothers.rest.LoginRequest;
import com.proyect.racoonbrothers.rest.LoginResponse;
import com.proyect.racoonbrothers.rest.RegenerateOtpResponse;
import com.proyect.racoonbrothers.rest.VerifyAccountResponse;

public interface AuthService {
    LoginResponse login(LoginRequest loginRequest);

    RegenerateOtpResponse regenerateOtp(String email);

    void sendMail(String mail);

    VerifyAccountResponse verifyAccount(String email, String otp);
}
