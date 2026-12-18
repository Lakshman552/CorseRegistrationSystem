<%@ page contentType="text/html;charset=UTF-8" %>
	<!DOCTYPE html>
	<html>

	<head>
		<title>Student Registration</title>
		<link rel="stylesheet" href="/css/style.css">
	</head>

	<body>
		<nav><a class="brand" href="/">CourseHub</a><a href="/student/login">Login</a></nav>
		<main class="form"><span class="eyebrow">STUDENT PORTAL</span>
			<h1>Create student account</h1>
			<p class="success">${success}</p>
			<p class="error">${error}</p>
			<form action="/student/register" method="post">
				<label>Full name</label><input name="name" required><label>Email address</label><input type="email"
					name="email" required><label>Password</label><input type="password" name="password" minlength="8"
					required><label>Mobile number</label><input name="mobile" required><label>Department</label><input
					name="department"><label>Gender</label><select name="gender">
					<option value="">Select</option>
					<option>Female</option>
					<option>Male</option>
					<option>Other</option>
					<option>Prefer not to say</option>
				</select><label>Date of birth</label><input type="date"
					name="dateOfBirth"><label>Address</label><textarea name="address"></textarea><button
					class="btn">Register</button>
			</form>
		</main>
	</body>

	</html>