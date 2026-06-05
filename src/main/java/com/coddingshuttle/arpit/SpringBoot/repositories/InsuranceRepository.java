package com.coddingshuttle.arpit.SpringBoot.repositories;

import com.coddingshuttle.arpit.SpringBoot.entities.InsuranceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.*;
@Repository
public interface InsuranceRepository extends JpaRepository<InsuranceEntity,Long> {
}
