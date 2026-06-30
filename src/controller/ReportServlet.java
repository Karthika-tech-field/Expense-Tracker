package controller;

import dao.ExpenseDAO;
import dao.IncomeDAO;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * ReportServlet.java - Prepares data for the Reports page
 * 
 * URL Mapping: /reports
 * 
 * Shows: Total Income, Total Expense, Balance, Monthly Income/Expense,
 * Highest Expense, Lowest Expense, Recent Transactions
 */
@WebServlet("/reports")
public class ReportServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private IncomeDAO incomeDAO = new IncomeDAO();
    private ExpenseDAO expenseDAO = new ExpenseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");
        int userId = user.getUserId();

        double totalIncome   = incomeDAO.getTotalIncome(userId);
        double totalExpense  = expenseDAO.getTotalExpense(userId);
        double balance        = totalIncome - totalExpense;
        double monthlyIncome   = incomeDAO.getMonthlyIncome(userId);
        double monthlyExpense  = expenseDAO.getMonthlyExpense(userId);
        double highestExpense   = expenseDAO.getHighestExpense(userId);
        double lowestExpense     = expenseDAO.getLowestExpense(userId);

        request.setAttribute("totalIncome", totalIncome);
        request.setAttribute("totalExpense", totalExpense);
        request.setAttribute("balance", balance);
        request.setAttribute("monthlyIncome", monthlyIncome);
        request.setAttribute("monthlyExpense", monthlyExpense);
        request.setAttribute("highestExpense", highestExpense);
        request.setAttribute("lowestExpense", lowestExpense);
        request.setAttribute("recentIncome", incomeDAO.getRecentIncome(userId));
        request.setAttribute("recentExpenses", expenseDAO.getRecentExpenses(userId));

        request.getRequestDispatcher("jsp/reports.jsp").forward(request, response);
    }
}
