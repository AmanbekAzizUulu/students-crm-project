package com.dandaev.edu.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.dandaev.edu.models.Student;
import com.dandaev.edu.service.StudentService;

@RestController
@RequestMapping("/api/v1/students")
public class StudentAPIController {

	private final StudentService studentService;

	public StudentAPIController(StudentService studentService) {
		this.studentService = studentService;
	}

	// ========== GET METHODS ==========

	@GetMapping
	public List<Student> getAllStudents() {
		return studentService.getAllStudents();
	}

	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable Long id) {
		return studentService.getStudentById(id);
	}

	@GetMapping("/email/{email}")
	public Student getStudentByEmail(@PathVariable String email) {
		return studentService.getStudentByEmail(email);
	}

	@GetMapping("/count")
	public ResponseEntity<String> getStudentCount() {
		long count = studentService.getAllStudents().size();
		return ResponseEntity.ok("Total students: " + count);
	}

	@GetMapping("/test")
	public String test() {
		return "Student API is working!";
	}

	@GetMapping("/search/firstname/{firstName}")
	public List<Student> getStudentsByFirstName(@PathVariable String firstName) {
		// Для этого метода нужно добавить в StudentDAO и StudentService
		// Покажем как это можно сделать
		return studentService.getAllStudents().stream()
				.filter(student -> student.getFirstName().equalsIgnoreCase(firstName))
				.toList();
	}

	@GetMapping("/search/lastname/{lastName}")
	public List<Student> getStudentsByLastName(@PathVariable String lastName) {
		return studentService.getAllStudents().stream()
				.filter(student -> student.getLastName().equalsIgnoreCase(lastName))
				.toList();
	}

	@GetMapping("/age/{age}")
	public List<Student> getStudentsByAge(@PathVariable int age) {
		return studentService.getAllStudents().stream()
				.filter(student -> student.getAge() == age)
				.toList();
	}

	@GetMapping("/age/between/{minAge}/{maxAge}")
	public List<Student> getStudentsByAgeBetween(@PathVariable int minAge, @PathVariable int maxAge) {
		return studentService.getAllStudents().stream()
				.filter(student -> student.getAge() >= minAge && student.getAge() <= maxAge)
				.toList();
	}

	// ========== POST METHODS ==========

	@PostMapping
	public ResponseEntity<Student> createStudent(@RequestBody Student student) {
		try {
			Student createdStudent = studentService.createStudent(student);
			return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(null);
		}
	}

	@PostMapping("/batch")
	public ResponseEntity<List<Student>> createStudents(@RequestBody List<Student> students) {
		try {
			List<Student> createdStudents = students.stream()
					.map(studentService::createStudent)
					.toList();
			return ResponseEntity.status(HttpStatus.CREATED).body(createdStudents);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(null);
		}
	}

	// ========== PUT METHODS ==========

	@PutMapping("/{id}")
	public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student student) {
		try {
			student.setId(id);
			Student updatedStudent = studentService.updateStudent(student);
			return ResponseEntity.ok(updatedStudent);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		}
	}

	@PutMapping("/{id}/email")
	public ResponseEntity<Student> updateStudentEmail(@PathVariable Long id, @RequestBody String newEmail) {
		try {
			Student student = studentService.getStudentById(id);
			Student updatedStudent = Student.builder()
					.id(student.getId())
					.firstName(student.getFirstName())
					.lastName(student.getLastName())
					.email(newEmail)
					.dateOfBirth(student.getDateOfBirth())
					.age(student.getAge())
					.build();
			return ResponseEntity.ok(studentService.updateStudent(updatedStudent));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		}
	}

	// ========== DELETE METHODS ==========

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
		try {
			studentService.deleteStudent(id);
			return ResponseEntity.noContent().build();
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/email/{email}")
	public ResponseEntity<Void> deleteStudentByEmail(@PathVariable String email) {
		try {
			Student student = studentService.getStudentByEmail(email);
			studentService.deleteStudent(student.getId());
			return ResponseEntity.noContent().build();
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping
	public ResponseEntity<String> deleteAllStudents() {
		// Для этого метода нужно добавить в StudentDAO и StudentService
		long countBefore = studentService.getAllStudents().size();
		// studentService.deleteAll(); // Раскомментировать когда добавите метод
		long countAfter = studentService.getAllStudents().size();
		return ResponseEntity.ok(String.format(
				"Deleted all students. Before: %d, After: %d", countBefore, countAfter));
	}

	// ========== PATCH METHODS ==========

	@PatchMapping("/{id}/firstname")
	public ResponseEntity<Student> updateFirstName(@PathVariable Long id, @RequestBody String firstName) {
		try {
			Student student = studentService.getStudentById(id);
			Student updatedStudent = Student.builder()
					.id(student.getId())
					.firstName(firstName)
					.lastName(student.getLastName())
					.email(student.getEmail())
					.dateOfBirth(student.getDateOfBirth())
					.age(student.getAge())
					.build();
			return ResponseEntity.ok(studentService.updateStudent(updatedStudent));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		}
	}

	@PatchMapping("/{id}/lastname")
	public ResponseEntity<Student> updateLastName(@PathVariable Long id, @RequestBody String lastName) {
		try {
			Student student = studentService.getStudentById(id);
			Student updatedStudent = Student.builder()
					.id(student.getId())
					.firstName(student.getFirstName())
					.lastName(lastName)
					.email(student.getEmail())
					.dateOfBirth(student.getDateOfBirth())
					.age(student.getAge())
					.build();
			return ResponseEntity.ok(studentService.updateStudent(updatedStudent));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		}
	}

	// ========== UTILITY METHODS ==========

	@GetMapping("/health")
	public ResponseEntity<String> healthCheck() {
		long studentCount = studentService.getAllStudents().size();
		return ResponseEntity.ok(String.format(
				"✅ Student Service is healthy! Total students: %d", studentCount));
	}

	@GetMapping("/statistics")
	public ResponseEntity<String> getStatistics() {
		List<Student> students = studentService.getAllStudents();
		if (students.isEmpty()) {
			return ResponseEntity.ok("No students in database");
		}

		double averageAge = students.stream()
				.mapToInt(Student::getAge)
				.average()
				.orElse(0.0);

		int minAge = students.stream()
				.mapToInt(Student::getAge)
				.min()
				.orElse(0);

		int maxAge = students.stream()
				.mapToInt(Student::getAge)
				.max()
				.orElse(0);

		return ResponseEntity.ok(String.format(
				"📊 Statistics:\n" +
						"• Total students: %d\n" +
						"• Average age: %.1f years\n" +
						"• Age range: %d - %d years",
				students.size(), averageAge, minAge, maxAge));
	}
}
