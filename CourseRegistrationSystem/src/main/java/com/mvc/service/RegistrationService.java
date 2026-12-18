package com.mvc.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.mvc.dao.*;
import com.mvc.model.*;

@Service
public class RegistrationService {
	private final RegistrationRepository registrations;
	private final StudentRepository students;
	private final CourseRepository courses;

	public RegistrationService(RegistrationRepository r, StudentRepository s, CourseRepository c) {
		registrations = r;
		students = s;
		courses = c;
	}

	@Transactional
	public Registration enroll(int studentId, int courseId) {
		Student student = students.findById(studentId)
				.orElseThrow(() -> new IllegalArgumentException("Student not found."));
		Course course = courses.findById(courseId).orElseThrow(() -> new IllegalArgumentException("Course not found."));
		if (!course.isActive())
			throw new IllegalArgumentException("This course is not available.");
		if (registrations.existsByStudentIdAndCourseId(studentId, courseId))
			throw new IllegalArgumentException("You are already registered for this course.");
		if (course.getAvailableSeats() <= 0)
			throw new IllegalArgumentException("No seats are available.");
		course.setAvailableSeats(course.getAvailableSeats() - 1);
		courses.save(course);
		Registration r = new Registration();
		r.setStudent(student);
		r.setCourse(course);
		return registrations.save(r);
	}

	public List<Registration> byStudent(int id) {
		return registrations.findByStudentId(id);
	}

	public List<Registration> all() {
		return registrations.findAll();
	}

	@Transactional
	public void cancelByStudent(int registrationId, int studentId) {
		Registration r = registrations.findById(registrationId)
				.orElseThrow(() -> new IllegalArgumentException("Registration not found."));
		if (r.getStudent().getId() != studentId)
			throw new IllegalArgumentException("You cannot cancel another student's registration.");
		r.setStatus("CANCELLED");
		Course c = r.getCourse();
		c.setAvailableSeats(Math.min(c.getTotalSeats(), c.getAvailableSeats() + 1));
		courses.save(c);
		registrations.save(r);
	}
}
