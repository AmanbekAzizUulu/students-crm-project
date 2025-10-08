package com.dandaev.edu.service.impl;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dandaev.edu.models.Student;
import com.dandaev.edu.repository.dao.StudentDAO;
import com.dandaev.edu.service.StudentService;

import lombok.RequiredArgsConstructor;

@Service
@Primary
@RequiredArgsConstructor
@Transactional
public class DefaultStudentService implements StudentService {

	private final StudentDAO studentDao;

	@Override
	public Student createStudent(Student student) {
		// Бизнес-логика: проверка email
		if (studentDao.existsByEmail(student.getEmail())) {
			throw new IllegalArgumentException("Email already exists: " + student.getEmail());
		}

		// Бизнес-логика: расчет возраста
		if (student.getAge() == 0 && student.getDateOfBirth() != null) {
			student = Student.builder()
					.id(student.getId())
					.firstName(student.getFirstName())
					.lastName(student.getLastName())
					.email(student.getEmail())
					.dateOfBirth(student.getDateOfBirth())
					.age(calculateAge(student.getDateOfBirth()))
					.build();
		}

		return studentDao.save(student);
	}

	@Override
	public Student updateStudent(Student student) {
		// Бизнес-логика: проверка существования
		if (!studentDao.existsById(student.getId())) {
			throw new IllegalArgumentException("Student not found with id: " + student.getId());
		}

		// Бизнес-логика: проверка email на уникальность
		studentDao.findByEmail(student.getEmail())
				.ifPresent(existing -> {
					if (!existing.getId().equals(student.getId())) {
						throw new IllegalArgumentException("Email already used by another student");
					}
				});

		return studentDao.save(student);
	}

	@Override
	@Transactional(readOnly = true)
	public Student getStudentById(Long id) {
		return studentDao.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
	}

	@Override
	@Transactional(readOnly = true)
	public Student getStudentByEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty");
		}

		return studentDao.findByEmail(email.trim())
				.orElseThrow(() -> new IllegalArgumentException("Student not found with email: " + email));
	}

	@Override
	@Transactional(readOnly = true)
	public List<Student> getAllStudents() {
		return studentDao.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public List<Student> findByFirstName(String firstName) {
		if (firstName == null || firstName.trim().isEmpty()) {
			return List.of();
		}
		return studentDao.findByFirstName(firstName.trim());
	}

	@Override
	@Transactional(readOnly = true)
	public List<Student> findByLastName(String lastName) {
		if (lastName == null || lastName.trim().isEmpty()) {
			return List.of();
		}
		return studentDao.findByLastName(lastName.trim());
	}

	@Override
	@Transactional(readOnly = true)
	public List<Student> findByAge(int age) {
		return studentDao.findByAge(age);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Student> findByAgeBetween(int minAge, int maxAge) {
		if (minAge > maxAge) {
			throw new IllegalArgumentException("Min age cannot be greater than max age");
		}
		return studentDao.findByAgeBetween(minAge, maxAge);
	}

	@Override
	public void deleteStudent(Long id) {
		if (!studentDao.existsById(id)) {
			throw new IllegalArgumentException("Student not found with id: " + id);
		}
		studentDao.deleteById(id);
	}

	@Override
	public void deleteAll() {
		studentDao.deleteAll();
	}

	@Override
	@Transactional(readOnly = true)
	public boolean existsByEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			return false;
		}
		return studentDao.existsByEmail(email.trim());
	}

	@Override
	@Transactional(readOnly = true)
	public long count() {
		return studentDao.count();
	}

	private int calculateAge(LocalDate dateOfBirth) {
		return Period.between(dateOfBirth, LocalDate.now()).getYears();
	}
}
