package com.devsenior.jmorera.university_magement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.jmorera.university_magement.model.entity.Course;

public interface CourseRepository extends JpaRepository<Course, String> {

}
