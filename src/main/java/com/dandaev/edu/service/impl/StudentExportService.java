package com.dandaev.edu.service.impl;

import com.dandaev.edu.repository.dao.StudentDAO;
import com.dandaev.edu.models.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentExportService {

    private final StudentDAO studentDao;

    public String exportToCsv() {
        List<Student> students = studentDao.findAll();
        StringBuilder csv = new StringBuilder("ID,First Name,Last Name,Email,Age,Date of Birth\n");

        students.forEach(student -> {
            csv.append(student.getId()).append(",")
               .append(student.getFirstName()).append(",")
               .append(student.getLastName()).append(",")
               .append(student.getEmail()).append(",")
               .append(student.getAge()).append(",")
               .append(student.getDateOfBirth()).append("\n");
        });

        return csv.toString();
    }

    public String generateReport() {
        Long totalStudents = studentDao.count();
        Double averageAge = studentDao.findAll().stream()
                .mapToInt(Student::getAge)
                .average()
                .orElse(0.0);

        return String.format("Student Report:\nTotal Students: %d\nAverage Age: %.2f",
                totalStudents, averageAge);
    }
}
