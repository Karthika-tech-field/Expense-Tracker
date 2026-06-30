package dao;

import model.User;
import util.DBConnection;

import java.sql.*;

/**
 * UserDAO.java - Data Access Object for User operations
 * 
 * DAO = Data Access Object
 * A DAO class handles all database operations for one type of object.
 * 
 * WHY USE DAO? (Beginner Explanation):
 * - Separates database code from business logic
 * - If you change the database, only update the DAO
 * - Servlets just call DAO methods - no SQL in servlets!
 * 
 * This class handles: Registration, Login, Profile Update, Password Change
 */
public class UserDAO {

    /**
     * Register a new user in the database.
     * 
     * @param user  User object with all details filled in
     * @return true if registration was successful, false otherwise
     */
    public boolean registerUser(User user) {
        // SQL query using ? as placeholders (prevents SQL injection)
        String sql = "INSERT INTO users (full_name, email, mobile, username, password) VALUES (?, ?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn  = DBConnection.getConnection();          // Get DB connection
            pstmt = conn.prepareStatement(sql);            // Prepare the SQL

            // Set values for each ? placeholder (index starts at 1)
            pstmt.setString(1, user.getFullName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getMobile());
            pstmt.setString(4, user.getUsername());
            pstmt.setString(5, user.getPassword());        // Store as-is (hash in production)

            int rowsAffected = pstmt.executeUpdate();      // Execute INSERT
            return rowsAffected > 0;                       // True if at least 1 row inserted

        } catch (SQLException e) {
            System.err.println("Error registering user: " + e.getMessage());
            return false;
        } finally {
            // Always close resources in finally block
            closeResources(pstmt, conn);
        }
    }

    /**
     * Validate login credentials.
     * 
     * @param username  entered username
     * @param password  entered password
     * @return User object if login successful, null if not found
     */
    public User loginUser(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);

            rs = pstmt.executeQuery();   // Execute SELECT query

            if (rs.next()) {
                // User found - build User object from result
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setMobile(rs.getString("mobile"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                return user;
            }

        } catch (SQLException e) {
            System.err.println("Error during login: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return null; // Login failed - username or password wrong
    }

    /**
     * Check if a username already exists (for registration validation).
     * 
     * @param username  username to check
     * @return true if username is taken, false if available
     */
    public boolean isUsernameTaken(String username) {
        String sql = "SELECT user_id FROM users WHERE username = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            rs = pstmt.executeQuery();
            return rs.next(); // true if any row found

        } catch (SQLException e) {
            System.err.println("Error checking username: " + e.getMessage());
            return false;
        } finally {
            closeResources(rs, pstmt, conn);
        }
    }

    /**
     * Check if an email already exists.
     * 
     * @param email  email to check
     * @return true if email is taken
     */
    public boolean isEmailTaken(String email) {
        String sql = "SELECT user_id FROM users WHERE email = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, email);
            rs = pstmt.executeQuery();
            return rs.next();

        } catch (SQLException e) {
            System.err.println("Error checking email: " + e.getMessage());
            return false;
        } finally {
            closeResources(rs, pstmt, conn);
        }
    }

    /**
     * Get user by their ID (for profile page).
     * 
     * @param userId  the user's ID
     * @return User object or null
     */
    public User getUserById(int userId) {
        String sql = "SELECT * FROM users WHERE user_id = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setMobile(rs.getString("mobile"));
                user.setUsername(rs.getString("username"));
                return user;
            }

        } catch (SQLException e) {
            System.err.println("Error getting user by ID: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return null;
    }

    /**
     * Update user profile (name, email, mobile).
     * 
     * @param user  User object with updated details
     * @return true if update was successful
     */
    public boolean updateProfile(User user) {
        String sql = "UPDATE users SET full_name = ?, email = ?, mobile = ? WHERE user_id = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getFullName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getMobile());
            pstmt.setInt(4, user.getUserId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error updating profile: " + e.getMessage());
            return false;
        } finally {
            closeResources(pstmt, conn);
        }
    }

    /**
     * Change user password after verifying old password.
     * 
     * @param userId       the user's ID
     * @param oldPassword  current password to verify
     * @param newPassword  new password to set
     * @return true if change was successful
     */
    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        // First, verify the old password is correct
        String verifySql = "SELECT user_id FROM users WHERE user_id = ? AND password = ?";
        String updateSql = "UPDATE users SET password = ? WHERE user_id = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            // Step 1: Verify old password
            pstmt = conn.prepareStatement(verifySql);
            pstmt.setInt(1, userId);
            pstmt.setString(2, oldPassword);
            rs = pstmt.executeQuery();

            if (!rs.next()) {
                return false; // Old password is wrong
            }

            rs.close();
            pstmt.close();

            // Step 2: Update to new password
            pstmt = conn.prepareStatement(updateSql);
            pstmt.setString(1, newPassword);
            pstmt.setInt(2, userId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error changing password: " + e.getMessage());
            return false;
        } finally {
            closeResources(rs, pstmt, conn);
        }
    }

    // ===================== HELPER METHODS =====================

    /** Close ResultSet, PreparedStatement, and Connection */
    private void closeResources(ResultSet rs, PreparedStatement pstmt, Connection conn) {
        try { if (rs    != null) rs.close();    } catch (SQLException e) {}
        try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        DBConnection.closeConnection(conn);
    }

    /** Close PreparedStatement and Connection (when no ResultSet) */
    private void closeResources(PreparedStatement pstmt, Connection conn) {
        try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        DBConnection.closeConnection(conn);
    }
}
