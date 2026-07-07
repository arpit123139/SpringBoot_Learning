package com.coddingshuttle.arpit.SpringBoot.services;

import com.coddingshuttle.arpit.SpringBoot.entities.Employee;
import com.coddingshuttle.arpit.SpringBoot.entities.SalaryAccount;

public interface SalaryAccountService {
    void createAccount(Employee employee);

    SalaryAccount incrementBalance(Long accountId);
}
