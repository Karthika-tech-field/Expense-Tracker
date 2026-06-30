<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    request.setAttribute("currentPage", "profile");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Profile - Expense Tracker</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-icons/1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>

<jsp:include page="topNavbar.jsp" />

<div class="app-layout">
    <jsp:include page="sidebar.jsp" />

    <div class="main-content fade-in">
        <h3 class="fw-bold mb-4">My Profile</h3>

        <c:if test="${not empty successMessage}">
            <div class="alert alert-success alert-auto-hide"><c:out value="${successMessage}" /></div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger alert-auto-hide"><c:out value="${errorMessage}" /></div>
        </c:if>

        <div class="panel" style="max-width: 600px;">
            <!-- Form posts to ProfileServlet (default action = update) -->
            <form action="${pageContext.request.contextPath}/profile" method="post">
                <input type="hidden" name="action" value="update">

                <div class="mb-3">
                    <label class="form-label">Full Name</label>
                    <input type="text" class="form-control" name="fullName"
                           value="${sessionScope.user.fullName}" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Email Address</label>
                    <input type="email" class="form-control" name="email"
                           value="${sessionScope.user.email}" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Mobile Number</label>
                    <input type="text" class="form-control" name="mobile"
                           value="${sessionScope.user.mobile}" maxlength="10" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Username</label>
                    <input type="text" class="form-control" value="${sessionScope.user.username}" disabled>
                    <small class="text-muted">Username cannot be changed.</small>
                </div>

                <button type="submit" class="btn btn-primary-custom px-4 fw-bold">
                    <i class="bi bi-check-circle"></i> Save Changes
                </button>
                <a href="${pageContext.request.contextPath}/jsp/changePassword.jsp" class="btn btn-outline-secondary">
                    Change Password
                </a>
            </form>
        </div>
    </div>
</div>

<script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/js/bootstrap.bundle.min.js"></script>
<script src="${pageContext.request.contextPath}/js/validation.js"></script>
</body>
</html>
