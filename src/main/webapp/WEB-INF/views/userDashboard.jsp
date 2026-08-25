<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ page import="java.util.List, java.util.Set"%>
	<%@ page import="com.hiresense.entity.Job"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Dashboard | ${applicationScope.appName}</title>

<meta name="viewport" content="width=device-width, initial-scale=1">

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link href="${pageContext.request.contextPath}/css/style.css"
	rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css"
	rel="stylesheet">

<style>
.card:hover {
	transform: translateY(-5px);
	transition: 0.3s;
	box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.match-score {
	position: absolute;
	bottom: 10px;
	right: 10px;
	background: #0d6efd;
	color: white;
	font-size: 12px;
	padding: 3px 8px;
	border-radius: 10px;
}
</style>
</head>

<body class="d-flex flex-column min-vh-100">



<%
if (session == null || session.getAttribute("userId") == null) {
	response.sendRedirect(request.getContextPath() + "/login");
	return;
}
%>

<main class="container py-5 flex-fill">

<h2 class="mb-4">
	Welcome, <%=session.getAttribute("userName")%> 👋
</h2>

<!-- 🔍 FILTER -->
<form method="get"
	action="${pageContext.request.contextPath}/user/dashboard"
	class="mb-5">

<div class="row g-3">

<div class="col-md-3">
<input type="text" name="search" class="form-control"
	placeholder="Search..."
	value="${param.search}" />
</div>

<div class="col-md-2">
<input type="text" name="location" class="form-control"
	placeholder="Location"
	value="${param.location}" />
</div>

<div class="col-md-2">
<select name="experience" class="form-select">
<option value="">Any Experience</option>
<option value="Fresher">Fresher</option>
</select>
</div>

<div class="col-md-2">
<select name="packageLpa" class="form-select">
<option value="">Any Package</option>
<option value="1-2 Lacs P.A.">1-2 LPA</option>
</select>
</div>

<div class="col-md-2 d-flex gap-2">
<button type="submit" class="btn btn-primary flex-fill">Go</button>

<button type="button" class="btn bg-white text-dark flex-fill"
	data-bs-toggle="modal" data-bs-target="#resumeModal">
	<i class="bi bi-upload"></i> Resume
</button>
</div>

</div>
</form>

<!-- 💼 JOB CARDS -->
<div class="row g-4">

	<%
	List<Job> jobs = (List<Job>) request.getAttribute("jobs");
	Set<Integer> appliedJobIds = (Set<Integer>) request.getAttribute("appliedJobIds");

	if (jobs != null && !jobs.isEmpty()) {
	    for (Job job : jobs) {
	%>

	<div class="col-md-6 col-lg-4">
	<div class="card p-3 h-100 position-relative">

	<div class="card-body">

	<h5><%=job.getTitle()%></h5>

	<p><strong>Company:</strong> <%=job.getCompany()%></p>

	<p><strong>Location:</strong> <%=job.getLocation()%></p>

	<p><strong>Skills:</strong> <%=job.getRequiredSkills()%></p>

	<p><strong>Salary:</strong> <%=job.getSalary()%></p>

	<%
	if (appliedJobIds != null && appliedJobIds.contains(job.getId())) {
	%>

	<span class="badge bg-success">Applied</span>

	<%
	} else {
	%>

	<button class="btn btn-outline-primary btn-sm"
	        onclick="applyJob(<%=job.getId()%>)">
	    Apply
	</button>

	<%
	}
	%>

	</div>
	</div>
	</div>

	<%
	    }
	} else {
	%>

	<p>No jobs found</p>

	<%
	}
	%>

</div>

</main>



<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<!-- 🔥 APPLY FUNCTION -->
<script>
function applyJob(jobId){

	const form = document.createElement("form");
	form.method = "POST";
	form.action = "${pageContext.request.contextPath}/user/apply";

	const input = document.createElement("input");
	input.type = "hidden";
	input.name = "jobId";
	input.value = jobId;

	form.appendChild(input);
	document.body.appendChild(form);
	form.submit();
}
</script>

<!-- 🔥 RESUME UPLOAD -->
<div class="modal fade" id="resumeModal">
<div class="modal-dialog">
<form method="post"
	enctype="multipart/form-data"
	action="${pageContext.request.contextPath}/resume/upload"
	class="modal-content">

<div class="modal-body">
<input type="file" name="file" required>
</div>

<div class="modal-footer">
<button class="btn btn-success">Upload</button>
</div>

</form>
</div>
</div>

</body>
</html>