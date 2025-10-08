package com.dandaev.edu.service.impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.dandaev.edu.models.Student;
import com.dandaev.edu.repository.dao.StudentDAO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentStatisticsService {

	private final StudentDAO studentDao;

	public Double getAverageAge() {
		List<Student> students = studentDao.findAll();
		return students.stream()
				.mapToInt(Student::getAge)
				.average()
				.orElse(0.0);
	}

	public Map<Integer, Long> getAgeDistribution() {
		return studentDao.findAll().stream()
				.collect(Collectors.groupingBy(
						Student::getAge,
						Collectors.counting()));
	}

	public Long getStudentCount() {
		return studentDao.count();
	}
}
