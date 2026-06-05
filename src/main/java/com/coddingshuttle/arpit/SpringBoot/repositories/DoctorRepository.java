package com.coddingshuttle.arpit.SpringBoot.repositories;

import com.coddingshuttle.arpit.SpringBoot.entities.DoctorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<DoctorEntity,Long> {
}
