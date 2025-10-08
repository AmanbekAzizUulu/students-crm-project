package com.dandaev.edu.repository;

import com.dandaev.edu.models.Student;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {
	Student save(Student student);

	Student update(Student student);

	Optional<Student> findById(Long id);

	List<Student> findAll();

	List<Student> findByFirstName(String firstName);

	List<Student> findByLastName(String lastName);

	Optional<Student> findByEmail(String email);

	List<Student> findByAge(int age);

	List<Student> findByDateOfBirthBetween(LocalDate fromDate, LocalDate toDate);

	boolean deleteById(Long id);

	boolean existsById(Long id);

	boolean existsByEmail(String email);

	long count();

	void deleteAll();
}
