package com.kashcoder.hospitalManagement.entities;


import com.kashcoder.hospitalManagement.entities.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.ToString;

import java.time.LocalDateTime;


@Entity
@ToString
@Table(
        name = "patient",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_patient_first_last",
                        columnNames = {"first_name", "last_name"}
                )
        }
)
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "gender", nullable = false)
    private String gender;

    @Enumerated(EnumType.STRING)
    @Column(name = "blood_group")
    private BloodGroupType bloodGroup;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}



