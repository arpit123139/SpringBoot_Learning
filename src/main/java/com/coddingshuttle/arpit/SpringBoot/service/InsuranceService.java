package com.coddingshuttle.arpit.SpringBoot.service;

import com.coddingshuttle.arpit.SpringBoot.entities.InsuranceEntity;
import com.coddingshuttle.arpit.SpringBoot.entities.PatientEntity;
import com.coddingshuttle.arpit.SpringBoot.repositories.InsuranceRepository;
import com.coddingshuttle.arpit.SpringBoot.repositories.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional  // Here the transaction is very necesary because we have to preserve the persistence context so when we commit the transaction it sees
    // that the patient entity object has been dirtied so we need to update in the databse following which it also adds a insurance under Insurance table
    public InsuranceEntity assignInsuranceToPateint(InsuranceEntity insurance , Long patientId)
    {
        PatientEntity patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);  //this line take care of releation as patient owns the releation

        insurance.setPatient(patient); //optional

        return insurance;

    }

    @Transactional
    public InsuranceEntity updateInsuranceoFPateint(InsuranceEntity insurance , Long patientId)
    {
        PatientEntity patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(insurance);

        insurance.setPatient(patient); //optional

        return insurance;

    }

    @Transactional
    public void removeInsuranceoFPateint(Long patientId)
    {
        PatientEntity patient = patientRepository.findById(patientId).orElseThrow();
        patient.setInsurance(null);
    }
}
