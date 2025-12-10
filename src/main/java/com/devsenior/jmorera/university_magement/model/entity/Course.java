package com.devsenior.jmorera.university_magement.model.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "asignaturas")
public class Course {

    @Id
    @Column(name = "Codigo")
    private String code;

    @Column(name = "nombre", nullable = false, length = 100)
    private String name;

    @Column(name = "creditos", nullable = false)
    private Integer credits;

    @ManyToMany(mappedBy = "courses")
    private List<Teacher> teacher;

    @ManyToMany(mappedBy = "courses")
    private List<Students> strudents;

    // Set and Get

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public List<Teacher> getTeacher() {
        return teacher;
    }

    public void setTeacher(List<Teacher> teacher) {
        this.teacher = teacher;
    }

    public List<Students> getStrudents() {
        return strudents;
    }

    public void setStrudents(List<Students> strudents) {
        this.strudents = strudents;
    }

}
