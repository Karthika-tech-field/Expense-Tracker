<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%
    request.setAttribute("currentPage", "reports");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Reports - Expense Tracker</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-icons/1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>

<jsp:include page="topNavbar.jsp" />

<div class="app-layout">
    <jsp:include page="sidebar.jsp" />

    <div class="main-content fade-in">
        <h3 class="fw-bold mb-4">Financial Reports</h3>

        <!-- ============== OVERALL SUMMARY CARDS ============== -->
        <div class="row">
            <div class="col-md-4">
                <div class="summary-card card-green">
                    <div class="card-label">Total Income</div>
                    <div class="card-amount">&#8377;<fmt:formatNumber value="${totalIncome}" maxFractionDigits="2"/></div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="summary-card card-red">
                    <div class="card-label">Total Expense</div>
                    <div class="card-amount">&#8377;<fmt:formatNumber value="${totalExpense}" maxFractionDigits="2"/></div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="summary-card card-blue">
                    <div class="card-label">Balance</div>
                    <div class="card-amount">&#8377;<fmt:formatNumber value="${balance}" maxFractionDigits="2"/></div>
                </div>
            </div>
        </div>

        <!-- ============== MONTHLY SUMMARY ============== -->
        <div class="panel">
            <div class="panel-title">This Month's Summary</div>
            <div class="row text-center">
                <div class="col-md-6 border-end">
                    <p class="text-muted mb-1">Monthly Income</p>
                    <h4 class="text-success fw-bold">&#8377;<fmt:formatNumber value="${monthlyIncome}" maxFractionDigits="2"/></h4>
                </div>
                <div class="col-md-6">
                    <p class="text-muted mb-1">Monthly Expense</p>
                    <h4 class="text-danger fw-bold">&#8377;<fmt:formatNumber value="${monthlyExpense}" maxFractionDigits="2"/></h4>
                </div>
            </div>
        </div>

        <!-- ============== HIGHEST / LOWEST EXPENSE ============== -->
        <div class="panel">
            <div class="panel-title">Expense Insights</div>
            <div class="row text-center">
                <div class="col-md-6 border-end">
                    <p class="text-muted mb-1">Highest Expense</p>
                    <h4 class="text-danger fw-bold">&#8377;<fmt:formatNumber value="${highestExpense}" maxFractionDigits="2"/></h4>
                </div>
                <div class="col-md-6">
                    <p class="text-muted mb-1">Lowest Expense</p>
                    <h4 class="text-success fw-bold">&#8377;<fmt:formatNumber value="${lowestExpense}" maxFractionDigits="2"/></h4>
                </div>
            </div>
        </div>

        <!-- ============== RECENT TRANSACTIONS ============== -->
        <div class="row">
            <div class="col-lg-6">
                <div class="panel">
                    <div class="panel-title">Recent Income</div>
                    <div class="table-responsive">
                        <table class="table table-custom">
                            <thead><tr><th>Title</th><th>Category</th><th>Date</th><th>Amount</th></tr></thead>
                            <tbody>
                                <c:forEach var="inc" items="${recentIncome}">
                                    <tr>
                                        <td><c:out value="${inc.title}" /></td>
                                        <td><span class="badge-income"><c:out value="${inc.category}" /></span></td>
                                        <td><c:out value="${inc.incomeDate}" /></td>
                                        <td class="fw-bold text-success">&#8377;<fmt:formatNumber value="${inc.amount}" maxFractionDigits="2"/></td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty recentIncome}">
                                    <tr><td colspan="4" class="text-center text-muted">No records</td></tr>
                                </c:if>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
            <div class="col-lg-6">
                <div class="panel">
                    <div class="panel-title">Recent Expenses</div>
                    <div class="table-responsive">
                        <table class="table table-custom">
                            <thead><tr><th>Title</th><th>Category</th><th>Date</th><th>Amount</th></tr></thead>
                            <tbody>
                                <c:forEach var="exp" items="${recentExpenses}">
                                    <tr>
                                        <td><c:out value="${exp.title}" /></td>
                                        <td><span class="badge-expense"><c:out value="${exp.category}" /></span></td>
                                        <td><c:out value="${exp.expenseDate}" /></td>
                                        <td class="fw-bold text-danger">&#8377;<fmt:formatNumber value="${exp.amount}" maxFractionDigits="2"/></td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty recentExpenses}">
                                    <tr><td colspan="4" class="text-center text-muted">No records</td></tr>
                                </c:if>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/js/bootstrap.bundle.min.js"></script>
<script src="${pageContext.request.contextPath}/js/validation.js"></script>
</body>
</html>
