package com.kashcoder.hospitalManagement.entities;


import jakarta.persistence.*;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@ToString
@Table(
        name = "patient",
        uniqueConstraints = {
                @UniqueConstraint(name="unique_patient_firstname_lastname", columnNames = {"firstName", "lastName" })
        }
)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String firstName;
    @Column(nullable = false, unique = true)
    private String lastName;
    //to exclude something from to string we can add annotation @ToString.Exclude
    @ToString.Exclude
    @Column(nullable = false, unique = true)
    private String gender;
    private String bloodGroup;
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
