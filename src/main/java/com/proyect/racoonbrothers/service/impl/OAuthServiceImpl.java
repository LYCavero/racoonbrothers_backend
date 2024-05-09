package com.proyect.racoonbrothers.service.impl;

import com.proyect.racoonbrothers.data.dao.OAuthDao;
import com.proyect.racoonbrothers.data.dto.AccountDto;
import com.proyect.racoonbrothers.controller.rest.LoginRequest;
import com.proyect.racoonbrothers.controller.rest.LoginResponse;
import com.proyect.racoonbrothers.service.OAuthService;
import com.proyect.racoonbrothers.util.LogUtil;
import com.proyect.racoonbrothers.util.TokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OAuthServiceImpl implements OAuthService {

    @Autowired
    OAuthDao oAuthDao;

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        LogUtil.info("login() -> loginRequest: username: " + loginRequest.getUsername() + ", passwordIsEmpty: " + loginRequest.getPassword().isBlank());
        LoginResponse loginResponse = new LoginResponse();
        List<AccountDto> accounts = oAuthDao.listAccountByUsernameAndPassword(loginRequest.getUsername(), loginRequest.getPassword());
        if (accounts.isEmpty()) {
            loginResponse.setStatus(401);
            loginResponse.setMessage("Usuario o contrasña inválidas");
        } else {
            AccountDto account = accounts.get(0);
            if (account.getStatus() != 1) {
                loginResponse.setStatus(403);
                loginResponse.setMessage("Su cuenta se encuentra bloqueada");
            } else {
                loginResponse.setStatus(200);
                loginResponse.setMessage("Inicio de sesión exitoso");
                loginResponse.setRoleType(account.getRoleType());
                loginResponse.setToken(TokenUtil.generateToken(account));
            }
        }
        return loginResponse;
    }
}
