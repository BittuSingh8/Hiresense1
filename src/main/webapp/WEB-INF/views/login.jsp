<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login | <%=application.getAttribute("appName")%></title>

<meta name="viewport" content="width=device-width, initial-scale=1">

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link href="${pageContext.request.contextPath}/css/style.css"
	rel="stylesheet">
</head>

<body>



<div class="login-container">
	<div class="login-card shadow">

		<h3 class="text-center mb-4">Welcome Back</h3>

		<!-- ❌ Login Error -->
		<%
		if ("1".equals(request.getParameter("error"))) {
		%>
		<div class="alert alert-danger text-center py-2">
			❌ Invalid Email or Password
		</div>
		<%
		}
		%>

		<!-- ✅ Registration success -->
		<%
		if ("1".equals(request.getParameter("registered"))) {
		%>
		<div class="alert alert-success text-center py-2">
			✅ Registration successful. Please login.
		</div>
		<%
		}
		%>

		<!-- 🔐 Password Reset Success -->
		<%
		if ("1".equals(request.getParameter("reset"))) {
		%>
		<div class="alert alert-success text-center py-2">
			✅ Password reset successful. Please login.
		</div>
		<%
		}
		%>

		<!-- ✅ LOGIN FORM -->
		<form action="${pageContext.request.contextPath}/login" method="post">

			<div class="mb-3">
				<input type="email" name="email" class="form-control"
					placeholder="Email" required />
			</div>

			<div class="mb-3">
				<input type="password" name="password" class="form-control"
					placeholder="Password" required />
			</div>

			<button type="submit" class="btn btn-login mt-2 w-100">
				Login
			</button>

		</form>

		<!-- 🔐 Forgot Password -->
		<div class="text-center mt-3">
			<a href="${pageContext.request.contextPath}/forgotPassword"
				class="text-warning">
				Forgot Password?
			</a>
		</div>

		<!-- 🆕 Register -->
		<div class="text-center mt-3">
			<small>
				Don't have an account?
				<a href="${pageContext.request.contextPath}/register"
					class="text-warning">Register</a>
			</small>
		</div>

	</div>
</div>



<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>