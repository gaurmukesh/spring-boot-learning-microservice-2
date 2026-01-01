package com.mg.jpa_hibernate.course.jpa;

import org.springframework.stereotype.Repository;

import com.mg.jpa_hibernate.course.CourseJpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public class CourseJpaRepository {
	@PersistenceContext
	private EntityManager entityManager;

	public void insert(CourseJpa courseJpa) {
		entityManager.merge(courseJpa);
	}

	public CourseJpa findById(long id) {
		return entityManager.find(CourseJpa.class, id);
	}

	public void deleteById(long id) {
		CourseJpa courseJpa = entityManager.find(CourseJpa.class, id);
		entityManager.remove(courseJpa);

	}
}
