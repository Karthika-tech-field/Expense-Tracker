package controller;

import dao.UserDAO;
import model.User;
import util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * LoginServlet.java - Handles user login
 * 
 * URL Mapping: /login
 * 
 * FLOW:
 * 1. User enters username & password on login.jsp
 * 2. Form submits (POST) to this servlet
 * 3. Servlet checks credentials via UserDAO
 * 4. If valid, creates a session and redirects to dashboard
 * 5. If invalid, shows error message on login page
 * 
 * SESSION MANAGEMENT:
 * We store the logged-in User object in the HttpSession.
 * This lets other servlets/JSPs check "is the user logged in?"
 * and "which user is logged in?" throughout the app.
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAO();

    /**
     * Handles GET requests - shows the login page.
     * If already logged in, redirect to dashboard.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false); // false = don't create new session
        if (session != null && session.getAttribute("user") != null) {
            // Already logged in - go straight to dashboard
            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        }

        request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
    }

    /**
     * Handles POST requests - processes the login form.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Basic validation
        if (ValidationUtil.isEmpty(username) || ValidationUtil.isEmpty(password)) {
            request.setAttribute("errorMessage", "Username and password are required.");
            request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
            return;
        }

        // Check credentials against database
        User user = userDAO.loginUser(username, password);

        if (user != null) {
            // Login successful - create a session
            HttpSession session = request.getSession(true); // true = create if doesn't exist
            session.setAttribute("user", user);              // Store entire user object
            session.setAttribute("userId", user.getUserId()); // Convenience attribute
            session.setMaxInactiveInterval(30 * 60);          // Session expires after 30 minutes idle

            // Redirect to dashboard (redirect, not forward, to avoid resubmission on refresh)
            response.sendRedirect(request.getContextPath() + "/dashboard");
        } else {
            // Login failed
            request.setAttribute("errorMessage", "Invalid username or password.");
            request.setAttribute("username", username); // Keep username filled in
            request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
        }
    }
}
