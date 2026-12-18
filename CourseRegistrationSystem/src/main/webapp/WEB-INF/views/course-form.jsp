<%@ page contentType="text/html;charset=UTF-8" %>
	<!DOCTYPE html>
	<html>

	<head>
		<title>Course Form</title>
		<link rel="stylesheet" href="/css/style.css">
	</head>

	<body>
		<nav><a class="brand" href="/">CourseHub</a><a href="/admin/dashboard">Dashboard</a></nav>
		<main class="form">
			<h1>Course details</h1>
			<p class="error">${error}</p>
			<form action="/admin/course/save" method="post"><input type="hidden" name="id"
					value="${empty course.id ? 0 : course.id}"><label>Course code</label><input name="courseCode"
					value="${course.courseCode}" required><label>Course name</label><input name="courseName"
					value="${course.courseName}" required>
				<labels>Duration</label><input name="duration" value="${course.duration}"
						placeholder="12 weeks"><label>Course fees (₹)</label><input type="number" name="fees" min="0"
						step="0.01" value="${course.fees}" required><label>Total seats</label><input type="number"
						name="totalSeats" min="1" value="${course.totalSeats}" required><label>Available
						seats</label><input type="number" name="availableSeats" min="0" value="${course.availableSeats}"
						required><label><input type="checkbox" name="active" value="true" checked> Active
						course</label><button class="btn">Save course</button>
			</form>
		</main>
	</body>

	</html>