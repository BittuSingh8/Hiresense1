<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Reset Password | <%=application.getAttribute("appName")%></title>

<meta name="viewport" content="width=device-width, initial-scale=1">

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link href="${pageContext.request.contextPath}/css/style.css"
	rel="stylesheet">
</head>

<body>



<%
if (session.getAttribute("email") == null) {
	response.sendRedirect(request.getContextPath() + "/forgotPassword");
	return;
}
%>

<div class="login-container">
	<div class="login-card shadow">

		<h3 class="text-center mb-4">🔐 Reset Your Password</h3>

		<form action="${pageContext.request.contextPath}/reset-password" method="post">

			<div class="mb-3">
				<input type="password" name="password" class="form-control"
					placeholder="Enter New Password" required />
			</div>

			<button type="submit" class="btn btn-success w-100">
				Update Password
			</button>

		</form>

	</div>
</div>



<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>