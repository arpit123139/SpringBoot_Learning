package com.coddingshuttle.arpit.SpringBoot.service;

import com.coddingshuttle.arpit.SpringBoot.entities.AppointmentEntity;
import com.coddingshuttle.arpit.SpringBoot.entities.DoctorEntity;
import com.coddingshuttle.arpit.SpringBoot.entities.PatientEntity;
import com.coddingshuttle.arpit.SpringBoot.repositories.AppointmentRepository;
import com.coddingshuttle.arpit.SpringBoot.repositories.DoctorRepository;
import com.coddingshuttle.arpit.SpringBoot.repositories.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public AppointmentEntity createANewAppointment(AppointmentEntity appointment,Long pateint_id,Long doctor_id){
        PatientEntity patient=patientRepository.findById(pateint_id).orElseThrow();
        DoctorEntity doctor=doctorRepository.findById(doctor_id).orElseThrow();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointmentRepository.save(appointment);

        //optional
        patient.getAppointments().add(appointment);
        doctor.getAppointments().add(appointment);
        return appointment;
    }
}
