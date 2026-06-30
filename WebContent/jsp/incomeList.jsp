<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%
    request.setAttribute("currentPage", "incomeList");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Income List - Expense Tracker</title>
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
            <h3 class="fw-bold mb-0">Income History</h3>
            <a href="${pageContext.request.contextPath}/jsp/addIncome.jsp" class="btn btn-success-custom">
                <i class="bi bi-plus"></i> + Add Income
            </a>
        </div>

        <!-- Success / Error messages -->
        <c:if test="${param.success == 'added'}">
            <div class="alert alert-success alert-auto-hide">Income added successfully!</div>
        </c:if>
        <c:if test="${param.success == 'updated'}">
            <div class="alert alert-success alert-auto-hide">Income updated successfully!</div>
        </c:if>
        <c:if test="${param.success == 'deleted'}">
            <div class="alert alert-success alert-auto-hide">Income deleted successfully!</div>
        </c:if>

        <!-- ============== SEARCH & FILTER PANEL ============== -->
        <div class="panel">
            <div class="panel-title">Search &amp; Filter</div>
            <form id="searchForm" action="${pageContext.request.contextPath}/income" method="get" class="row g-2">
                <input type="hidden" name="action" value="search">

                <div class="col-md-3">
                    <input type="text" class="form-control" name="keyword" placeholder="Search title or notes..."
                           value="${keyword}">
                </div>
                <div class="col-md-2">
                    <select class="form-select" name="category">
                        <option value="">All Categories</option>
                        <option value="Salary"      ${category == 'Salary' ? 'selected' : ''}>Salary</option>
                        <option value="Business"    ${category == 'Business' ? 'selected' : ''}>Business</option>
                        <option value="Freelancing" ${category == 'Freelancing' ? 'selected' : ''}>Freelancing</option>
                        <option value="Gift"        ${category == 'Gift' ? 'selected' : ''}>Gift</option>
                        <option value="Other"       ${category == 'Other' ? 'selected' : ''}>Other</option>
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
                    <a href="${pageContext.request.contextPath}/income?action=list" class="btn btn-outline-secondary">Reset</a>
                </div>
            </form>
            <!-- Quick filter buttons -->
            <div class="mt-2">
                <button type="button" class="btn btn-sm btn-outline-primary" onclick="setDateFilter('today')">Today</button>
                <button type="button" class="btn btn-sm btn-outline-primary" onclick="setDateFilter('week')">This Week</button>
                <button type="button" class="btn btn-sm btn-outline-primary" onclick="setDateFilter('month')">This Month</button>
            </div>
        </div>

        <!-- ============== INCOME TABLE ============== -->
        <div class="panel">
            <div class="table-responsive">
                <table class="table table-custom align-middle">
                    <thead>
                        <tr>
                            <th>Title</th><th>Category</th><th>Date</th><th>Amount</th><th>Description</th><th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="inc" items="${incomeList}">
                            <tr>
                                <td><c:out value="${inc.title}" /></td>
                                <td><span class="badge-income"><c:out value="${inc.category}" /></span></td>
                                <td><c:out value="${inc.incomeDate}" /></td>
                                <td class="fw-bold text-success">&#8377;<fmt:formatNumber value="${inc.amount}" maxFractionDigits="2"/></td>
                                <td class="text-muted small"><c:out value="${inc.description}" /></td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/jsp/editIncome.jsp?id=${inc.incomeId}"
                                       class="btn btn-sm btn-outline-primary">Edit</a>
                                    <a href="${pageContext.request.contextPath}/income?action=delete&id=${inc.incomeId}"
                                       class="btn btn-sm btn-outline-danger"
                                       onclick="return confirmDelete('${inc.title}')">Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty incomeList}">
                            <tr><td colspan="6" class="text-center text-muted py-4">No income records found.</td></tr>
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
