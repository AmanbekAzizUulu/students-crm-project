package com.dandaev.edu.repository.dao;

import com.dandaev.edu.models.Student;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * DAO интерфейс для работы с сущностью Student
 */
public interface StudentDAO {

	/**
	 * Сохраняет студента
	 *
	 * @param student объект студента
	 * @return сохраненный студент с ID
	 */
	Student save(Student student);

	/**
	 * Обновляет данные студента
	 *
	 * @param student объект студента с обновленными данными
	 * @return обновленный студент
	 */
	Student update(Student student);

	/**
	 * Находит студента по ID
	 *
	 * @param id идентификатор студента
	 * @return Optional с найденным студентом
	 */
	Optional<Student> findById(Long id);

	/**
	 * Находит всех студентов
	 *
	 * @return список всех студентов
	 */
	List<Student> findAll();

	/**
	 * Находит студентов по имени
	 *
	 * @param firstName имя
	 * @return список студентов
	 */
	List<Student> findByFirstName(String firstName);

	/**
	 * Находит студентов по фамилии
	 *
	 * @param lastName фамилия
	 * @return список студентов
	 */
	List<Student> findByLastName(String lastName);

	/**
	 * Находит студента по email
	 *
	 * @param email email
	 * @return Optional с найденным студентом
	 */
	Optional<Student> findByEmail(String email);

	/**
	 * Находит студентов по возрасту
	 *
	 * @param age возраст
	 * @return список студентов
	 */
	List<Student> findByAge(int age);

	/**
	 * Находит студентов по диапазону возрастов
	 *
	 * @param minAge минимальный возраст
	 * @param maxAge максимальный возраст
	 * @return список студентов
	 */
	List<Student> findByAgeBetween(int minAge, int maxAge);

	/**
	 * Находит студентов по дате рождения
	 *
	 * @param dateOfBirth дата рождения
	 * @return список студентов
	 */
	List<Student> findByDateOfBirth(LocalDate dateOfBirth);

	/**
	 * Находит студентов по диапазону дат рождения
	 *
	 * @param startDate начальная дата
	 * @param endDate   конечная дата
	 * @return список студентов
	 */
	List<Student> findByDateOfBirthBetween(LocalDate startDate, LocalDate endDate);

	/**
	 * Находит студентов по имени и фамилии
	 *
	 * @param firstName имя
	 * @param lastName  фамилия
	 * @return список студентов
	 */
	List<Student> findByFirstNameAndLastName(String firstName, String lastName);

	/**
	 * Удаляет студента по ID
	 *
	 * @param id идентификатор студента
	 * @return true если удален, false если не найден
	 */
	boolean deleteById(Long id);

	/**
	 * Удаляет всех студентов
	 */
	void deleteAll();

	/**
	 * Проверяет существование студента по ID
	 *
	 * @param id идентификатор студента
	 * @return true если существует
	 */
	boolean existsById(Long id);

	/**
	 * Проверяет существование студента по email
	 *
	 * @param email email
	 * @return true если существует
	 */
	boolean existsByEmail(String email);

	/**
	 * Возвращает количество студентов
	 *
	 * @return количество студентов
	 */
	long count();

}
