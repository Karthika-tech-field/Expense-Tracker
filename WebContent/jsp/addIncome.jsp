<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    request.setAttribute("currentPage", "addIncome");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Income - Expense Tracker</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-icons/1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>

<jsp:include page="topNavbar.jsp" />

<div class="app-layout">
    <jsp:include page="sidebar.jsp" />

    <div class="main-content fade-in">
        <h3 class="fw-bold mb-4">Add Income</h3>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger alert-auto-hide"><c:out value="${errorMessage}" /></div>
        </c:if>

        <div class="panel" style="max-width: 600px;">
            <!-- Form posts to IncomeServlet (action=add is default for POST) -->
            <form action="${pageContext.request.contextPath}/income" method="post" onsubmit="return validateTransactionForm()">
                <input type="hidden" name="action" value="add">

                <div class="mb-3">
                    <label class="form-label">Income Title</label>
                    <input type="text" class="form-control" id="title" name="title"
                           placeholder="e.g. Monthly Salary" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Category</label>
                    <select class="form-select" id="category" name="category" required>
                        <option value="">-- Select Category --</option>
                        <option value="Salary">Salary</option>
                        <option value="Business">Business</option>
                        <option value="Freelancing">Freelancing</option>
                        <option value="Gift">Gift</option>
                        <option value="Other">Other</option>
                    </select>
                </div>

                <div class="row">
                    <div class="col-6 mb-3">
                        <label class="form-label">Amount (&#8377;)</label>
                        <input type="number" step="0.01" min="0.01" class="form-control" id="amount" name="amount"
                               placeholder="0.00" required>
                    </div>
                    <div class="col-6 mb-3">
                        <label class="form-label">Date</label>
                        <input type="date" class="form-control" id="transactionDate" name="incomeDate" required>
                    </div>
                </div>

                <div class="mb-3">
                    <label class="form-label">Description (optional)</label>
                    <textarea class="form-control" name="description" rows="3" placeholder="Add any notes..."></textarea>
                </div>

                <button type="submit" class="btn btn-success-custom px-4 fw-bold">
                    <i class="bi bi-check-circle"></i> Save Income
                </button>
                <a href="${pageContext.request.contextPath}/income?action=list" class="btn btn-outline-secondary">Cancel</a>
            </form>
        </div>
    </div>
</div>

<script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/js/bootstrap.bundle.min.js"></script>
<script src="${pageContext.request.contextPath}/js/validation.js"></script>
</body>
</html>
