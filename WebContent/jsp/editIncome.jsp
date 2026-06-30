<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="dao.IncomeDAO" %>
<%@ page import="model.Income" %>
<%@ page import="model.User" %>
<%
    request.setAttribute("currentPage", "incomeList");

    // ---- Load the income record to edit ----
    // (Beginner-friendly approach: small scriptlet calls the DAO directly
    //  to fetch one record. In a larger app this would be a servlet action.)
    int incomeId = Integer.parseInt(request.getParameter("id"));
    User loggedInUser = (User) session.getAttribute("user");

    IncomeDAO incomeDAO = new IncomeDAO();
    Income income = incomeDAO.getIncomeById(incomeId);

    // Security check: make sure this income record belongs to the logged-in user
    if (income == null || income.getUserId() != loggedInUser.getUserId()) {
        response.sendRedirect(request.getContextPath() + "/income?action=list&error=true");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Income - Expense Tracker</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-icons/1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>

<jsp:include page="topNavbar.jsp" />

<div class="app-layout">
    <jsp:include page="sidebar.jsp" />

    <div class="main-content fade-in">
        <h3 class="fw-bold mb-4">Edit Income</h3>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger alert-auto-hide"><c:out value="${errorMessage}" /></div>
        </c:if>
        <c:if test="${param.error == 'true'}">
            <div class="alert alert-danger alert-auto-hide">Failed to update income. Please try again.</div>
        </c:if>

        <div class="panel" style="max-width: 600px;">
            <form action="${pageContext.request.contextPath}/income" method="post" onsubmit="return validateTransactionForm()">
                <input type="hidden" name="action" value="edit">
                <input type="hidden" name="incomeId" value="<%= income.getIncomeId() %>">

                <div class="mb-3">
                    <label class="form-label">Income Title</label>
                    <input type="text" class="form-control" id="title" name="title"
                           value="<%= income.getTitle() %>" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Category</label>
                    <select class="form-select" id="category" name="category" required>
                        <option value="Salary"      <%= "Salary".equals(income.getCategory()) ? "selected" : "" %>>Salary</option>
                        <option value="Business"    <%= "Business".equals(income.getCategory()) ? "selected" : "" %>>Business</option>
                        <option value="Freelancing" <%= "Freelancing".equals(income.getCategory()) ? "selected" : "" %>>Freelancing</option>
                        <option value="Gift"        <%= "Gift".equals(income.getCategory()) ? "selected" : "" %>>Gift</option>
                        <option value="Other"       <%= "Other".equals(income.getCategory()) ? "selected" : "" %>>Other</option>
                    </select>
                </div>

                <div class="row">
                    <div class="col-6 mb-3">
                        <label class="form-label">Amount (&#8377;)</label>
                        <input type="number" step="0.01" min="0.01" class="form-control" id="amount" name="amount"
                               value="<%= income.getAmount() %>" required>
                    </div>
                    <div class="col-6 mb-3">
                        <label class="form-label">Date</label>
                        <input type="date" class="form-control" id="transactionDate" name="incomeDate"
                               value="<%= income.getIncomeDate() %>" required>
                    </div>
                </div>

                <div class="mb-3">
                    <label class="form-label">Description (optional)</label>
                    <textarea class="form-control" name="description" rows="3"><%= income.getDescription() != null ? income.getDescription() : "" %></textarea>
                </div>

                <button type="submit" class="btn btn-primary-custom px-4 fw-bold">
                    <i class="bi bi-check-circle"></i> Update Income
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
