package com.dandaev.edu.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.dandaev.edu.models.Student;
import com.dandaev.edu.service.StudentService;

@Service("inMemoryStudentService")
public class InMemoryStudentService implements StudentService {

	private final ConcurrentHashMap<Long, Student> students = new ConcurrentHashMap<>();
	private final AtomicLong idGenerator = new AtomicLong(1);

	@Override
	public Student createStudent(Student student) {
		Long id = idGenerator.getAndIncrement();
		Student newStudent = Student.builder()
				.id(id)
				.firstName(student.getFirstName())
				.lastName(student.getLastName())
				.email(student.getEmail())
				.dateOfBirth(student.getDateOfBirth())
				.age(student.getAge())
				.build();
		students.put(id, newStudent);
		return newStudent;
	}

	@Override
	public Student updateStudent(Student student) {
		if (!students.containsKey(student.getId())) {
			throw new IllegalArgumentException("Student not found");
		}
		students.put(student.getId(), student);
		return student;
	}

	@Override
	public Student getStudentById(Long id) {
		Student student = students.get(id);
		if (student == null) {
			throw new IllegalArgumentException("Student not found with id: " + id);
		}
		return student;
	}

	@Override
	public List<Student> getAllStudents() {
		return new ArrayList<>(students.values());
	}

	@Override
	public Student getStudentByEmail(String email) {
		if (email == null) {
			throw new IllegalArgumentException("Email cannot be null");
		}

		String trimmedEmail = email.trim();
		if (trimmedEmail.isEmpty()) {
			throw new IllegalArgumentException("Email cannot be empty");
		}

		return students.values().stream()
				.filter(student -> student.getEmail() != null)
				.filter(student -> student.getEmail().trim().equalsIgnoreCase(trimmedEmail))
				.findFirst()
				.orElseThrow(() -> new IllegalArgumentException(
						String.format("Student with email '%s' not found", email)));
	}

	@Override
	public List<Student> findByFirstName(String firstName) {
		if (firstName == null || firstName.trim().isEmpty()) {
			return List.of();
		}

		String searchName = firstName.trim().toLowerCase();
		return students.values().stream()
				.filter(student -> student.getFirstName() != null)
				.filter(student -> student.getFirstName().toLowerCase().contains(searchName))
				.toList();
	}

	@Override
	public List<Student> findByLastName(String lastName) {
		if (lastName == null || lastName.trim().isEmpty()) {
			return List.of();
		}

		String searchName = lastName.trim().toLowerCase();
		return students.values().stream()
				.filter(student -> student.getLastName() != null)
				.filter(student -> student.getLastName().toLowerCase().contains(searchName))
				.toList();
	}

	@Override
	public List<Student> findByAge(int age) {
		return students.values().stream()
				.filter(student -> student.getAge() == age)
				.toList();
	}

	@Override
	public List<Student> findByAgeBetween(int minAge, int maxAge) {
		if (minAge > maxAge) {
			throw new IllegalArgumentException("Min age cannot be greater than max age");
		}

		return students.values().stream()
				.filter(student -> student.getAge() >= minAge && student.getAge() <= maxAge)
				.toList();
	}

	@Override
	public void deleteStudent(Long id) {
		if (!students.containsKey(id)) {
			throw new IllegalArgumentException("Student not found with id: " + id);
		}
		students.remove(id);
	}

	@Override
	public void deleteAll() {
		students.clear();
		idGenerator.set(1); // Сброс ID генератора
	}

	@Override
	public boolean existsByEmail(String email) {
		if (email == null || email.trim().isEmpty()) {
			return false;
		}

		String searchEmail = email.trim().toLowerCase();
		return students.values().stream()
				.anyMatch(student -> student.getEmail() != null &&
						student.getEmail().toLowerCase().equals(searchEmail));
	}

	@Override
	public long count() {
		return students.size();
	}
}
