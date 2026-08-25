<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register | <%=application.getAttribute("appName")%></title>

<meta name="viewport" content="width=device-width, initial-scale=1">

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link href="${pageContext.request.contextPath}/css/style.css"
	rel="stylesheet">

<script>
	function showSpinner() {
		document.querySelector(".btn-login").disabled = true;
		document.getElementById("loadingSpinner").classList.remove("d-none");
	}
</script>

</head>

<body>


<div class="login-container">
	<div class="login-card shadow">

		<h3 class="text-center mb-4">Create Your Account</h3>

		<!-- SUCCESS -->
		<%
		if ("1".equals(request.getParameter("success"))) {
		%>
		<div class="alert alert-success text-center">
			✅ Registration successful. Please login.
		</div>
		<%
		}
		%>

		<!-- DUPLICATE -->
		<%
		if ("1".equals(request.getParameter("duplicate"))) {
		%>
		<div class="alert alert-danger text-center">
			⚠ Email already registered
		</div>
		<%
		}
		%>

		<!-- Spinner -->
		<div id="loadingSpinner" class="text-center d-none mt-3">
			<div class="spinner-border text-light"></div>
			<p class="mt-2">Please wait...</p>
		</div>

		<!-- ✅ FORM -->
		<form action="${pageContext.request.contextPath}/register"
		      method="post"
		      onsubmit="showSpinner()">

			<div class="mb-3">
				<input type="text" name="name" class="form-control"
					placeholder="Full Name" required />
			</div>

			<div class="mb-3">
				<input type="email" name="email" class="form-control"
					placeholder="Email" required />
			</div>

			<div class="mb-3">
				<input type="password" name="password" class="form-control"
					placeholder="Password" required />
			</div>

			<div class="mb-3">
				<select name="role" class="form-select" required>
					<option value="">Select Role</option>
					<option value="user">USER</option>
					<option value="recruiter">RECRUITER</option>
				</select>
			</div>

			<button type="submit" class="btn btn-login w-100">
				Register
			</button>

		</form>

		<div class="text-center mt-3">
			<small>
				Already have an account?
				<a href="${pageContext.request.contextPath}/login"
					class="text-warning">Login</a>
			</small>
		</div>

	</div>
</div>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>