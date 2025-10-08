package com.dandaev.edu.service.impl;

import com.dandaev.edu.models.Student;
import com.dandaev.edu.service.StudentService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentFacadeService {

	private final StudentService studentService;
	private final StudentValidationService validationService;
	private final StudentStatisticsService statisticsService;
	private final StudentExportService exportService;

	public Student registerStudent(Student student) {
		// Валидация
		validationService.validateStudent(student);

		// Создание
		Student created = studentService.createStudent(student);

		// Логирование, уведомления и т.д.
		System.out.println("Student registered: " + created.getEmail());

		return created;
	}

	public String generateFullReport() {
		String stats = statisticsService.getStudentCount() + " students";
		String export = exportService.generateReport();
		return stats + "\n" + export;
	}
}
