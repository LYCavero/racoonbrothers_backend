package com.proyect.racoonbrothers.service.impl;

import com.proyect.racoonbrothers.controller.rest.*;
import com.proyect.racoonbrothers.data.dao.BossDao;
import com.proyect.racoonbrothers.data.dto.BossOrderProductDto;
import com.proyect.racoonbrothers.data.dto.BossProductDto;
import com.proyect.racoonbrothers.data.dto.BossOrderDto;
import com.proyect.racoonbrothers.data.entity.AccountTb;
import com.proyect.racoonbrothers.data.entity.HistoryAttendanceTb;
import com.proyect.racoonbrothers.data.entity.PersonTb;
import com.proyect.racoonbrothers.data.entity.ProductTb;
import com.proyect.racoonbrothers.data.dto.BossEmployeeDto;
import com.proyect.racoonbrothers.repository.AccountRepository;
import com.proyect.racoonbrothers.repository.HistoryAttendanceRepository;
import com.proyect.racoonbrothers.repository.PersonRepository;
import com.proyect.racoonbrothers.repository.ProductRepository;
import com.proyect.racoonbrothers.controller.rest.BossOrderListResponse;
import com.proyect.racoonbrothers.service.BossService;
import com.proyect.racoonbrothers.service.CodeFactory;
import com.proyect.racoonbrothers.util.LogUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class BossServiceImpl implements BossService {

    @Autowired
    BossDao bossDao;

    @Autowired
    PersonRepository personRepository;
    @Autowired
    HistoryAttendanceRepository historyAttendanceRepository;

    @Autowired
    AccountRepository accountRepository;
    @Autowired
    ProductRepository productRepository;

    @Override
    public BoosRegisterEmployeeResponse bossRegisterEmployee(BossRegisterEmployeeRequest bossRegisterEmployeeRequest) {
        LogUtil.info("bossRegisterEmployeeRequest -> " + bossRegisterEmployeeRequest);

//        Optional<PersonTb> personExist = personRepository.findByEmail(registerEmployeesRequest.getEmail());
        List<PersonTb> listPerson = personRepository.findAll();
        BaseResponse baseResponse = getResponse(listPerson,
                bossRegisterEmployeeRequest.getDni(),
                bossRegisterEmployeeRequest.getEmail(),
                bossRegisterEmployeeRequest.getCellphone(),
                bossRegisterEmployeeRequest.getName(),
                bossRegisterEmployeeRequest.getLastname(),
                bossRegisterEmployeeRequest.getMotherLastname());

        if (baseResponse.getStatus().equals(400)) {
            return new BoosRegisterEmployeeResponse(baseResponse.getStatus(), baseResponse.getMessage());
        }

        PersonTb newPerson = generatePerson(bossRegisterEmployeeRequest.getName(),
                bossRegisterEmployeeRequest.getLastname(),
                bossRegisterEmployeeRequest.getMotherLastname(),
                bossRegisterEmployeeRequest.getDni(),
                bossRegisterEmployeeRequest.getEmail(),
                bossRegisterEmployeeRequest.getCellphone());

        AccountTb newAccount = generateAccount(bossRegisterEmployeeRequest.getName(),
                bossRegisterEmployeeRequest.getEmail(),
                bossRegisterEmployeeRequest.getRole());

        accountRepository.save(newAccount);

        newPerson.setIdAccount(newAccount.getId());

        personRepository.save(newPerson);

        return new BoosRegisterEmployeeResponse(200, "Se registró los datos del empleado");
    }

    @Override
    public BossEmployeeListResponse listBossEmployee() {
        BossEmployeeListResponse bossEmployeeListResponse = new BossEmployeeListResponse();
        List<BossEmployeeDto> listBossEmployee = bossDao.listResultBossEmployee();
        if (listBossEmployee.isEmpty()) {
            bossEmployeeListResponse.setStatus(204);
            bossEmployeeListResponse.setMessage("No se encontró ningún empleado");
        } else {
            bossEmployeeListResponse.setStatus(200);
            bossEmployeeListResponse.setMessage("Se listan los empleados");
        }
        bossEmployeeListResponse.setBoosEmployees(listBossEmployee);
        return bossEmployeeListResponse;
    }

    @Override
    public BossRegisterProductResponse bossRegisterProduct(BossRegisterProductRequest bossRegisterProductRequest) {
        LogUtil.info("bossRegister() -> bossRegisterProductRequest: " + bossRegisterProductRequest);
        List<ProductTb> productExist = productRepository.findAll();
        if (!productExist.isEmpty()) {
            for (ProductTb product : productExist) {
                if (product.getCode().equalsIgnoreCase(bossRegisterProductRequest.getCode())) {
                    return new BossRegisterProductResponse(400, "Existe un producto con este código");
                } else if (product.getName().equalsIgnoreCase(bossRegisterProductRequest.getName())) {
                    return new BossRegisterProductResponse(400, "Existe un producto con este nombre");
                }
            }
        }

        ProductTb newProduct = new ProductTb();
        newProduct.setCode(bossRegisterProductRequest.getCode());
        newProduct.setName(bossRegisterProductRequest.getName());
        newProduct.setPrice(bossRegisterProductRequest.getPrice());
        newProduct.setCreateTime(new Date());
        newProduct.setUpdateTime(newProduct.getCreateTime());

        productRepository.save(newProduct);

        return new BossRegisterProductResponse(200, "Se registró el producto existosamente");
    }

    @Override
    public BossProductListResponse listBossProduct() {

        BossProductListResponse bossProductListResponse = new BossProductListResponse();

        List<BossProductDto> listProduct = bossDao.listResultBossProduct();
        if (listProduct.isEmpty()) {
            bossProductListResponse.setStatus(204);
            bossProductListResponse.setMessage("No existe ningún producto");
        } else {
            bossProductListResponse.setStatus(200);
            bossProductListResponse.setMessage("Se listan los productos");
        }
        bossProductListResponse.setBossProducts(listProduct);
        return bossProductListResponse;
    }

    @Override
    public BossOrderListResponse listBossOrder() {
        BossOrderListResponse bossOrderListResponse = new BossOrderListResponse();
        List<BossOrderDto> listBossOrder = bossDao.listResultBossOrder();
        if (listBossOrder.isEmpty()) {
            bossOrderListResponse.setStatus(204);
            bossOrderListResponse.setMessage("No existen pedidos registrados");
        } else {
            bossOrderListResponse.setStatus(200);
            bossOrderListResponse.setMessage("Se listan los pedidos registrados");
        }
        bossOrderListResponse.setBossOrders(listBossOrder);
        return bossOrderListResponse;
    }

    @Override
    public BossOrderProductListResponse listBossOrderProduct(Long idRecordOrder) {
        BossOrderProductListResponse bossOrderProductListResponse = new BossOrderProductListResponse();
        List<BossOrderProductDto> listBossOrderProduct = bossDao.listResultBossOrderProduct(idRecordOrder);
        LogUtil.info("listBossOrderProduct: " + listBossOrderProduct);
        if (listBossOrderProduct.isEmpty()) {
            bossOrderProductListResponse.setStatus(400);
            bossOrderProductListResponse.setMessage("No existe el pedido con el id " + idRecordOrder);
        } else {
            bossOrderProductListResponse.setStatus(200);
            bossOrderProductListResponse.setMessage("Se lista los productos del pedido");
        }
        bossOrderProductListResponse.setBossOrderProducts(listBossOrderProduct);
        return bossOrderProductListResponse;
    }

    @Override
    public BossAttendanceListResponse listBossHistoryAttendance() {
        BossAttendanceListResponse bossAttendanceListResponse = new BossAttendanceListResponse();
        List<HistoryAttendanceTb> listHistoryAttendance = historyAttendanceRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        if (listHistoryAttendance.isEmpty()) {
            bossAttendanceListResponse.setStatus(204);
            bossAttendanceListResponse.setMessage("No hay ningún registro de asistencia");
        } else {
            bossAttendanceListResponse.setStatus(200);
            bossAttendanceListResponse.setMessage("Se listan los registros de asistencia de los empleados");
        }
        bossAttendanceListResponse.setBossHistoryAttendances(listHistoryAttendance);
        return bossAttendanceListResponse;
    }

    @Override
    public BossAttendanceEmployeeListResponse listBossEmployeeHistoryAttendance(Long idAccount) {
        BossAttendanceEmployeeListResponse bossAttendanceEmployeeListResponse = new BossAttendanceEmployeeListResponse();
        List<HistoryAttendanceTb> listEmployeeHistoryAttendance = historyAttendanceRepository.findAllByIdAccount(idAccount, Sort.by("id").descending());
        if (listEmployeeHistoryAttendance.isEmpty()) {
            bossAttendanceEmployeeListResponse.setStatus(204);
            bossAttendanceEmployeeListResponse.setMessage("El empleado no tiene ninguna asistencia registrada");
        } else {
            bossAttendanceEmployeeListResponse.setStatus(200);
            bossAttendanceEmployeeListResponse.setMessage("Se lista el hisotorico de asistencias del empleado");
        }
        bossAttendanceEmployeeListResponse.setBossEmployeeHistoryAttendances(listEmployeeHistoryAttendance);
        return bossAttendanceEmployeeListResponse;
    }

    @Override
    public BossEditEmployeeResponse bossEditEmployee(BossEditEmployeeRequest bossEditEmployeeRequest) {
        Optional<PersonTb> personExist = personRepository.findById(bossEditEmployeeRequest.getId());
        if (personExist.isEmpty()) {
            return new BossEditEmployeeResponse(400, "No existe la persona");
        } else {
            List<PersonTb> listPerson = personRepository.findAll();
            listPerson.remove(personExist.get());
            BaseResponse baseResponse = getResponse(listPerson, bossEditEmployeeRequest.getDni(),
                    bossEditEmployeeRequest.getEmail(),
                    bossEditEmployeeRequest.getCellphone(),
                    bossEditEmployeeRequest.getName(),
                    bossEditEmployeeRequest.getLastname(),
                    bossEditEmployeeRequest.getMotherLastname());

            if (baseResponse.getStatus().equals(400)) {
                return new BossEditEmployeeResponse(baseResponse.getStatus(), baseResponse.getMessage());
            }

            PersonTb editPerson = personExist.get();
            editPerson.setName(StringUtils.trimToEmpty(bossEditEmployeeRequest.getName().toUpperCase()));
            editPerson.setLastname(StringUtils.trimToEmpty(bossEditEmployeeRequest.getLastname().toUpperCase()));
            editPerson.setMotherLastname(StringUtils.trimToEmpty(bossEditEmployeeRequest.getMotherLastname().toUpperCase()));
            editPerson.setDni(StringUtils.trimToEmpty(bossEditEmployeeRequest.getDni()));
            editPerson.setEmail(StringUtils.trimToEmpty(bossEditEmployeeRequest.getEmail()));
            editPerson.setCellphone(StringUtils.trimToEmpty(bossEditEmployeeRequest.getCellphone()));
            editPerson.setUpdateTime(new Date());
            personRepository.save(editPerson);

            Optional<AccountTb> editAccount = accountRepository.findById(bossEditEmployeeRequest.getIdAccount());
            if (editAccount.isEmpty()){
                
            }

            return new BossEditEmployeeResponse(200, "Se editó la información de la persona");
        }
    }

    @Override
    public BossEditAccountEmployeeResponse bossEditAccountEmployee(BossEditAccountEmployeeRequest bossEditAccountEmployeeRequest) {
        BossEditAccountEmployeeResponse bossEditAccountEmployeeResponse = new BossEditAccountEmployeeResponse();
        Optional<AccountTb> accountExist = accountRepository.findByIdAndStatusNot(bossEditAccountEmployeeRequest.getId(),0);
        if (accountExist.isEmpty()) {
            return new BossEditAccountEmployeeResponse(400, "No existe la cuenta");
        }
        Optional<PersonTb> personExist = personRepository.findByIdAccount(accountExist.get().getId());
        if (personExist.isEmpty()) {
            return new BossEditAccountEmployeeResponse(400, "No existe la persona de la cuenta");
        } else {
//            List<AccountTb> listAccount = accountRepository.findAll();
//            listAccount.remove(accountExist.get());
//            for (AccountTb account : listAccount) {
//                if (account.getUsername().equals(bossEditAccountEmployeeRequest.getUsername())) {
//                    return new BossEditAccountEmployeeResponse(400,"Ya existe una cuenta con este username. Intentelo de nuevo" );
//                }
//            }
            AccountTb account = accountExist.get();
            account.setPassword(bossEditAccountEmployeeRequest.getPassword());
            account.setUpdateTime(new Date());

            accountRepository.save(account);
            return new BossEditAccountEmployeeResponse(200,"Se editó la cuenta correctamente");
        }
    }

    private BaseResponse getResponse(List<PersonTb> listPerson, String dni, String email, String cellphone, String name, String lastname, String motherLastname) {
//        List<PersonTb> listPerson = personRepository.findAll();
        for (PersonTb person : listPerson) {
            if (!StringUtils.trimToEmpty(dni).isEmpty() && dni.equalsIgnoreCase(person.getDni())) {
                return new BaseResponse(400, "El número de Dni ingresado ya se encuentra en uso");
            }

            if (!StringUtils.trimToEmpty(email).isEmpty() && email.equalsIgnoreCase(person.getEmail())) {
                return new BaseResponse(400, "El email ingresado ya se encuentra en uso");
            }

            if (!StringUtils.trimToEmpty(cellphone).isEmpty() && cellphone.equalsIgnoreCase(person.getCellphone())) {
                return new BaseResponse(400, "El numero celular ya se ha registrado");
            }

            if (person.getName().equalsIgnoreCase(name) &&
                    person.getLastname().equalsIgnoreCase(lastname) &&
                    person.getMotherLastname().equalsIgnoreCase(motherLastname)) {
                return new BaseResponse(400, "Ya existe una persona con el mismo nombre y apellidos");
            }
        }

        return new BaseResponse(200, "Ok");
    }

    private PersonTb generatePerson(String name, String lastname, String motherLastname, String dni, String email, String cellphone) {

        PersonTb person = new PersonTb();
        person.setName(StringUtils.trimToEmpty(name.toUpperCase()));
        person.setLastname(StringUtils.trimToEmpty(lastname.toUpperCase()));
        person.setMotherLastname(StringUtils.trimToEmpty(motherLastname.toUpperCase()));
        person.setDni(StringUtils.trimToEmpty(dni));
        person.setEmail(StringUtils.trimToEmpty(email));
        person.setCellphone(StringUtils.trimToEmpty(cellphone));
        person.setCreateTime(new Date());
        person.setUpdateTime(person.getCreateTime());

        return person;
    }

    public AccountTb generateAccount(String name, String email, Integer idRole) {

        AccountTb newAccount = new AccountTb();
        String code = new CodeFactory().generateCodeAccount(name);
        newAccount.setCode(code);
        newAccount.setUsername(email);
        newAccount.setPassword(code);
        newAccount.setIdRole(idRole);
        newAccount.setEnable(false);
        newAccount.setStatus(1);
        newAccount.setCreateTime(new Date());
        newAccount.setUpdateTime(newAccount.getCreateTime());

        return newAccount;
    }

}
