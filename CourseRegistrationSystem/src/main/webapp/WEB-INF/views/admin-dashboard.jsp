<%@ page contentType="text/html;charset=UTF-8" %>
	<%@ taglib prefix="c" uri="jakarta.tags.core" %>
		<!DOCTYPE html>
		<html>

		<head>
			<title>Admin Dashboard</title>
			<link rel="stylesheet" href="/css/style.css">
		</head>

		<body>
			<nav><a class="brand" href="/">CourseHub Admin</a><a href="/logout">Logout</a></nav>
			<main class="wrap"><span class="eyebrow">ADMINISTRATION</span>
				<h1>Welcome, ${adminName}</h1>
				<div class="stats">
					<div class="stat"><b>${courseList.size()}</b><span>Courses</span></div>
					<div class="stat"><b>${studentList.size()}</b><span>Students</span></div>
					<div class="stat"><b>${registrationList.size()}</b><span>Registrations</span></div>
				</div>
				<p><a class="btn" href="/admin/course/add">+ Add course</a></p>
				<h2>Course management</h2>
				<table>
					<tr>
						<th>Code</th>
						<th>Course</th>
						<th>Duration</th>
						<th>Fees</th>
						<th>Seats</th>
						<th>Actions</th>
					</tr>
					<c:forEach var="c" items="${courseList}">
						<tr>
							<td>${c.courseCode}</td>
							<td>${c.courseName}</td>
							<td>${c.duration}</td>
							<td>₹ ${c.fees}</td>
							<td>${c.availableSeats}/${c.totalSeats}</td>
							<td><a href="/admin/course/edit?id=${c.id}">Edit</a>
								<form class="inline" action="/admin/course/delete" method="post"><input type="hidden"
										name="id" value="${c.id}"><button class="link danger-text">Deactivate</button>
								</form>
							</td>
						</tr>
					</c:forEach>
				</table>
				<h2>Students</h2>
				<table>
					<tr>
						<th>Name</th>
						<th>Email</th>
						<th>Mobile</th>
						<th>Department</th>
					</tr>
					<c:forEach var="s" items="${studentList}">
						<tr>
							<td>${s.name}</td>
							<td>${s.email}</td>
							<td>${s.mobile}</td>
							<td>${s.department}</td>
						</tr>
					</c:forEach>
				</table>
				<h2>All registrations</h2>
				<table>
					<tr>
						<th>Student</th>
						<th>Course</th>
						<th>Date</th>
						<th>Status</th>
					</tr>
					<c:forEach var="r" items="${registrationList}">
						<tr>
							<td>${r.student.name}</td>
							<td>${r.course.courseName}</td>
							<td>${r.registrationDate}</td>
							<td>${r.status}</td>
						</tr>
					</c:forEach>
				</table>
			</main>
		</body>

		</html>