package com.proyect.racoonbrothers.service.impl;

import com.proyect.racoonbrothers.dto.UserDto;
import com.proyect.racoonbrothers.entity.AccountTb;
import com.proyect.racoonbrothers.entity.RoleTb;
import com.proyect.racoonbrothers.repository.AccountRepository;
import com.proyect.racoonbrothers.repository.RoleRepository;
import com.proyect.racoonbrothers.rest.LoginRequest;
import com.proyect.racoonbrothers.rest.LoginResponse;
import com.proyect.racoonbrothers.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    RoleRepository roleRepository;

    @Override
    public LoginResponse login(LoginRequest loginRequest) {

        Optional<AccountTb> accountExist = accountRepository.findByUsername(loginRequest.getUsername());
        LoginResponse response = new LoginResponse();
        BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();
        System.out.println(accountExist.isEmpty());
        if (accountExist.isEmpty() || accountExist.get().getStatus().equals(0) || !bcrypt.matches(loginRequest.getPassword(),accountExist.get().getPassword())) {
            response.setCode(400);
            response.setMessage("username o contraseña inválidas");
        }else {
            AccountTb account = accountExist.get();
            if (!account.getStatus().equals(1)) {
                response.setCode(401);
                response.setMessage("cuenta inactiva");
            } else if (!account.isEnable()) {
                response.setCode(403);
                response.setMessage("la cuenta no está verificada");
            } else {
                UserDto user = new UserDto();
                user.setIdAccount(accountExist.get().getId());
//            user.setUsername(accountExist.get().getUsername());
                Optional<RoleTb> role = roleRepository.findById(account.getIdRole());
//                user.setRole("USER");
                user.setRole(role.get().getName().name());
                response.setCode(200);
                response.setMessage("Inicio de sesión exitoso");
//                response.setToken(jwtUtils.generateToken(user));
            }
        }
        return response;
    }
}
