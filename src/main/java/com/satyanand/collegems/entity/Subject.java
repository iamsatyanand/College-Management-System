package com.satyanand.collegems.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "subjects")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title; // e.g., Mathematics, Physics, etc.

    @ManyToOne(fetch = FetchType.LAZY)
    private Professor professor;

    @ManyToMany(mappedBy = "subjects")
    private List<Student> students;


}
