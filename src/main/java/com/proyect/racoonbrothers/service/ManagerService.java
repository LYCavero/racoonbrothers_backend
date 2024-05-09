package com.proyect.racoonbrothers.service;

import com.proyect.racoonbrothers.data.dto.AccountDto;
import com.proyect.racoonbrothers.controller.rest.ManagerEmployeeListResponse;
import com.proyect.racoonbrothers.controller.rest.ManagerProductListResponse;
import com.proyect.racoonbrothers.controller.rest.ManagerRegisterOrderRequest;
import com.proyect.racoonbrothers.controller.rest.ManagerRegisterOrderResponse;

public interface ManagerService {
    ManagerProductListResponse listManagerProduct();

    ManagerEmployeeListResponse listManagerEmployee();

    ManagerRegisterOrderResponse managerRegisterOrder(AccountDto token, ManagerRegisterOrderRequest managerRegisterOrderRequest);
}
