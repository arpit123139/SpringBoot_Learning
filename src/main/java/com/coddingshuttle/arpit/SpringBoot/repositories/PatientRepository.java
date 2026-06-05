package com.coddingshuttle.arpit.SpringBoot.repositories;

import com.coddingshuttle.arpit.SpringBoot.entities.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity,Long> {

    @Query("select p from PatientEntity p LEFT JOIN FETCH p.appointments")
    List<PatientEntity> getAllPatientsWithAppointments();
}
