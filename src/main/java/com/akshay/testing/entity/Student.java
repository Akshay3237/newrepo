package com.akshay.testing.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;

import java.util.UUID;

@Data
@Entity
public class Student {

    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID studentId;

    private String name;
}
