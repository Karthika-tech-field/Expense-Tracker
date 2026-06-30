<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!--
    topNavbar.jsp - Top Navigation Bar (included on all protected pages)
    Shows: App brand, sidebar toggle button, logged-in user's name, logout link
-->
<div class="top-navbar">
    <div class="d-flex align-items-center gap-3">
        <button id="sidebarToggle" title="Toggle Menu"><i class="bi bi-list"></i>&#9776;</button>
        <span class="brand"><i class="bi bi-wallet2"></i>&#128176; Expense Tracker</span>
    </div>
    <div class="d-flex align-items-center gap-3">
        <span class="text-muted d-none d-sm-inline">
            Welcome, <strong><c:out value="${sessionScope.user.fullName}" /></strong>
        </span>
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-sm btn-outline-danger">
            Logout
        </a>
    </div>
</div>
