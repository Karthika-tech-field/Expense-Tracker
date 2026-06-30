package controller;

import dao.ExpenseDAO;
import dao.IncomeDAO;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * DashboardServlet.java - Prepares data for the dashboard page
 * 
 * URL Mapping: /dashboard
 * 
 * Calculates: Total Income, Total Expense, Balance, Recent Transactions
 * and forwards everything to dashboard.jsp for display.
 */
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private IncomeDAO incomeDAO = new IncomeDAO();
    private ExpenseDAO expenseDAO = new ExpenseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");
        int userId = user.getUserId();

        // Calculate summary totals
        double totalIncome  = incomeDAO.getTotalIncome(userId);
        double totalExpense = expenseDAO.getTotalExpense(userId);
        double balance       = totalIncome - totalExpense;

        // Pass data to JSP using request attributes
        request.setAttribute("totalIncome", totalIncome);
        request.setAttribute("totalExpense", totalExpense);
        request.setAttribute("balance", balance);
        request.setAttribute("recentIncome", incomeDAO.getRecentIncome(userId));
        request.setAttribute("recentExpenses", expenseDAO.getRecentExpenses(userId));

        request.getRequestDispatcher("jsp/dashboard.jsp").forward(request, response);
    }
}
