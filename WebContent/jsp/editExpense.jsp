<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="dao.ExpenseDAO" %>
<%@ page import="model.Expense" %>
<%@ page import="model.User" %>
<%
    request.setAttribute("currentPage", "expenseList");

    // Load the expense record to edit (small scriptlet, beginner-friendly)
    int expenseId = Integer.parseInt(request.getParameter("id"));
    User loggedInUser = (User) session.getAttribute("user");

    ExpenseDAO expenseDAO = new ExpenseDAO();
    Expense expense = expenseDAO.getExpenseById(expenseId);

    // Security check: ensure this record belongs to the logged-in user
    if (expense == null || expense.getUserId() != loggedInUser.getUserId()) {
        response.sendRedirect(request.getContextPath() + "/expense?action=list&error=true");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Expense - Expense Tracker</title>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap-icons/1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>

<jsp:include page="topNavbar.jsp" />

<div class="app-layout">
    <jsp:include page="sidebar.jsp" />

    <div class="main-content fade-in">
        <h3 class="fw-bold mb-4">Edit Expense</h3>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger alert-auto-hide"><c:out value="${errorMessage}" /></div>
        </c:if>
        <c:if test="${param.error == 'true'}">
            <div class="alert alert-danger alert-auto-hide">Failed to update expense. Please try again.</div>
        </c:if>

        <div class="panel" style="max-width: 600px;">
            <form action="${pageContext.request.contextPath}/expense" method="post" onsubmit="return validateTransactionForm()">
                <input type="hidden" name="action" value="edit">
                <input type="hidden" name="expenseId" value="<%= expense.getExpenseId() %>">

                <div class="mb-3">
                    <label class="form-label">Expense Title</label>
                    <input type="text" class="form-control" id="title" name="title"
                           value="<%= expense.getTitle() %>" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Category</label>
                    <select class="form-select" id="category" name="category" required>
                        <option value="Food"          <%= "Food".equals(expense.getCategory()) ? "selected" : "" %>>Food</option>
                        <option value="Travel"        <%= "Travel".equals(expense.getCategory()) ? "selected" : "" %>>Travel</option>
                        <option value="Shopping"      <%= "Shopping".equals(expense.getCategory()) ? "selected" : "" %>>Shopping</option>
                        <option value="Education"     <%= "Education".equals(expense.getCategory()) ? "selected" : "" %>>Education</option>
                        <option value="Medical"       <%= "Medical".equals(expense.getCategory()) ? "selected" : "" %>>Medical</option>
                        <option value="Entertainment" <%= "Entertainment".equals(expense.getCategory()) ? "selected" : "" %>>Entertainment</option>
                        <option value="Bills"         <%= "Bills".equals(expense.getCategory()) ? "selected" : "" %>>Bills</option>
                        <option value="Other"         <%= "Other".equals(expense.getCategory()) ? "selected" : "" %>>Other</option>
                    </select>
                </div>

                <div class="row">
                    <div class="col-6 mb-3">
                        <label class="form-label">Amount (&#8377;)</label>
                        <input type="number" step="0.01" min="0.01" class="form-control" id="amount" name="amount"
                               value="<%= expense.getAmount() %>" required>
                    </div>
                    <div class="col-6 mb-3">
                        <label class="form-label">Date</label>
                        <input type="date" class="form-control" id="transactionDate" name="expenseDate"
                               value="<%= expense.getExpenseDate() %>" required>
                    </div>
                </div>

                <div class="mb-3">
                    <label class="form-label">Description (optional)</label>
                    <textarea class="form-control" name="description" rows="3"><%= expense.getDescription() != null ? expense.getDescription() : "" %></textarea>
                </div>

                <button type="submit" class="btn btn-primary-custom px-4 fw-bold">
                    <i class="bi bi-check-circle"></i> Update Expense
                </button>
                <a href="${pageContext.request.contextPath}/expense?action=list" class="btn btn-outline-secondary">Cancel</a>
            </form>
        </div>
    </div>
</div>

<script src="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.2/js/bootstrap.bundle.min.js"></script>
<script src="${pageContext.request.contextPath}/js/validation.js"></script>
</body>
</html>
