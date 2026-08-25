<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Resume Details | HireSense</title>

<meta name="viewport" content="width=device-width, initial-scale=1">

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link href="${pageContext.request.contextPath}/css/style.css"
	rel="stylesheet">
</head>

<body>



<%
/* 🔐 Security check */
if (session.getAttribute("userId") == null) {
    response.sendRedirect(request.getContextPath() + "/login");
    return;
}
%>

<main class="container py-5">

	<h2 class="mb-4">📄 Resume Analysis Details</h2>

	<!-- ❌ Error -->
	<c:if test="${not empty error}">
		<div class="alert alert-warning">${error}</div>
	</c:if>

	<c:if test="${empty error}">

		<!-- Personal -->
		<div class="card mb-4">
			<div class="card-header bg-primary text-white">🔎 Personal Details</div>
			<div class="card-body">
				${empty personalDetails ? "No personal details available." : personalDetails}
			</div>
		</div>

		<!-- Skills -->
		<div class="card mb-4">
			<div class="card-header bg-success text-white">🛠️ Skills</div>
			<div class="card-body">

				<c:choose>
					<c:when test="${not empty skillsList}">
						<ul>
							<c:forEach var="skill" items="${skillsList}">
								<li>${skill}</li>
							</c:forEach>
						</ul>
					</c:when>

					<c:otherwise>
						<p>No skills found.</p>
					</c:otherwise>
				</c:choose>

			</div>
		</div>

		<!-- Summary -->
		<div class="card mb-4">
			<div class="card-header bg-primary text-white">🔎 Summary</div>
			<div class="card-body">
				${empty summary ? "No summary available." : summary}
			</div>
		</div>

		<!-- Education -->
		<div class="card mb-4">
			<div class="card-header bg-primary text-white">🔎 Education</div>
			<div class="card-body">
				${empty education ? "No education available." : education}
			</div>
		</div>

		<!-- Work -->
		<div class="card mb-4">
			<div class="card-header bg-primary text-white">🔎 Work Experience</div>
			<div class="card-body">
				${empty workExperience ? "No work experience available." : workExperience}
			</div>
		</div>

	</c:if>

</main>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>