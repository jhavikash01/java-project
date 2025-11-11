package com.example.demo;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Student {

    @Id
    private Long id; // UID manually entered

    private String name;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Result> results;

    public Student() {}

    public Student(Long id, String name, List<Result> results) {
        this.id = id;
        this.name = name;
        this.results = results;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Result> getResults() {
        return results;
    }

    public void setResults(List<Result> results) {
        this.results = results;
    }
}
