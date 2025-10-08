package com.dandaev.edu.repository.dao;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import com.dandaev.edu.models.Student;

/**
 * JDBC реализация StudentDao для работы с реальной БД
 */
@Primary
@Repository("jdbcStudentDao")
public class JDBCStudentDAO implements StudentDAO {

	private final JdbcTemplate jdbcTemplate;

	public JDBCStudentDAO(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	private final RowMapper<Student> studentRowMapper = (ResultSet rs, int rowNum) -> Student.builder()
			.id(rs.getLong("id"))
			.firstName(rs.getString("first_name"))
			.lastName(rs.getString("last_name"))
			.email(rs.getString("email"))
			.dateOfBirth(rs.getDate("date_of_birth") != null ? rs.getDate("date_of_birth").toLocalDate() : null)
			.age(rs.getInt("age"))
			.build();

	@Override
	public Student save(Student student) {
		if (student.getId() == null) {
			return insert(student);
		} else {
			return update(student);
		}
	}

	private Student insert(Student student) {
		String sql = "INSERT INTO students (first_name, last_name, email, date_of_birth, age) VALUES (?, ?, ?, ?, ?)";

		KeyHolder keyHolder = new GeneratedKeyHolder();

		jdbcTemplate.update(connection -> {
			PreparedStatement ps = connection.prepareStatement(sql, new String[] { "id" });
			ps.setString(1, student.getFirstName());
			ps.setString(2, student.getLastName());
			ps.setString(3, student.getEmail());
			ps.setDate(4, student.getDateOfBirth() != null ? Date.valueOf(student.getDateOfBirth()) : null);
			ps.setInt(5, student.getAge());
			return ps;
		}, keyHolder);

		// ✅ Безопасно - нет NullPointerException
		Long generatedId = Optional.ofNullable(keyHolder.getKey())
				.map(Number::longValue)
				.orElseThrow(() -> new IllegalStateException("Failed to generate student ID"));

		return Student.builder()
				.id(generatedId)
				.firstName(student.getFirstName())
				.lastName(student.getLastName())
				.email(student.getEmail())
				.dateOfBirth(student.getDateOfBirth())
				.age(student.getAge())
				.build();
	}

	@Override
	public Student update(Student student) {
		String sql = "UPDATE students SET first_name = ?, last_name = ?, email = ?, date_of_birth = ?, age = ? WHERE id = ?";

		if (student.getId() == null) {
			throw new IllegalArgumentException("Student ID cannot be null for update");
		}

		int updated = jdbcTemplate.update(sql,
				student.getFirstName(),
				student.getLastName(),
				student.getEmail(),
				student.getDateOfBirth() != null ? Date.valueOf(student.getDateOfBirth()) : null,
				student.getAge(),
				student.getId());

		if (updated == 0) {
			throw new IllegalArgumentException("Student with id " + student.getId() + " not found");
		}

		return student;
	}

	// Остальные методы остаются без изменений...
	@Override
	public Optional<Student> findById(Long id) {
		if (id == null) {
			return Optional.empty();
		}

		String sql = "SELECT * FROM students WHERE id = ?";
		try {
			Student student = jdbcTemplate.queryForObject(sql, studentRowMapper, id);
			return Optional.ofNullable(student);
		} catch (Exception e) {
			return Optional.empty();
		}
	}

	@Override
	public List<Student> findAll() {
		String sql = "SELECT * FROM students ORDER BY id";
		return jdbcTemplate.query(sql, studentRowMapper);
	}

	@Override
	public List<Student> findByFirstName(String firstName) {
		if (firstName == null) {
			return List.of();
		}

		String sql = "SELECT * FROM students WHERE first_name = ? ORDER BY id";
		return jdbcTemplate.query(sql, studentRowMapper, firstName);
	}

	@Override
	public List<Student> findByLastName(String lastName) {
		if (lastName == null) {
			return List.of();
		}

		String sql = "SELECT * FROM students WHERE last_name = ? ORDER BY id";
		return jdbcTemplate.query(sql, studentRowMapper, lastName);
	}

	@Override
	public Optional<Student> findByEmail(String email) {
		if (email == null) {
			return Optional.empty();
		}

		String sql = "SELECT * FROM students WHERE email = ?";
		try {
			Student student = jdbcTemplate.queryForObject(sql, studentRowMapper, email);
			return Optional.ofNullable(student);
		} catch (Exception e) {
			return Optional.empty();
		}
	}

	@Override
	public List<Student> findByAge(int age) {
		String sql = "SELECT * FROM students WHERE age = ? ORDER BY id";
		return jdbcTemplate.query(sql, studentRowMapper, age);
	}

	@Override
	public List<Student> findByAgeBetween(int minAge, int maxAge) {
		String sql = "SELECT * FROM students WHERE age BETWEEN ? AND ? ORDER BY age, id";
		return jdbcTemplate.query(sql, studentRowMapper, minAge, maxAge);
	}

	@Override
	public List<Student> findByDateOfBirth(LocalDate dateOfBirth) {
		if (dateOfBirth == null) {
			return List.of();
		}

		String sql = "SELECT * FROM students WHERE date_of_birth = ? ORDER BY id";
		return jdbcTemplate.query(sql, studentRowMapper, Date.valueOf(dateOfBirth));
	}

	@Override
	public List<Student> findByDateOfBirthBetween(LocalDate startDate, LocalDate endDate) {
		if (startDate == null || endDate == null) {
			return List.of();
		}

		String sql = "SELECT * FROM students WHERE date_of_birth BETWEEN ? AND ? ORDER BY date_of_birth, id";
		return jdbcTemplate.query(sql, studentRowMapper, Date.valueOf(startDate), Date.valueOf(endDate));
	}

	@Override
	public List<Student> findByFirstNameAndLastName(String firstName, String lastName) {
		if (firstName == null || lastName == null) {
			return List.of();
		}

		String sql = "SELECT * FROM students WHERE first_name = ? AND last_name = ? ORDER BY id";
		return jdbcTemplate.query(sql, studentRowMapper, firstName, lastName);
	}

	@Override
	public boolean deleteById(Long id) {
		if (id == null) {
			return false;
		}

		String sql = "DELETE FROM students WHERE id = ?";
		int deleted = jdbcTemplate.update(sql, id);
		return deleted > 0;
	}

	@Override
	public void deleteAll() {
		String sql = "DELETE FROM students";
		jdbcTemplate.update(sql);
	}

	@Override
	public boolean existsById(Long id) {
		if (id == null) {
			return false;
		}

		String sql = "SELECT COUNT(*) FROM students WHERE id = ?";
		Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
		return count != null && count > 0;
	}

	@Override
	public boolean existsByEmail(String email) {
		if (email == null) {
			return false;
		}

		String sql = "SELECT COUNT(*) FROM students WHERE email = ?";
		Integer count = jdbcTemplate.queryForObject(sql, Integer.class, email);
		return count != null && count > 0;
	}

	@Override
	public long count() {
		String sql = "SELECT COUNT(*) FROM students";
		Long result = jdbcTemplate.queryForObject(sql, Long.class);
		return result != null ? result : 0L;
	}
}
