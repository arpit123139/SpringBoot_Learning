package com.coddingshuttle.arpit.SpringBoot;

import com.coddingshuttle.arpit.SpringBoot.entities.AppointmentEntity;
import com.coddingshuttle.arpit.SpringBoot.entities.InsuranceEntity;
import com.coddingshuttle.arpit.SpringBoot.service.AppointmentService;
import com.coddingshuttle.arpit.SpringBoot.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class AppointmentTest {

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void createANewAppointment(){
        AppointmentEntity appointment = AppointmentEntity.builder()
                .reason("Viral Infection")
                .appointmentTime(LocalDateTime.of(2025,11,1,14,0,10))
                .build();

        AppointmentEntity updatedAppointment=appointmentService.createANewAppointment(appointment,1l,2l);
    }
}
