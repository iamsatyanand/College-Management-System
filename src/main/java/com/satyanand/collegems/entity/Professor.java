package com.satyanand.collegems.entity;

import jakarta.persistence.*;
import lombok.Generated;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "professors")
public class Professor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String title; // e.g., Dr., Prof., etc.

    @OneToMany(mappedBy = "professor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Subject> subject = new ArrayList<>();

    @ManyToMany(mappedBy = "professors")
    private List<Student> students = new ArrayList<>();

}
