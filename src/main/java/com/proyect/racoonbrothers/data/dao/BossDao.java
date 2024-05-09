package com.proyect.racoonbrothers.data.dao;

import com.proyect.racoonbrothers.data.dto.BossOrderDto;
import com.proyect.racoonbrothers.data.dto.BossOrderProductDto;
import com.proyect.racoonbrothers.data.dto.BossProductDto;
import com.proyect.racoonbrothers.data.dto.BossEmployeeDto;

import java.util.List;

public interface BossDao {

    List<BossEmployeeDto> listResultBossEmployee();

    List<BossProductDto> listResultBossProduct();

    List<BossOrderDto> listResultBossOrder();

    List<BossOrderProductDto> listResultBossOrderProduct(Long idRecordOrder);
}
