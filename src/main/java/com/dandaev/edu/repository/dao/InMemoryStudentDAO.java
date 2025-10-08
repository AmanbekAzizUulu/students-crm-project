package com.dandaev.edu.repository.dao;

import com.dandaev.edu.models.Student;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * In-memory реализация StudentDAO
 * Используется для тестирования или как временное решение
 */
@Repository("memoryStudentDao")
public class InMemoryStudentDAO implements StudentDAO {

	private final Map<Long, Student> students = new ConcurrentHashMap<>();
	private final AtomicLong idGenerator = new AtomicLong(1);

	@Override
	public Student save(Student student) {
		if (student.getId() == null) {
			// Новый студент
			Long newId = idGenerator.getAndIncrement();
			Student newStudent = Student.builder()
					.id(newId)
					.firstName(student.getFirstName())
					.lastName(student.getLastName())
					.email(student.getEmail())
					.dateOfBirth(student.getDateOfBirth())
					.age(student.getAge())
					.build();
			students.put(newId, newStudent);
			return newStudent;
		} else {
			// Обновление существующего студента
			if (!students.containsKey(student.getId())) {
				throw new IllegalArgumentException("Student with id " + student.getId() + " not found");
			}
			students.put(student.getId(), student);
			return student;
		}
	}

	@Override
	public Student update(Student student) {
		if (!students.containsKey(student.getId())) {
			throw new IllegalArgumentException("Student with id " + student.getId() + " not found");
		}
		students.put(student.getId(), student);
		return student;
	}

	@Override
	public Optional<Student> findById(Long id) {
		return Optional.ofNullable(students.get(id));
	}

	@Override
	public List<Student> findAll() {
		return new ArrayList<>(students.values());
	}

	@Override
	public List<Student> findByFirstName(String firstName) {
		return students.values().stream()
				.filter(student -> student.getFirstName().equalsIgnoreCase(firstName))
				.collect(Collectors.toList());
	}

	@Override
	public List<Student> findByLastName(String lastName) {
		return students.values().stream()
				.filter(student -> student.getLastName().equalsIgnoreCase(lastName))
				.collect(Collectors.toList());
	}

	@Override
	public Optional<Student> findByEmail(String email) {
		return students.values().stream()
				.filter(student -> student.getEmail().equalsIgnoreCase(email))
				.findFirst();
	}

	@Override
	public List<Student> findByAge(int age) {
		return students.values().stream()
				.filter(student -> student.getAge() == age)
				.collect(Collectors.toList());
	}

	@Override
	public List<Student> findByAgeBetween(int minAge, int maxAge) {
		return students.values().stream()
				.filter(student -> student.getAge() >= minAge && student.getAge() <= maxAge)
				.collect(Collectors.toList());
	}

	@Override
	public List<Student> findByDateOfBirth(LocalDate dateOfBirth) {
		return students.values().stream()
				.filter(student -> student.getDateOfBirth() != null && student.getDateOfBirth().equals(dateOfBirth))
				.collect(Collectors.toList());
	}

	@Override
	public List<Student> findByDateOfBirthBetween(LocalDate startDate, LocalDate endDate) {
		return students.values().stream()
				.filter(student -> {
					LocalDate dob = student.getDateOfBirth();
					return dob != null &&
							!dob.isBefore(startDate) &&
							!dob.isAfter(endDate);
				})
				.collect(Collectors.toList());
	}

	@Override
	public List<Student> findByFirstNameAndLastName(String firstName, String lastName) {
		return students.values().stream()
				.filter(student -> student.getFirstName().equalsIgnoreCase(firstName) &&
						student.getLastName().equalsIgnoreCase(lastName))
				.collect(Collectors.toList());
	}

	@Override
	public boolean deleteById(Long id) {
		return students.remove(id) != null;
	}

	@Override
	public void deleteAll() {
		students.clear();
	}

	@Override
	public boolean existsById(Long id) {
		return students.containsKey(id);
	}

	@Override
	public boolean existsByEmail(String email) {
		return students.values().stream()
				.anyMatch(student -> student.getEmail().equalsIgnoreCase(email));
	}

	@Override
	public long count() {
		return students.size();
	}
}
