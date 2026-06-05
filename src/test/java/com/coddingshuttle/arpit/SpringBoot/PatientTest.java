package com.coddingshuttle.arpit.SpringBoot;

import com.coddingshuttle.arpit.SpringBoot.entities.PatientEntity;
import com.coddingshuttle.arpit.SpringBoot.repositories.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;


        @Test
        public void testPatient() {
            List<PatientEntity> patientList = patientRepository.findAll();

            for(PatientEntity p: patientList) {
                System.out.println(p);
            }
        }

}
