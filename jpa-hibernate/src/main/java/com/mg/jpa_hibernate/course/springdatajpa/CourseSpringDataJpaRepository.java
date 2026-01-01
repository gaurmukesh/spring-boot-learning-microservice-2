package com.mg.jpa_hibernate.course.springdatajpa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mg.jpa_hibernate.course.CourseJpa;

public interface CourseSpringDataJpaRepository extends JpaRepository<CourseJpa, Long> {
	List<CourseJpa> findByAuthor(String author);
	List<CourseJpa> findByName(String name);
}

