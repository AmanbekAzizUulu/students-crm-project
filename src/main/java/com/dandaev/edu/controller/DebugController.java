package com.dandaev.edu.controller;

import com.dandaev.edu.repository.dao.StudentDAO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class DebugController {

	private final StudentDAO studentDao;

	@GetMapping("/debug/db")
	public String debugDatabase() {
		try {
			long count = studentDao.count();
			return String.format("""
					<div style="font-family: Arial, sans-serif; line-height: 1.6;">
					    <h2 style="color: green;">✅ Database Connection Successful!</h2>

					    <p><strong>📊 Total students:</strong> %d</p>
					    <p><strong>🗂️ Using:</strong> H2 In-Memory Database</p>

					    <p><strong>🌐 H2 Console:</strong>
					       <a href="http://localhost:8080/h2-console">http://localhost:8080/h2-console</a>
					    </p>
					    <p><strong>📝 API:</strong>
					       <a href="http://localhost:8080/api/v1/students">http://localhost:8080/api/v1/students</a>
					    </p>
					</div>
					""", count);
		} catch (Exception e) {
			return "<div style='color: red;'><strong>❌ Database Error:</strong> " + e.getMessage() + "</div>";
		}
	}

	@GetMapping("/debug/students")
	public Object debugStudents() {
		return studentDao.findAll();
	}
}
