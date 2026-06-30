<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    request.setAttribute("currentPage", "changePassword");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Change Password - Expense Tracker</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-icons/1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>

<jsp:include page="topNavbar.jsp" />

<div class="app-layout">
    <jsp:include page="sidebar.jsp" />

    <div class="main-content fade-in">
        <h3 class="fw-bold mb-4">Change Password</h3>

        <c:if test="${not empty successMessage}">
            <div class="alert alert-success alert-auto-hide"><c:out value="${successMessage}" /></div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger alert-auto-hide"><c:out value="${errorMessage}" /></div>
        </c:if>

        <div class="panel" style="max-width: 500px;">
            <!-- Form posts to ProfileServlet with action=changePassword -->
            <form action="${pageContext.request.contextPath}/profile" method="post" onsubmit="return validatePasswordForm()">
                <input type="hidden" name="action" value="changePassword">

                <div class="mb-3">
                    <label class="form-label">Current Password</label>
                    <input type="password" class="form-control" id="oldPassword" name="oldPassword" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">New Password</label>
                    <input type="password" class="form-control" id="newPassword" name="newPassword"
                           placeholder="Min 6 characters" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Confirm New Password</label>
                    <input type="password" class="form-control" id="confirmPassword" name="confirmPassword" required>
                </div>

                <button type="submit" class="btn btn-primary-custom px-4 fw-bold">
                    <i class="bi bi-key"></i> Update Password
                </button>
            </form>
        </div>
    </div>
</div>

<script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/js/bootstrap.bundle.min.js"></script>
<script src="${pageContext.request.contextPath}/js/validation.js"></script>
</body>
</html>
