<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Expense Tracker</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-icons/1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>
<div class="auth-wrapper">
    <div class="auth-card text-center">
        <h1 class="display-1 fw-bold text-primary">Oops!</h1>
        <h4 class="mb-3">Something went wrong</h4>
        <p class="text-muted">The page you're looking for doesn't exist or an error occurred.</p>
        <a href="${pageContext.request.contextPath}/index.html" class="btn btn-primary-custom mt-2">Go to Home</a>
    </div>
</div>
</body>
</html>
