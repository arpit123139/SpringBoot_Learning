package com.coddingshuttle.arpit.SpringBoot;

import com.coddingshuttle.arpit.SpringBoot.entities.InsuranceEntity;
import com.coddingshuttle.arpit.SpringBoot.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;

    @Test
    public void testAssignInsuranceToPatient(){
        InsuranceEntity insurance = InsuranceEntity.builder()
                .provider("HDFC Ergo")
                .policyNumber("HDFC_23G")
                .validUntil(LocalDate.of(2030,1,1))
                .build();

       InsuranceEntity updateInsurance= insuranceService.assignInsuranceToPateint(insurance,1l);

       insuranceService.removeInsuranceoFPateint(1l);
    }
}
