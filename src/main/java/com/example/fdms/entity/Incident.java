package com.example.fdms.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // Fire, Rescue, etc.
    private String location;
    private String severity;
    private LocalDateTime incidentTime;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee assignedEmployee;
}