<%@ page contentType="text/html;charset=UTF-8" %>
	<!DOCTYPE html>
	<html>

	<head>
		<title>Admin Login</title>
		<link rel="stylesheet" href="/css/style.css">
	</head>

	<body>
		<nav><a class="brand" href="/">CourseHub</a><a href="/">Home</a></nav>
		<main class="form"><span class="eyebrow">ADMINISTRATION</span>
			<h1>Admin login</h1>
			<p class="error">${error}</p>
			<form action="/admin/login" method="post"><label>Email</label><input type="email" name="email"
					required><label>Password</label><input type="password" name="password" required><button
					class="btn">Login as admin</button></form>
		</main>
	</body>

	</html>