package com.dandaev.edu.service;

import java.util.List;

import com.dandaev.edu.models.Student;

public interface StudentService {
    // Основные CRUD операции
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student getStudentByEmail(String email);
    Student createStudent(Student student);
    Student updateStudent(Student student);
    void deleteStudent(Long id);

    // Новые методы поиска
    List<Student> findByFirstName(String firstName);
    List<Student> findByLastName(String lastName);
    List<Student> findByAge(int age);
    List<Student> findByAgeBetween(int minAge, int maxAge);

    // Утилитные методы
    void deleteAll();
    boolean existsByEmail(String email);
    long count();
}
