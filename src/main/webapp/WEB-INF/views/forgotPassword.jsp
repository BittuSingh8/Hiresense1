<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Forgot Password | <%=application.getAttribute("appName")%></title>

<meta name="viewport" content="width=device-width, initial-scale=1">

<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background: linear-gradient(135deg, #1e3c72, #2a5298);
	height: 100vh;
	display: flex;
	align-items: center;
	justify-content: center;
	color: white;
}

.card {
	background: rgba(255, 255, 255, 0.08);
	backdrop-filter: blur(10px);
	border: 1px solid rgba(255, 255, 255, 0.2);
	border-radius: 15px;
	padding: 30px;
	width: 100%;
	max-width: 400px;
}

.btn-main {
	background: #00c6ff;
	border: none;
	color: white;
	width: 100%;
}
</style>

</head>

<body>

	<div class="card">

		<h3 class="text-center mb-4">🔐 Forgot Password</h3>

		<form action="${pageContext.request.contextPath}/forgot-password" method="post">

			<div class="mb-3">
				<label>Email</label>
				<input type="email" name="email" class="form-control"
					placeholder="Enter your registered email" required>
			</div>

			<button type="submit" class="btn btn-main">Send Reset Link</button>

		</form>

		<!-- Success Message -->
		<c:if test="${param.success == '1'}">
			<div class="alert alert-success mt-3">
				Reset link sent successfully!
			</div>
		</c:if>

		<!-- Error Message -->
		<c:if test="${param.error == '1'}">
			<div class="alert alert-danger mt-3">
				Email not found!
			</div>
		</c:if>

		<div class="text-center mt-3">
			<a href="${pageContext.request.contextPath}/login"
				class="text-white">⬅ Back to Login</a>
		</div>

	</div>

</body>
</html>