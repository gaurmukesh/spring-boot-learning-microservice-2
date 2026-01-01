package com.mg.jpa_hibernate.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.mg.jpa_hibernate.course.CourseJpa;
import com.mg.jpa_hibernate.course.jpa.CourseJpaRepository;
import com.mg.jpa_hibernate.course.springdatajpa.CourseSpringDataJpaRepository;

@Component
public class CourseCommandLineRunner implements CommandLineRunner {
	
	//@Autowired //For jdbc SpringJDBC
	//private CourseJdbcRepository courseJdbcRepository;
	
	// For JPA
	/* @Autowired
	private CourseJpaRepository courseJpaRepository; */
	
	@Autowired
	CourseSpringDataJpaRepository courseSpringDataJpaRepository;

	@Override
	public void run(String... args) throws Exception {
		//Have used below for JDBC, SpringJDBC and JPA
		/* courseJpaRepository.insert(new CourseJpa(1, "Learn AWS JPARepository", "MG Academy"));
		courseJpaRepository.insert(new CourseJpa(2, "Learn Spring JPARepository", "MG Academy"));
		courseJpaRepository.insert(new CourseJpa(3, "Learn SpringBoot JPARepository", "MG Academy"));
		courseJpaRepository.insert(new CourseJpa(2, "Learn SpringBoot JPARepositoryUpdated", "MG Academy"));
		
		courseJpaRepository.deleteById(1);
		
		System.out.println(courseJpaRepository.findById(2));
		System.out.println(courseJpaRepository.findById(3));*/
		
		// Now below code for SpringDataJPA
		courseSpringDataJpaRepository.save(new CourseJpa(1, "Learn AWS JPARepository", "MG Academy"));
		courseSpringDataJpaRepository.save(new CourseJpa(2, "Learn AWS JPARepository", "MG Academy"));
		courseSpringDataJpaRepository.save(new CourseJpa(3, "Learn SpringBoot JPARepository", "MG Academy"));
		courseSpringDataJpaRepository.save(new CourseJpa(2, "Learn SpringBoot JPARepositoryUpdated", "MG Academy"));
		
		courseSpringDataJpaRepository.deleteById(1l);
		
		System.out.println(courseSpringDataJpaRepository.findById(2l));
		System.out.println(courseSpringDataJpaRepository.findById(3l));
		System.out.println(courseSpringDataJpaRepository.count());
		System.out.println(courseSpringDataJpaRepository.findByAuthor("MG Academy"));
		System.out.println(courseSpringDataJpaRepository.findByName("Learn SpringBoot JPARepository"));
	}

}
