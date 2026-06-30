package controller;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * AuthFilter.java - Security Filter for Logout/Login Protection
 * 
 * A Servlet Filter runs BEFORE the request reaches a JSP or Servlet.
 * This filter checks if the user is logged in (has a valid session)
 * before allowing access to protected pages like dashboard, income, expense, etc.
 * 
 * WHY THIS MATTERS (Beginner Explanation):
 * Without this filter, anyone could type the dashboard URL directly
 * in their browser and see it WITHOUT logging in. This filter blocks that.
 * 
 * Protected pages: dashboard, addIncome, incomeList, addExpense,
 * expenseList, reports, profile, changePassword
 */
@WebFilter(urlPatterns = {
    "/jsp/dashboard.jsp",
    "/jsp/addIncome.jsp",
    "/jsp/incomeList.jsp",
    "/jsp/editIncome.jsp",
    "/jsp/addExpense.jsp",
    "/jsp/expenseList.jsp",
    "/jsp/editExpense.jsp",
    "/jsp/reports.jsp",
    "/jsp/profile.jsp",
    "/jsp/changePassword.jsp",
    "/dashboard",
    "/income",
    "/expense",
    "/reports",
    "/profile"
})
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // No initialization needed
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest request   = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        // Get existing session (don't create a new one)
        HttpSession session = request.getSession(false);

        // Check if user is logged in
        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);

        if (isLoggedIn) {
            // User is authenticated - allow request to continue
            chain.doFilter(req, res);
        } else {
            // User is NOT authenticated - redirect to login page
            response.sendRedirect(request.getContextPath() + "/jsp/login.jsp?sessionExpired=true");
        }
    }

    @Override
    public void destroy() {
        // No cleanup needed
    }
}
