package controller;

import dao.UserDAO;
import model.User;
import util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * RegisterServlet.java - Handles new user registration
 * 
 * URL Mapping: /register
 * 
 * FLOW:
 * 1. User fills registration form on register.jsp
 * 2. Form submits (POST) to this servlet
 * 3. Servlet validates all fields
 * 4. If valid, saves user to database via UserDAO
 * 5. Redirects to login page with success message, or
 *    back to register page with error message
 */
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAO();

    /**
     * Handles GET requests - simply shows the registration page.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
    }

    /**
     * Handles POST requests - processes the registration form submission.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Step 1: Read form data sent from register.jsp
        String fullName        = request.getParameter("fullName");
        String email            = request.getParameter("email");
        String mobile           = request.getParameter("mobile");
        String username          = request.getParameter("username");
        String password          = request.getParameter("password");
        String confirmPassword   = request.getParameter("confirmPassword");

        // Step 2: Server-side validation (never trust client-side JS alone!)
        StringBuilder errorMsg = new StringBuilder();

        if (ValidationUtil.isEmpty(fullName)) {
            errorMsg.append("Full name is required. ");
        }
        if (!ValidationUtil.isValidEmail(email)) {
            errorMsg.append("Valid email is required. ");
        }
        if (!ValidationUtil.isValidMobile(mobile)) {
            errorMsg.append("Valid 10-digit mobile number is required. ");
        }
        if (!ValidationUtil.isValidUsername(username)) {
            errorMsg.append("Username must be 3-50 characters (letters, numbers, underscore). ");
        }
        if (!ValidationUtil.isValidPassword(password)) {
            errorMsg.append("Password must be at least 6 characters. ");
        }
        if (!ValidationUtil.passwordsMatch(password, confirmPassword)) {
            errorMsg.append("Passwords do not match. ");
        }

        // Step 3: Check for duplicate username/email in database
        if (errorMsg.length() == 0) {
            if (userDAO.isUsernameTaken(username)) {
                errorMsg.append("Username is already taken. ");
            }
            if (userDAO.isEmailTaken(email)) {
                errorMsg.append("Email is already registered. ");
            }
        }

        // Step 4: If there are validation errors, go back to register page
        if (errorMsg.length() > 0) {
            request.setAttribute("errorMessage", errorMsg.toString());
            // Keep entered values so user doesn't have to retype everything
            request.setAttribute("fullName", fullName);
            request.setAttribute("email", email);
            request.setAttribute("mobile", mobile);
            request.setAttribute("username", username);
            request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
            return;
        }

        // Step 5: All valid - create User object and save to database
        User newUser = new User(fullName, email, mobile, username, password);
        boolean success = userDAO.registerUser(newUser);

        if (success) {
            // Registration successful - redirect to login page with success message
            request.setAttribute("successMessage", "Registration successful! Please login.");
            request.getRequestDispatcher("jsp/login.jsp").forward(request, response);
        } else {
            // Database error occurred
            request.setAttribute("errorMessage", "Registration failed. Please try again.");
            request.getRequestDispatcher("jsp/register.jsp").forward(request, response);
        }
    }
}
