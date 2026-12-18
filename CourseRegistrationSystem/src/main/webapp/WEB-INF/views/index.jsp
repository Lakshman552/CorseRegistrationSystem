<%@ page contentType="text/html;charset=UTF-8" %>
	<%@ taglib prefix="c" uri="jakarta.tags.core" %>
		<!DOCTYPE html>
		<html>

		<head>
			<title>CourseHub | Course Registration</title>
			<link rel="stylesheet" href="/css/style.css">
		</head>

		<body>
			<nav><a class="brand" href="/">CourseHub</a>
				<div><a href="/student/login">Student Login</a><a href="/admin/login">Admin</a><a class="btn"
						href="/student/register">Register</a></div>
			</nav>
			<header class="hero">
				<div><span class="eyebrow">LEARN · REGISTER · ACHIEVE</span>
					<h1>Your learning journey <em>starts here.</em></h1>
					<p>Discover career-focused courses, register online and keep your academic journey organised.</p><a
						class="btn" href="/student/register">Create student account</a> <a class="btn light"
						href="/student/login">Student login</a>
				</div>
				<div class="hero-panel">
					<div class="cap">🎓</div>
					<h2>Make your next move count.</h2>
					<p>Browse courses · Secure your seat · Track registrations</p>
					<div class="statline"><strong>Simple</strong><span>Course registration</span></div>
					<div class="statline"><strong>Clear</strong><span>Fees displayed in Indian Rupees</span></div>
				</div>
			</header>
			<main class="wrap">
				<h2>Explore learning opportunities</h2>
				<div class="cards">
					<c:forEach var="c" items="${courseList}">
						<article class="card"><span class="code">${c.courseCode}</span>
							<h3>${c.courseName}</h3>
							<p>${c.description}</p>
							<p>${c.duration} · ${c.availableSeats} seats available</p><strong class="price">₹
								${c.fees}</strong>
						</article>
					</c:forEach>
				</div>
			</main>
		</body>

		</html>