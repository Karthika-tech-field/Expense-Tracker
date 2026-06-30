package dao;

import model.Income;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * IncomeDAO.java - Data Access Object for Income operations
 * 
 * Handles all database operations related to income:
 * - Add income (INSERT)
 * - Get all income for a user (SELECT)
 * - Get income by ID (SELECT)
 * - Update income (UPDATE)
 * - Delete income (DELETE)
 * - Summary totals for dashboard and reports
 */
public class IncomeDAO {

    /**
     * Add a new income record to the database.
     * 
     * @param income  Income object with all details
     * @return true if insertion was successful
     */
    public boolean addIncome(Income income) {
        String sql = "INSERT INTO income (user_id, title, category, amount, income_date, description) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);

            pstmt.setInt(1, income.getUserId());
            pstmt.setString(2, income.getTitle());
            pstmt.setString(3, income.getCategory());
            pstmt.setDouble(4, income.getAmount());
            pstmt.setString(5, income.getIncomeDate());
            pstmt.setString(6, income.getDescription());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error adding income: " + e.getMessage());
            return false;
        } finally {
            closeResources(pstmt, conn);
        }
    }

    /**
     * Get all income records for a specific user, sorted by date (newest first).
     * 
     * @param userId  the logged-in user's ID
     * @return List of Income objects
     */
    public List<Income> getAllIncome(int userId) {
        List<Income> list = new ArrayList<>();
        String sql = "SELECT * FROM income WHERE user_id = ? ORDER BY income_date DESC";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();

            // Loop through each row and create an Income object
            while (rs.next()) {
                Income income = mapResultSetToIncome(rs);
                list.add(income);
            }

        } catch (SQLException e) {
            System.err.println("Error getting all income: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return list;
    }

    /**
     * Get a single income record by its ID (for edit page).
     * 
     * @param incomeId  the income record's ID
     * @return Income object or null if not found
     */
    public Income getIncomeById(int incomeId) {
        String sql = "SELECT * FROM income WHERE income_id = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, incomeId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToIncome(rs);
            }

        } catch (SQLException e) {
            System.err.println("Error getting income by ID: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return null;
    }

    /**
     * Update an existing income record.
     * 
     * @param income  Income object with updated values (incomeId must be set)
     * @return true if update was successful
     */
    public boolean updateIncome(Income income) {
        String sql = "UPDATE income SET title=?, category=?, amount=?, income_date=?, description=? "
                   + "WHERE income_id=? AND user_id=?";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, income.getTitle());
            pstmt.setString(2, income.getCategory());
            pstmt.setDouble(3, income.getAmount());
            pstmt.setString(4, income.getIncomeDate());
            pstmt.setString(5, income.getDescription());
            pstmt.setInt(6, income.getIncomeId());
            pstmt.setInt(7, income.getUserId()); // Security: ensure user owns this record

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error updating income: " + e.getMessage());
            return false;
        } finally {
            closeResources(pstmt, conn);
        }
    }

    /**
     * Delete an income record.
     * userId is included for security (users can only delete their own records).
     * 
     * @param incomeId  ID of the income to delete
     * @param userId    ID of the logged-in user (security check)
     * @return true if deletion was successful
     */
    public boolean deleteIncome(int incomeId, int userId) {
        String sql = "DELETE FROM income WHERE income_id = ? AND user_id = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, incomeId);
            pstmt.setInt(2, userId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting income: " + e.getMessage());
            return false;
        } finally {
            closeResources(pstmt, conn);
        }
    }

    /**
     * Get total income sum for a user (used on dashboard).
     * 
     * @param userId  the user's ID
     * @return total income amount (0.0 if no records)
     */
    public double getTotalIncome(int userId) {
        String sql = "SELECT COALESCE(SUM(amount), 0) AS total FROM income WHERE user_id = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("total");
            }

        } catch (SQLException e) {
            System.err.println("Error getting total income: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return 0.0;
    }

    /**
     * Get total income for the current month.
     * 
     * @param userId  the user's ID
     * @return monthly income total
     */
    public double getMonthlyIncome(int userId) {
        // YEAR() and MONTH() are MySQL functions to extract year/month from a date
        String sql = "SELECT COALESCE(SUM(amount), 0) AS total FROM income "
                   + "WHERE user_id = ? AND YEAR(income_date) = YEAR(CURDATE()) "
                   + "AND MONTH(income_date) = MONTH(CURDATE())";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("total");
            }

        } catch (SQLException e) {
            System.err.println("Error getting monthly income: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return 0.0;
    }

    /**
     * Search income records by keyword, category, or date range.
     * 
     * @param userId    user's ID
     * @param keyword   search text (searches title and description)
     * @param category  filter by category (empty string = all categories)
     * @param fromDate  start date (empty = no start filter)
     * @param toDate    end date (empty = no end filter)
     * @return List of matching Income records
     */
    public List<Income> searchIncome(int userId, String keyword, String category,
                                     String fromDate, String toDate) {
        List<Income> list = new ArrayList<>();

        // Build a dynamic SQL query based on provided filters
        StringBuilder sql = new StringBuilder(
            "SELECT * FROM income WHERE user_id = ? ");

        List<Object> params = new ArrayList<>();
        params.add(userId);

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append("AND (title LIKE ? OR description LIKE ?) ");
            params.add("%" + keyword + "%");
            params.add("%" + keyword + "%");
        }

        if (category != null && !category.trim().isEmpty()) {
            sql.append("AND category = ? ");
            params.add(category);
        }

        if (fromDate != null && !fromDate.trim().isEmpty()) {
            sql.append("AND income_date >= ? ");
            params.add(fromDate);
        }

        if (toDate != null && !toDate.trim().isEmpty()) {
            sql.append("AND income_date <= ? ");
            params.add(toDate);
        }

        sql.append("ORDER BY income_date DESC");

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql.toString());

            // Set all parameters dynamically
            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToIncome(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error searching income: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return list;
    }

    /**
     * Get the 5 most recent income records (for dashboard).
     */
    public List<Income> getRecentIncome(int userId) {
        List<Income> list = new ArrayList<>();
        String sql = "SELECT * FROM income WHERE user_id = ? ORDER BY income_date DESC LIMIT 5";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToIncome(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error getting recent income: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return list;
    }

    // ===================== HELPER METHODS =====================

    /**
     * Convert a database ResultSet row into an Income object.
     * This avoids repeating the same code in every method.
     */
    private Income mapResultSetToIncome(ResultSet rs) throws SQLException {
        Income income = new Income();
        income.setIncomeId(rs.getInt("income_id"));
        income.setUserId(rs.getInt("user_id"));
        income.setTitle(rs.getString("title"));
        income.setCategory(rs.getString("category"));
        income.setAmount(rs.getDouble("amount"));
        income.setIncomeDate(rs.getString("income_date"));
        income.setDescription(rs.getString("description"));
        income.setCreatedAt(rs.getString("created_at"));
        return income;
    }

    private void closeResources(ResultSet rs, PreparedStatement pstmt, Connection conn) {
        try { if (rs    != null) rs.close();    } catch (SQLException e) {}
        try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        DBConnection.closeConnection(conn);
    }

    private void closeResources(PreparedStatement pstmt, Connection conn) {
        try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        DBConnection.closeConnection(conn);
    }
}
