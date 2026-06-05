package com.coddingshuttle.arpit.SpringBoot.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Table(name = "Appointment")
public class AppointmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(length = 500)
    private String reason;

    @ManyToOne(cascade = {CascadeType.ALL}) // owning side
    @JoinColumn(nullable = false)
    private PatientEntity patient;

    @ManyToOne(cascade = {CascadeType.ALL} ,fetch = FetchType.LAZY)   //Many Appointment to One Doctor
    @JoinColumn(nullable = false)
    private DoctorEntity doctor;
}