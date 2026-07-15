package com.college.voting.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Student {
    @Id
    private int id;
    private String name;
    private String registerNo;
    private String email;
    private String password;
    private String department;
    private String year;
    private boolean voted;
}