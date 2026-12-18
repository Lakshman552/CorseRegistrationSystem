<%@ page contentType="text/html;charset=UTF-8" %>
	<%@ taglib prefix="c" uri="jakarta.tags.core" %>
		<!DOCTYPE html>
		<html>

		<head>
			<title>My Courses</title>
			<link rel="stylesheet" href="/css/style.css">
		</head>

		<body>
			<nav><a class="brand" href="/">CourseHub</a>
				<div><a href="/student/dashboard">Dashboard</a><a href="/logout">Logout</a></div>
			</nav>
			<main class="wrap"><span class="eyebrow">STUDENT PORTAL</span>
				<h1>My course registrations</h1>
				<table>
					<tr>
						<th>Course</th>
						<th>Fees</th>
						<th>Date</th>
						<th>Status</th>
						<th>Action</th>
					</tr>
					<c:forEach var="r" items="${registrationList}">
						<tr>
							<td>${r.course.courseName}</td>
							<td>₹ ${r.course.fees}</td>
							<td>${r.registrationDate}</td>
							<td>${r.status}</td>
							<td>
								<c:if test="${r.status == 'REGISTERED'}">
									<form action="/student/cancel" method="post"><input type="hidden" name="id"
											value="${r.id}"><button class="btn danger">Cancel</button></form>
								</c:if>
							</td>
						</tr>
					</c:forEach>
				</table>
			</main>
		</body>

		</html>