package com.dandaev.edu.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "students", uniqueConstraints = {
		@UniqueConstraint(columnNames = "email", name = "uk_students_email")
})
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // для PostgreSQL с BIGSERIAL
	private Long id;

	@NotBlank(message = "First name is required")
	@Column(name = "first_name", nullable = false, length = 50)
	private String firstName;

	@NotBlank(message = "Last name is required")
	@Column(name = "last_name", nullable = false, length = 50)
	private String lastName;

	@NotBlank(message = "Email is required")
	@Email(message = "Email should be valid")
	@Column(nullable = false, unique = true, length = 100)
	private String email;

	@Past(message = "Date of birth must be in the past")
	@Column(name = "date_of_birth")
	private LocalDate dateOfBirth;

	@Positive(message = "Age must be positive")
	@Column(nullable = false)
	private Integer age;

	@Builder.Default
	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt = LocalDateTime.now();
}
