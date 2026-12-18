<%@ page contentType="text/html;charset=UTF-8" %>
	<!DOCTYPE html>
	<html>

	<head>
		<title>Student Login</title>
		<link rel="stylesheet" href="/css/style.css">
	</head>

	<body>
		<nav><a class="brand" href="/">CourseHub</a><a href="/student/register">Create account</a></nav>
		<main class="form"><span class="eyebrow">STUDENT PORTAL</span>
			<h1>Welcome back</h1>
			<p class="error">${error}</p>
			<form action="/student/login" method="post"><label>Email</label><input type="email" name="email"
					required><label>Password</label><input type="password" name="password" required><button
					class="btn">Login</button></form>
			<p>Admin? <a href="/admin/login">Admin login</a></p>
		</main>
	</body>

	</html>