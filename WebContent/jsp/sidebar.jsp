<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!--
    sidebar.jsp - Sidebar Navigation (included on all protected pages)
    
    The 'currentPage' request attribute (set by each page before including
    this file) determines which link gets the "active" highlight style.
-->
<div class="sidebar" id="appSidebar">
    <nav class="nav flex-column">
        <a class="nav-link ${currentPage == 'dashboard' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/dashboard">
            <i class="bi bi-speedometer2">&#128202;</i> Dashboard
        </a>
        <a class="nav-link ${currentPage == 'addIncome' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/jsp/addIncome.jsp">
            <i class="bi bi-plus-circle">&#10133;</i> Add Income
        </a>
        <a class="nav-link ${currentPage == 'incomeList' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/income?action=list">
            <i class="bi bi-cash-stack">&#128181;</i> Income List
        </a>
        <a class="nav-link ${currentPage == 'addExpense' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/jsp/addExpense.jsp">
            <i class="bi bi-dash-circle">&#10134;</i> Add Expense
        </a>
        <a class="nav-link ${currentPage == 'expenseList' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/expense?action=list">
            <i class="bi bi-receipt">&#128179;</i> Expense List
        </a>
        <a class="nav-link ${currentPage == 'reports' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/reports">
            <i class="bi bi-graph-up">&#128200;</i> Reports
        </a>
        <a class="nav-link ${currentPage == 'profile' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/jsp/profile.jsp">
            <i class="bi bi-person-circle">&#128100;</i> Profile
        </a>
        <a class="nav-link ${currentPage == 'changePassword' ? 'active' : ''}"
           href="${pageContext.request.contextPath}/jsp/changePassword.jsp">
            <i class="bi bi-key">&#128273;</i> Change Password
        </a>
        <a class="nav-link" href="${pageContext.request.contextPath}/logout">
            <i class="bi bi-box-arrow-right">&#8618;</i> Logout
        </a>
    </nav>
</div>
