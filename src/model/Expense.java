package model;

/**
 * Expense.java - Model class for the 'expense' table
 * 
 * Represents one expense record. Each field maps to a database column.
 * Used to pass expense data between DAO, Servlet, and JSP layers.
 */
public class Expense {

    // Fields matching the 'expense' database table columns
    private int    expenseId;
    private int    userId;
    private String title;
    private String category;
    private double amount;
    private String expenseDate;
    private String description;
    private String createdAt;

    // ===================== CONSTRUCTORS =====================

    public Expense() {}

    public Expense(int userId, String title, String category, double amount,
                   String expenseDate, String description) {
        this.userId      = userId;
        this.title       = title;
        this.category    = category;
        this.amount      = amount;
        this.expenseDate = expenseDate;
        this.description = description;
    }

    // ===================== GETTERS & SETTERS =====================

    public int getExpenseId()                      { return expenseId;   }
    public void setExpenseId(int expenseId)        { this.expenseId = expenseId; }

    public int getUserId()                         { return userId;      }
    public void setUserId(int userId)              { this.userId = userId; }

    public String getTitle()                       { return title;       }
    public void setTitle(String title)             { this.title = title; }

    public String getCategory()                    { return category;    }
    public void setCategory(String category)       { this.category = category; }

    public double getAmount()                      { return amount;      }
    public void setAmount(double amount)           { this.amount = amount; }

    public String getExpenseDate()                 { return expenseDate; }
    public void setExpenseDate(String expenseDate) { this.expenseDate = expenseDate; }

    public String getDescription()                 { return description; }
    public void setDescription(String desc)        { this.description = desc; }

    public String getCreatedAt()                   { return createdAt;   }
    public void setCreatedAt(String createdAt)     { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "Expense [expenseId=" + expenseId + ", title=" + title + ", amount=" + amount + "]";
    }
}
