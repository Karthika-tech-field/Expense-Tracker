package controller;

import dao.UserDAO;
import model.User;
import util.ValidationUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * ProfileServlet.java - Handles user profile updates and password changes
 * 
 * URL Mapping: /profile
 * 
 * Actions:
 *   - action=update          -> Update full name, email, mobile
 *   - action=changePassword  -> Change password
 */
@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("changePassword".equals(action)) {
            handleChangePassword(request, response);
        } else {
            handleUpdateProfile(request, response);
        }
    }

    /**
     * Update the user's profile information (name, email, mobile).
     */
    private void handleUpdateProfile(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User sessionUser = (User) session.getAttribute("user");

        String fullName = request.getParameter("fullName");
        String email     = request.getParameter("email");
        String mobile    = request.getParameter("mobile");

        StringBuilder errorMsg = new StringBuilder();
        if (ValidationUtil.isEmpty(fullName))     errorMsg.append("Full name is required. ");
        if (!ValidationUtil.isValidEmail(email))  errorMsg.append("Valid email is required. ");
        if (!ValidationUtil.isValidMobile(mobile)) errorMsg.append("Valid mobile number is required. ");

        if (errorMsg.length() > 0) {
            request.setAttribute("errorMessage", errorMsg.toString());
            request.getRequestDispatcher("jsp/profile.jsp").forward(request, response);
            return;
        }

        sessionUser.setFullName(fullName);
        sessionUser.setEmail(email);
        sessionUser.setMobile(mobile);

        boolean success = userDAO.updateProfile(sessionUser);

        if (success) {
            // Update session with new data so it reflects immediately
            session.setAttribute("user", sessionUser);
            request.setAttribute("successMessage", "Profile updated successfully!");
        } else {
            request.setAttribute("errorMessage", "Failed to update profile.");
        }

        request.getRequestDispatcher("jsp/profile.jsp").forward(request, response);
    }

    /**
     * Change the user's password (requires old password verification).
     */
    private void handleChangePassword(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User sessionUser = (User) session.getAttribute("user");

        String oldPassword       = request.getParameter("oldPassword");
        String newPassword       = request.getParameter("newPassword");
        String confirmPassword   = request.getParameter("confirmPassword");

        StringBuilder errorMsg = new StringBuilder();
        if (ValidationUtil.isEmpty(oldPassword))            errorMsg.append("Current password is required. ");
        if (!ValidationUtil.isValidPassword(newPassword))   errorMsg.append("New password must be at least 6 characters. ");
        if (!ValidationUtil.passwordsMatch(newPassword, confirmPassword)) errorMsg.append("New passwords do not match. ");

        if (errorMsg.length() > 0) {
            request.setAttribute("errorMessage", errorMsg.toString());
            request.getRequestDispatcher("jsp/changePassword.jsp").forward(request, response);
            return;
        }

        boolean success = userDAO.changePassword(sessionUser.getUserId(), oldPassword, newPassword);

        if (success) {
            request.setAttribute("successMessage", "Password changed successfully!");
        } else {
            request.setAttribute("errorMessage", "Current password is incorrect.");
        }

        request.getRequestDispatcher("jsp/changePassword.jsp").forward(request, response);
    }
}
