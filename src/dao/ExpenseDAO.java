package dao;

import model.Expense;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ExpenseDAO.java - Data Access Object for Expense operations
 * 
 * Mirrors IncomeDAO structure but for the expense table.
 * Handles all CRUD operations + summary calculations for reports.
 */
public class ExpenseDAO {

    /**
     * Add a new expense record to the database.
     */
    public boolean addExpense(Expense expense) {
        String sql = "INSERT INTO expense (user_id, title, category, amount, expense_date, description) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);

            pstmt.setInt(1, expense.getUserId());
            pstmt.setString(2, expense.getTitle());
            pstmt.setString(3, expense.getCategory());
            pstmt.setDouble(4, expense.getAmount());
            pstmt.setString(5, expense.getExpenseDate());
            pstmt.setString(6, expense.getDescription());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error adding expense: " + e.getMessage());
            return false;
        } finally {
            closeResources(pstmt, conn);
        }
    }

    /**
     * Get all expense records for a user (newest first).
     */
    public List<Expense> getAllExpenses(int userId) {
        List<Expense> list = new ArrayList<>();
        String sql = "SELECT * FROM expense WHERE user_id = ? ORDER BY expense_date DESC";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToExpense(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error getting all expenses: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return list;
    }

    /**
     * Get a single expense record by ID (for edit page).
     */
    public Expense getExpenseById(int expenseId) {
        String sql = "SELECT * FROM expense WHERE expense_id = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, expenseId);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return mapResultSetToExpense(rs);
            }

        } catch (SQLException e) {
            System.err.println("Error getting expense by ID: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return null;
    }

    /**
     * Update an existing expense record.
     */
    public boolean updateExpense(Expense expense) {
        String sql = "UPDATE expense SET title=?, category=?, amount=?, expense_date=?, description=? "
                   + "WHERE expense_id=? AND user_id=?";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);

            pstmt.setString(1, expense.getTitle());
            pstmt.setString(2, expense.getCategory());
            pstmt.setDouble(3, expense.getAmount());
            pstmt.setString(4, expense.getExpenseDate());
            pstmt.setString(5, expense.getDescription());
            pstmt.setInt(6, expense.getExpenseId());
            pstmt.setInt(7, expense.getUserId()); // Security check

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error updating expense: " + e.getMessage());
            return false;
        } finally {
            closeResources(pstmt, conn);
        }
    }

    /**
     * Delete an expense record (with security check).
     */
    public boolean deleteExpense(int expenseId, int userId) {
        String sql = "DELETE FROM expense WHERE expense_id = ? AND user_id = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, expenseId);
            pstmt.setInt(2, userId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting expense: " + e.getMessage());
            return false;
        } finally {
            closeResources(pstmt, conn);
        }
    }

    /**
     * Get total expense sum for a user (dashboard).
     */
    public double getTotalExpense(int userId) {
        String sql = "SELECT COALESCE(SUM(amount), 0) AS total FROM expense WHERE user_id = ?";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();

            if (rs.next()) return rs.getDouble("total");

        } catch (SQLException e) {
            System.err.println("Error getting total expense: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return 0.0;
    }

    /**
     * Get total expense for the current month.
     */
    public double getMonthlyExpense(int userId) {
        String sql = "SELECT COALESCE(SUM(amount), 0) AS total FROM expense "
                   + "WHERE user_id = ? AND YEAR(expense_date) = YEAR(CURDATE()) "
                   + "AND MONTH(expense_date) = MONTH(CURDATE())";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();

            if (rs.next()) return rs.getDouble("total");

        } catch (SQLException e) {
            System.err.println("Error getting monthly expense: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return 0.0;
    }

    /**
     * Get the highest expense amount for the user (for reports).
     */
    public double getHighestExpense(int userId) {
        String sql = "SELECT COALESCE(MAX(amount), 0) AS max_amt FROM expense WHERE user_id = ?";
        return getSingleValue(sql, userId);
    }

    /**
     * Get the lowest expense amount for the user (for reports).
     */
    public double getLowestExpense(int userId) {
        String sql = "SELECT COALESCE(MIN(amount), 0) AS min_amt FROM expense WHERE user_id = ?";
        return getSingleValue(sql, userId);
    }

    /** Helper to run a query that returns a single double value */
    private double getSingleValue(String sql, int userId) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            System.err.println("Error in getSingleValue: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }
        return 0.0;
    }

    /**
     * Get the 5 most recent expense records (for dashboard).
     */
    public List<Expense> getRecentExpenses(int userId) {
        List<Expense> list = new ArrayList<>();
        String sql = "SELECT * FROM expense WHERE user_id = ? ORDER BY expense_date DESC LIMIT 5";

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, userId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToExpense(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error getting recent expenses: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return list;
    }

    /**
     * Search expense records with filters.
     */
    public List<Expense> searchExpenses(int userId, String keyword, String category,
                                         String fromDate, String toDate) {
        List<Expense> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
            "SELECT * FROM expense WHERE user_id = ? ");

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
            sql.append("AND expense_date >= ? ");
            params.add(fromDate);
        }

        if (toDate != null && !toDate.trim().isEmpty()) {
            sql.append("AND expense_date <= ? ");
            params.add(toDate);
        }

        sql.append("ORDER BY expense_date DESC");

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn  = DBConnection.getConnection();
            pstmt = conn.prepareStatement(sql.toString());

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            rs = pstmt.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToExpense(rs));
            }

        } catch (SQLException e) {
            System.err.println("Error searching expenses: " + e.getMessage());
        } finally {
            closeResources(rs, pstmt, conn);
        }

        return list;
    }

    // ===================== HELPER METHODS =====================

    /** Convert a ResultSet row into an Expense object */
    private Expense mapResultSetToExpense(ResultSet rs) throws SQLException {
        Expense expense = new Expense();
        expense.setExpenseId(rs.getInt("expense_id"));
        expense.setUserId(rs.getInt("user_id"));
        expense.setTitle(rs.getString("title"));
        expense.setCategory(rs.getString("category"));
        expense.setAmount(rs.getDouble("amount"));
        expense.setExpenseDate(rs.getString("expense_date"));
        expense.setDescription(rs.getString("description"));
        expense.setCreatedAt(rs.getString("created_at"));
        return expense;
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
