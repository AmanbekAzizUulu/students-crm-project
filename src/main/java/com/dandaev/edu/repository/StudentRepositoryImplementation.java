package com.dandaev.edu.repository;

import com.dandaev.edu.models.Student;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public class StudentRepositoryImplementation implements StudentRepository {

	private final List<Student> students = new ArrayList<>();
	private final AtomicLong idGenerator = new AtomicLong(1);

	/**
	 * Сохраняет студента в репозитории
	 *
	 * @param student объект студента для сохранения
	 * @return сохраненный студент с присвоенным ID
	 */
	public Student save(Student student) {
		if (student.getId() == null) {
			// Новый студент - присваиваем ID
			Student newStudent = Student.builder()
					.id(idGenerator.getAndIncrement())
					.firstName(student.getFirstName())
					.lastName(student.getLastName())
					.email(student.getEmail())
					.dateOfBirth(student.getDateOfBirth())
					.age(student.getAge())
					.build();
			students.add(newStudent);
			return newStudent;
		} else {
			// Существующий студент - обновляем
			return update(student);
		}
	}

	/**
	 * Обновляет данные студента
	 *
	 * @param student объект студента с обновленными данными
	 * @return обновленный студент
	 */
	public Student update(Student student) {
		Optional<Student> existingStudent = findById(student.getId());
		if (existingStudent.isPresent()) {
			students.remove(existingStudent.get());
			students.add(student);
			return student;
		} else {
			throw new IllegalArgumentException("Student with id " + student.getId() + " not found");
		}
	}

	/**
	 * Находит студента по ID
	 *
	 * @param id идентификатор студента
	 * @return Optional с найденным студентом или empty если не найден
	 */
	public Optional<Student> findById(Long id) {
		return students.stream()
				.filter(student -> student.getId().equals(id))
				.findFirst();
	}

	/**
	 * Находит всех студентов
	 *
	 * @return список всех студентов
	 */
	public List<Student> findAll() {
		return new ArrayList<>(students);
	}

	/**
	 * Находит студентов по имени
	 *
	 * @param firstName имя для поиска
	 * @return список студентов с указанным именем
	 */
	public List<Student> findByFirstName(String firstName) {
		return students.stream()
				.filter(student -> student.getFirstName().equalsIgnoreCase(firstName))
				.toList();
	}

	/**
	 * Находит студентов по фамилии
	 *
	 * @param lastName фамилия для поиска
	 * @return список студентов с указанной фамилией
	 */
	public List<Student> findByLastName(String lastName) {
		return students.stream()
				.filter(student -> student.getLastName().equalsIgnoreCase(lastName))
				.toList();
	}

	/**
	 * Находит студентов по email
	 *
	 * @param email email для поиска
	 * @return Optional с найденным студентом или empty если не найден
	 */
	public Optional<Student> findByEmail(String email) {
		return students.stream()
				.filter(student -> student.getEmail().equalsIgnoreCase(email))
				.findFirst();
	}

	/**
	 * Находит студентов по возрасту
	 *
	 * @param age возраст для поиска
	 * @return список студентов указанного возраста
	 */
	public List<Student> findByAge(int age) {
		return students.stream()
				.filter(student -> student.getAge() == age)
				.toList();
	}

	/**
	 * Находит студентов по диапазону дат рождения
	 *
	 * @param fromDate начальная дата
	 * @param toDate   конечная дата
	 * @return список студентов в указанном диапазоне дат рождения
	 */
	public List<Student> findByDateOfBirthBetween(LocalDate fromDate, LocalDate toDate) {
		return students.stream()
				.filter(student -> {
					LocalDate dob = student.getDateOfBirth();
					return dob != null &&
							!dob.isBefore(fromDate) &&
							!dob.isAfter(toDate);
				})
				.toList();
	}

	/**
	 * Удаляет студента по ID
	 *
	 * @param id идентификатор студента для удаления
	 * @return true если студент был удален, false если не найден
	 */
	public boolean deleteById(Long id) {
		Optional<Student> student = findById(id);
		if (student.isPresent()) {
			students.remove(student.get());
			return true;
		}
		return false;
	}

	/**
	 * Проверяет существование студента по ID
	 *
	 * @param id идентификатор студента
	 * @return true если студент существует, false если нет
	 */
	public boolean existsById(Long id) {
		return students.stream()
				.anyMatch(student -> student.getId().equals(id));
	}

	/**
	 * Проверяет существование студента по email
	 *
	 * @param email email студента
	 * @return true если студент с таким email существует, false если нет
	 */
	public boolean existsByEmail(String email) {
		return students.stream()
				.anyMatch(student -> student.getEmail().equalsIgnoreCase(email));
	}

	/**
	 * Возвращает количество студентов в репозитории
	 *
	 * @return количество студентов
	 */
	public long count() {
		return students.size();
	}

	/**
	 * Удаляет всех студентов
	 */
	public void deleteAll() {
		students.clear();
	}
}
