package com.proyect.racoonbrothers.data.dao;


import com.proyect.racoonbrothers.data.dto.ManagerEmployeeDto;
import com.proyect.racoonbrothers.data.dto.ManagerProductDto;

import java.util.List;

public interface ManagerDao {


    List<ManagerProductDto> listResultManagerProduct();

    List<ManagerEmployeeDto> listResultManagerEmployee();

}
