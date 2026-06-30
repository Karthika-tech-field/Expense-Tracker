package controller;

import dao.ExpenseDAO;
import model.Expense;
import model.User;
import util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * ExpenseServlet.java - Handles all Expense operations
 * 
 * URL Mapping: /expense
 * 
 * Mirrors IncomeServlet's structure: one servlet, multiple actions
 * (add, edit, delete, list, search) controlled via "action" parameter.
 */
@WebServlet("/expense")
public class ExpenseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ExpenseDAO expenseDAO = new ExpenseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "delete":
                handleDelete(request, response);
                break;
            case "search":
                handleSearch(request, response);
                break;
            case "list":
            default:
                handleList(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("edit".equals(action)) {
            handleEdit(request, response);
        } else {
            handleAdd(request, response);
        }
    }

    private int getLoggedInUserId(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");
        return user.getUserId();
    }

    /**
     * Handle adding a new expense record.
     */
    private void handleAdd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = getLoggedInUserId(request);

        String title       = request.getParameter("title");
        String category    = request.getParameter("category");
        String amountStr     = request.getParameter("amount");
        String expenseDate    = request.getParameter("expenseDate");
        String description    = request.getParameter("description");

        StringBuilder errorMsg = new StringBuilder();
        if (ValidationUtil.isEmpty(title))           errorMsg.append("Title is required. ");
        if (ValidationUtil.isEmpty(category))        errorMsg.append("Category is required. ");
        if (!ValidationUtil.isValidAmount(amountStr)) errorMsg.append("Valid amount is required. ");
        if (ValidationUtil.isEmpty(expenseDate))     errorMsg.append("Date is required. ");

        if (errorMsg.length() > 0) {
            request.setAttribute("errorMessage", errorMsg.toString());
            request.getRequestDispatcher("jsp/addExpense.jsp").forward(request, response);
            return;
        }

        double amount = Double.parseDouble(amountStr);
        Expense expense = new Expense(userId, title, category, amount, expenseDate, description);

        boolean success = expenseDAO.addExpense(expense);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/jsp/expenseList.jsp?success=added");
        } else {
            request.setAttribute("errorMessage", "Failed to add expense. Please try again.");
            request.getRequestDispatcher("jsp/addExpense.jsp").forward(request, response);
        }
    }

    /**
     * Handle updating an existing expense record.
     */
    private void handleEdit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = getLoggedInUserId(request);

        int expenseId        = Integer.parseInt(request.getParameter("expenseId"));
        String title           = request.getParameter("title");
        String category        = request.getParameter("category");
        String amountStr         = request.getParameter("amount");
        String expenseDate         = request.getParameter("expenseDate");
        String description          = request.getParameter("description");

        StringBuilder errorMsg = new StringBuilder();
        if (ValidationUtil.isEmpty(title))           errorMsg.append("Title is required. ");
        if (ValidationUtil.isEmpty(category))        errorMsg.append("Category is required. ");
        if (!ValidationUtil.isValidAmount(amountStr)) errorMsg.append("Valid amount is required. ");
        if (ValidationUtil.isEmpty(expenseDate))     errorMsg.append("Date is required. ");

        if (errorMsg.length() > 0) {
            request.setAttribute("errorMessage", errorMsg.toString());
            response.sendRedirect(request.getContextPath() + "/jsp/editExpense.jsp?id=" + expenseId);
            return;
        }

        Expense expense = new Expense();
        expense.setExpenseId(expenseId);
        expense.setUserId(userId); // Security check
        expense.setTitle(title);
        expense.setCategory(category);
        expense.setAmount(Double.parseDouble(amountStr));
        expense.setExpenseDate(expenseDate);
        expense.setDescription(description);

        boolean success = expenseDAO.updateExpense(expense);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/jsp/expenseList.jsp?success=updated");
        } else {
            response.sendRedirect(request.getContextPath() + "/jsp/editExpense.jsp?id=" + expenseId + "&error=true");
        }
    }

    /**
     * Handle deleting an expense record.
     */
    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int userId = getLoggedInUserId(request);
        int expenseId = Integer.parseInt(request.getParameter("id"));

        boolean success = expenseDAO.deleteExpense(expenseId, userId);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/jsp/expenseList.jsp?success=deleted");
        } else {
            response.sendRedirect(request.getContextPath() + "/jsp/expenseList.jsp?error=true");
        }
    }

    /**
     * Handle listing all expense records.
     */
    private void handleList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = getLoggedInUserId(request);
        request.setAttribute("expenseList", expenseDAO.getAllExpenses(userId));
        request.getRequestDispatcher("jsp/expenseList.jsp").forward(request, response);
    }

    /**
     * Handle search/filter requests for expense.
     */
    private void handleSearch(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = getLoggedInUserId(request);

        String keyword  = request.getParameter("keyword");
        String category = request.getParameter("category");
        String fromDate  = request.getParameter("fromDate");
        String toDate    = request.getParameter("toDate");

        request.setAttribute("expenseList",
            expenseDAO.searchExpenses(userId, keyword, category, fromDate, toDate));

        request.setAttribute("keyword", keyword);
        request.setAttribute("category", category);
        request.setAttribute("fromDate", fromDate);
        request.setAttribute("toDate", toDate);

        request.getRequestDispatcher("jsp/expenseList.jsp").forward(request, response);
    }
}
