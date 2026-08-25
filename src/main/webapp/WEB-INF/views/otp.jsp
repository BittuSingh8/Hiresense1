<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
<title>Enter OTP</title>

<meta name="viewport" content="width=device-width, initial-scale=1">

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>

<body>



<%
/* 🔐 Security check */
if (session.getAttribute("email") == null) {
    response.sendRedirect(request.getContextPath() + "/forgotPassword");
    return;
}
%>

<div class="d-flex justify-content-center align-items-center vh-100 bg-dark text-white">

    <div class="card p-4" style="width: 350px;">
        <h4 class="text-center mb-3">🔐 Enter OTP</h4>

        <form action="${pageContext.request.contextPath}/verify-otp" method="post">

            <input type="text" name="otp"
                   class="form-control mb-3"
                   placeholder="Enter OTP"
                   required>

            <button class="btn btn-primary w-100">Verify</button>
        </form>

        <!-- ❌ Error -->
        <c:if test="${param.error == '1'}">
            <div class="alert alert-danger mt-2 text-center">
                ❌ Invalid OTP
            </div>
        </c:if>

    </div>

</div>



<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>