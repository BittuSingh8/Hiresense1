<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Error | <%=application.getAttribute("appName")%></title>

<meta name="viewport" content="width=device-width, initial-scale=1">

<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">

<style>
body {
	background: linear-gradient(135deg, #0f2027, #203a43, #2c5364);
	color: white;
	font-family: Arial, sans-serif;
	height: 100vh;
	display: flex;
	align-items: center;
	justify-content: center;
}

.card {
	background: rgba(255, 255, 255, 0.08);
	backdrop-filter: blur(10px);
	border: 1px solid rgba(255, 255, 255, 0.2);
	border-radius: 15px;
	padding: 30px;
	text-align: center;
	max-width: 500px;
	width: 100%;
}

.btn-home {
	margin-top: 20px;
	background: #00c6ff;
	border: none;
	color: white;
	padding: 10px 20px;
	border-radius: 8px;
}
</style>

</head>

<body>

	<div class="card">

		<h2>⚠️ Something Went Wrong</h2>

		<p>
			<%
			String errorMessage = (String) request.getAttribute("errorMessage");
			if (errorMessage != null) {
				out.print(errorMessage);
			} else {
				out.print("An unexpected error occurred. Please try again.");
			}
			%>
		</p>

		<a href="${pageContext.request.contextPath}/" class="btn btn-home">
			🏠 Go Home
		</a>

	</div>

</body>
</html>