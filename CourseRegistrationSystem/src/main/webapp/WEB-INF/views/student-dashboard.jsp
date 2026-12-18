<%@ page contentType="text/html;charset=UTF-8" %>
	<%@ taglib prefix="c" uri="jakarta.tags.core" %>
		<!DOCTYPE html>
		<html>

		<head>
			<title>Student Dashboard</title>
			<link rel="stylesheet" href="/css/style.css">
		</head>

		<body>
			<nav><a class="brand" href="/">CourseHub</a>
				<div><a href="/student/my-courses">My registrations</a><a href="/logout">Logout</a></div>
			</nav>
			<main class="wrap"><span class="eyebrow">STUDENT DASHBOARD</span>
				<h1>Welcome, ${studentName}</h1>
				<p>${sessionScope.notice}</p>
				<h2>Available courses</h2>
				<div class="cards">
					<c:forEach var="c" items="${courseList}">
						<article class="card"><span class="code">${c.courseCode}</span>
							<h3>${c.courseName}</h3>
							<p>${c.description}</p>
							<p>Duration: ${c.duration}</p>
							<p>Seats: ${c.availableSeats}</p><strong class="price">₹ ${c.fees}</strong>
							<form action="/student/enroll" method="post"><input type="hidden" name="courseId"
									value="${c.id}"><button class="btn">Register for course</button></form>
						</article>
					</c:forEach>
				</div>
				<h2>Your registrations</h2><a class="btn light" href="/student/my-courses">View my courses</a>
			</main>
		</body>

		</html>