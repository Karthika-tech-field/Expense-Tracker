<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%
    request.setAttribute("currentPage", "expenseList");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Expense List - Expense Tracker</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-icons/1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>

<jsp:include page="topNavbar.jsp" />

<div class="app-layout">
    <jsp:include page="sidebar.jsp" />

    <div class="main-content fade-in">
        <div class="d-flex justify-content-between align-items-center mb-4 flex-wrap gap-2">
            <h3 class="fw-bold mb-0">Expense History</h3>
            <a href="${pageContext.request.contextPath}/jsp/addExpense.jsp" class="btn btn-success-custom">
                <i class="bi bi-plus"></i> + Add Expense
            </a>
        </div>

        <c:if test="${param.success == 'added'}">
            <div class="alert alert-success alert-auto-hide">Expense added successfully!</div>
        </c:if>
        <c:if test="${param.success == 'updated'}">
            <div class="alert alert-success alert-auto-hide">Expense updated successfully!</div>
        </c:if>
        <c:if test="${param.success == 'deleted'}">
            <div class="alert alert-success alert-auto-hide">Expense deleted successfully!</div>
        </c:if>

        <!-- ============== SEARCH & FILTER PANEL ============== -->
        <div class="panel">
            <div class="panel-title">Search &amp; Filter</div>
            <form id="searchForm" action="${pageContext.request.contextPath}/expense" method="get" class="row g-2">
                <input type="hidden" name="action" value="search">

                <div class="col-md-3">
                    <input type="text" class="form-control" name="keyword" placeholder="Search title or notes..."
                           value="${keyword}">
                </div>
                <div class="col-md-2">
                    <select class="form-select" name="category">
                        <option value="">All Categories</option>
                        <option value="Food"          ${category == 'Food' ? 'selected' : ''}>Food</option>
                        <option value="Travel"        ${category == 'Travel' ? 'selected' : ''}>Travel</option>
                        <option value="Shopping"      ${category == 'Shopping' ? 'selected' : ''}>Shopping</option>
                        <option value="Education"     ${category == 'Education' ? 'selected' : ''}>Education</option>
                        <option value="Medical"       ${category == 'Medical' ? 'selected' : ''}>Medical</option>
                        <option value="Entertainment" ${category == 'Entertainment' ? 'selected' : ''}>Entertainment</option>
                        <option value="Bills"         ${category == 'Bills' ? 'selected' : ''}>Bills</option>
                        <option value="Other"         ${category == 'Other' ? 'selected' : ''}>Other</option>
                    </select>
                </div>
                <div class="col-md-2">
                    <input type="date" class="form-control" id="fromDate" name="fromDate" value="${fromDate}">
                </div>
                <div class="col-md-2">
                    <input type="date" class="form-control" id="toDate" name="toDate" value="${toDate}">
                </div>
                <div class="col-md-3 d-flex gap-1">
                    <button type="submit" class="btn btn-primary-custom flex-fill">Search</button>
                    <a href="${pageContext.request.contextPath}/expense?action=list" class="btn btn-outline-secondary">Reset</a>
                </div>
            </form>
            <div class="mt-2">
                <button type="button" class="btn btn-sm btn-outline-primary" onclick="setDateFilter('today')">Today</button>
                <button type="button" class="btn btn-sm btn-outline-primary" onclick="setDateFilter('week')">This Week</button>
                <button type="button" class="btn btn-sm btn-outline-primary" onclick="setDateFilter('month')">This Month</button>
            </div>
        </div>

        <!-- ============== EXPENSE TABLE ============== -->
        <div class="panel">
            <div class="table-responsive">
                <table class="table table-custom align-middle">
                    <thead>
                        <tr>
                            <th>Title</th><th>Category</th><th>Date</th><th>Amount</th><th>Description</th><th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="exp" items="${expenseList}">
                            <tr>
                                <td><c:out value="${exp.title}" /></td>
                                <td><span class="badge-expense"><c:out value="${exp.category}" /></span></td>
                                <td><c:out value="${exp.expenseDate}" /></td>
                                <td class="fw-bold text-danger">&#8377;<fmt:formatNumber value="${exp.amount}" maxFractionDigits="2"/></td>
                                <td class="text-muted small"><c:out value="${exp.description}" /></td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/jsp/editExpense.jsp?id=${exp.expenseId}"
                                       class="btn btn-sm btn-outline-primary">Edit</a>
                                    <a href="${pageContext.request.contextPath}/expense?action=delete&id=${exp.expenseId}"
                                       class="btn btn-sm btn-outline-danger"
                                       onclick="return confirmDelete('${exp.title}')">Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty expenseList}">
                            <tr><td colspan="6" class="text-center text-muted py-4">No expense records found.</td></tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/js/bootstrap.bundle.min.js"></script>
<script src="${pageContext.request.contextPath}/js/validation.js"></script>
</body>
</html>
