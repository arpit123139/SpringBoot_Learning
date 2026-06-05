package com.coddingshuttle.arpit.SpringBoot.entities;

import com.coddingshuttle.arpit.SpringBoot.entities.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@ToString
@Getter
@Setter
@Table(name = "Patient")
public class PatientEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDate birthDate;

    private String email;

    private String gender;

    @Enumerated(value = EnumType.STRING)
    private BloodGroupType bloodGroup;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToOne(cascade = {CascadeType.MERGE,CascadeType.PERSIST} , orphanRemoval = true,fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_insurance", unique = true)
    private InsuranceEntity insurance; // owning side

    @OneToMany(mappedBy = "patient" , cascade = {CascadeType.REMOVE} ,fetch = FetchType.EAGER) // inverse side
    private Set<AppointmentEntity> appointments = new HashSet<>();

}