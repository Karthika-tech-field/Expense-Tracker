package controller;

import dao.IncomeDAO;
import model.Income;
import model.User;
import util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * IncomeServlet.java - Handles all Income operations
 * 
 * URL Mapping: /income
 * 
 * This single servlet handles multiple actions using an "action" parameter:
 *   - action=add     -> Add new income
 *   - action=edit     -> Update existing income
 *   - action=delete   -> Delete income
 *   - action=list     -> Show all income (default)
 *   - action=search   -> Search/filter income
 * 
 * This pattern (one servlet, multiple actions) is common in beginner
 * Java web projects and keeps related code together.
 */
@WebServlet("/income")
public class IncomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private IncomeDAO incomeDAO = new IncomeDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // GET requests are used for: list, search, delete, edit-form-load
        String action = request.getParameter("action");

        if (action == null) action = "list"; // Default action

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
        // POST requests are used for: add, edit (form submissions)
        String action = request.getParameter("action");

        if ("edit".equals(action)) {
            handleEdit(request, response);
        } else {
            handleAdd(request, response); // default POST action = add
        }
    }

    /**
     * Get the currently logged-in user's ID from the session.
     */
    private int getLoggedInUserId(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");
        return user.getUserId();
    }

    /**
     * Handle adding a new income record.
     */
    private void handleAdd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = getLoggedInUserId(request);

        String title       = request.getParameter("title");
        String category    = request.getParameter("category");
        String amountStr    = request.getParameter("amount");
        String incomeDate    = request.getParameter("incomeDate");
        String description   = request.getParameter("description");

        // Server-side validation
        StringBuilder errorMsg = new StringBuilder();
        if (ValidationUtil.isEmpty(title))          errorMsg.append("Title is required. ");
        if (ValidationUtil.isEmpty(category))       errorMsg.append("Category is required. ");
        if (!ValidationUtil.isValidAmount(amountStr)) errorMsg.append("Valid amount is required. ");
        if (ValidationUtil.isEmpty(incomeDate))     errorMsg.append("Date is required. ");

        if (errorMsg.length() > 0) {
            request.setAttribute("errorMessage", errorMsg.toString());
            request.getRequestDispatcher("jsp/addIncome.jsp").forward(request, response);
            return;
        }

        double amount = Double.parseDouble(amountStr);
        Income income = new Income(userId, title, category, amount, incomeDate, description);

        boolean success = incomeDAO.addIncome(income);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/jsp/incomeList.jsp?success=added");
        } else {
            request.setAttribute("errorMessage", "Failed to add income. Please try again.");
            request.getRequestDispatcher("jsp/addIncome.jsp").forward(request, response);
        }
    }

    /**
     * Handle updating an existing income record.
     */
    private void handleEdit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = getLoggedInUserId(request);

        int incomeId        = Integer.parseInt(request.getParameter("incomeId"));
        String title         = request.getParameter("title");
        String category      = request.getParameter("category");
        String amountStr      = request.getParameter("amount");
        String incomeDate      = request.getParameter("incomeDate");
        String description     = request.getParameter("description");

        StringBuilder errorMsg = new StringBuilder();
        if (ValidationUtil.isEmpty(title))          errorMsg.append("Title is required. ");
        if (ValidationUtil.isEmpty(category))       errorMsg.append("Category is required. ");
        if (!ValidationUtil.isValidAmount(amountStr)) errorMsg.append("Valid amount is required. ");
        if (ValidationUtil.isEmpty(incomeDate))     errorMsg.append("Date is required. ");

        if (errorMsg.length() > 0) {
            request.setAttribute("errorMessage", errorMsg.toString());
            response.sendRedirect(request.getContextPath() + "/jsp/editIncome.jsp?id=" + incomeId);
            return;
        }

        Income income = new Income();
        income.setIncomeId(incomeId);
        income.setUserId(userId); // Security: ensures users can only edit their own records
        income.setTitle(title);
        income.setCategory(category);
        income.setAmount(Double.parseDouble(amountStr));
        income.setIncomeDate(incomeDate);
        income.setDescription(description);

        boolean success = incomeDAO.updateIncome(income);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/jsp/incomeList.jsp?success=updated");
        } else {
            response.sendRedirect(request.getContextPath() + "/jsp/editIncome.jsp?id=" + incomeId + "&error=true");
        }
    }

    /**
     * Handle deleting an income record.
     */
    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int userId = getLoggedInUserId(request);
        int incomeId = Integer.parseInt(request.getParameter("id"));

        boolean success = incomeDAO.deleteIncome(incomeId, userId);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/jsp/incomeList.jsp?success=deleted");
        } else {
            response.sendRedirect(request.getContextPath() + "/jsp/incomeList.jsp?error=true");
        }
    }

    /**
     * Handle listing all income records (with optional search/filter).
     */
    private void handleList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = getLoggedInUserId(request);
        request.setAttribute("incomeList", incomeDAO.getAllIncome(userId));
        request.getRequestDispatcher("jsp/incomeList.jsp").forward(request, response);
    }

    /**
     * Handle search/filter requests for income.
     */
    private void handleSearch(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = getLoggedInUserId(request);

        String keyword  = request.getParameter("keyword");
        String category = request.getParameter("category");
        String fromDate  = request.getParameter("fromDate");
        String toDate    = request.getParameter("toDate");

        request.setAttribute("incomeList",
            incomeDAO.searchIncome(userId, keyword, category, fromDate, toDate));

        // Keep search field values filled in
        request.setAttribute("keyword", keyword);
        request.setAttribute("category", category);
        request.setAttribute("fromDate", fromDate);
        request.setAttribute("toDate", toDate);

        request.getRequestDispatcher("jsp/incomeList.jsp").forward(request, response);
    }
}
