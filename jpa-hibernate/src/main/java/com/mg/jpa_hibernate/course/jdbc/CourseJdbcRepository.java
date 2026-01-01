package com.mg.jpa_hibernate.course.jdbc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mg.jpa_hibernate.course.CourseJpa;

@Repository
public class CourseJdbcRepository {
	@Autowired
	private JdbcTemplate springJdbcTemplate;
	private static String INSERT_QUERY = """

							insert into course(id,name,author)
			values(?,?,?);

						""";

	private static String DELETE_QUERY = """

				delete from course where id =?

			""";
	
	private static String SELECT_QUERY = """

			select * from course where id =?

		""";

	public void insert(CourseJpa courseJpa) {
		springJdbcTemplate.update(INSERT_QUERY, courseJpa.getId(), courseJpa.getName(), courseJpa.getAuthor());
	}

	public void deleteById(long id) {
		springJdbcTemplate.update(DELETE_QUERY, id);
	}
	
	public CourseJpa findById(long id) {
		return springJdbcTemplate.queryForObject(SELECT_QUERY, new BeanPropertyRowMapper<>(CourseJpa.class), id);
	}
}
