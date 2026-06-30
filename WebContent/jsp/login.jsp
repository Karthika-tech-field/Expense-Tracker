<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Expense Tracker</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-icons/1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>

<div class="auth-wrapper">
    <div class="auth-card">
        <h2>Welcome Back</h2>
        <p class="subtitle">Login to manage your expenses</p>

        <!-- Success message after registration -->
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success alert-auto-hide"><c:out value="${successMessage}" /></div>
        </c:if>

        <!-- Error message for invalid login -->
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger alert-auto-hide"><c:out value="${errorMessage}" /></div>
        </c:if>

        <!-- Session expired message (from AuthFilter redirect) -->
        <c:if test="${param.sessionExpired == 'true'}">
            <div class="alert alert-warning alert-auto-hide">Please login to continue.</div>
        </c:if>

        <!-- Logout confirmation message -->
        <c:if test="${param.logout == 'true'}">
            <div class="alert alert-info alert-auto-hide">You have been logged out successfully.</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/login" method="post" onsubmit="return validateLoginForm()">

            <div class="mb-3">
                <label class="form-label">Username</label>
                <input type="text" class="form-control" id="username" name="username"
                       value="${username}" placeholder="Enter your username" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" class="form-control" id="password" name="password"
                       placeholder="Enter your password" required>
            </div>

            <button type="submit" class="btn btn-primary-custom w-100 py-2 fw-bold mt-2">Login</button>
        </form>

        <p class="text-center mt-3 mb-0">
            Don't have an account?
            <a href="${pageContext.request.contextPath}/jsp/register.jsp">Register here</a>
        </p>

        <div class="text-center mt-2">
            <small class="text-muted">Demo login: username <strong>rahul</strong> / password <strong>password123</strong></small>
        </div>
    </div>
</div>

<script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/js/bootstrap.bundle.min.js"></script>
<script src="${pageContext.request.contextPath}/js/validation.js"></script>
</body>
</html>
