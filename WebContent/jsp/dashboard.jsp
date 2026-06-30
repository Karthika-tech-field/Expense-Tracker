<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%
    // Set which sidebar link should be highlighted as "active"
    request.setAttribute("currentPage", "dashboard");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Expense Tracker</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-icons/1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>

<!-- This page is normally reached via the /dashboard servlet which
     calculates totals. If accessed without data, defaults to 0. -->

<jsp:include page="topNavbar.jsp" />

<div class="app-layout">
    <jsp:include page="sidebar.jsp" />

    <div class="main-content fade-in">
        <h3 class="fw-bold mb-1">Welcome, <c:out value="${sessionScope.user.fullName}" />! &#128075;</h3>
        <p class="text-muted mb-4">Here's your financial overview</p>

        <!-- ============== SUMMARY CARDS ============== -->
        <div class="row">
            <div class="col-md-4">
                <div class="summary-card card-green">
                    <div class="d-flex justify-content-between">
                        <div>
                            <div class="card-label">Total Income</div>
                            <div class="card-amount">
                                &#8377;<fmt:formatNumber value="${totalIncome}" type="number" maxFractionDigits="2" />
                            </div>
                        </div>
                        <div class="card-icon">&#128181;</div>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="summary-card card-red">
                    <div class="d-flex justify-content-between">
                        <div>
                            <div class="card-label">Total Expense</div>
                            <div class="card-amount">
                                &#8377;<fmt:formatNumber value="${totalExpense}" type="number" maxFractionDigits="2" />
                            </div>
                        </div>
                        <div class="card-icon">&#128179;</div>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="summary-card card-blue">
                    <div class="d-flex justify-content-between">
                        <div>
                            <div class="card-label">Remaining Balance</div>
                            <div class="card-amount">
                                &#8377;<fmt:formatNumber value="${balance}" type="number" maxFractionDigits="2" />
                            </div>
                        </div>
                        <div class="card-icon">&#128176;</div>
                    </div>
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
                                    <tr><td colspan="4" class="text-center text-muted">No income records yet</td></tr>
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
                                    <tr><td colspan="4" class="text-center text-muted">No expense records yet</td></tr>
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
