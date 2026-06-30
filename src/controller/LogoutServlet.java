package controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * LogoutServlet.java - Handles user logout
 * 
 * URL Mapping: /logout
 * 
 * Destroys the user's session, removing all session data,
 * then redirects to the login page. This protects against
 * unauthorized access after logout (logout protection).
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate(); // Destroys all session data - user must login again
        }

        // Redirect to login page with a logout message
        response.sendRedirect(request.getContextPath() + "/jsp/login.jsp?logout=true");
    }

    // Logout should also work via POST (e.g., from a logout button form)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
