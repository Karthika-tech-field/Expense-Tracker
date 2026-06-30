package model;

/**
 * Income.java - Model class for the 'income' table
 * 
 * Represents one income record. Each field maps to a database column.
 * Used to pass income data between DAO, Servlet, and JSP layers.
 */
public class Income {

    // Fields matching the 'income' database table columns
    private int    incomeId;
    private int    userId;
    private String title;
    private String category;
    private double amount;
    private String incomeDate;   // Stored as String for easy display in JSP
    private String description;
    private String createdAt;

    // ===================== CONSTRUCTORS =====================

    public Income() {}

    public Income(int userId, String title, String category, double amount,
                  String incomeDate, String description) {
        this.userId      = userId;
        this.title       = title;
        this.category    = category;
        this.amount      = amount;
        this.incomeDate  = incomeDate;
        this.description = description;
    }

    // ===================== GETTERS & SETTERS =====================

    public int getIncomeId()                     { return incomeId;   }
    public void setIncomeId(int incomeId)        { this.incomeId = incomeId; }

    public int getUserId()                       { return userId;     }
    public void setUserId(int userId)            { this.userId = userId; }

    public String getTitle()                     { return title;      }
    public void setTitle(String title)           { this.title = title; }

    public String getCategory()                  { return category;   }
    public void setCategory(String category)     { this.category = category; }

    public double getAmount()                    { return amount;     }
    public void setAmount(double amount)         { this.amount = amount; }

    public String getIncomeDate()                { return incomeDate; }
    public void setIncomeDate(String incomeDate) { this.incomeDate = incomeDate; }

    public String getDescription()               { return description; }
    public void setDescription(String desc)      { this.description = desc; }

    public String getCreatedAt()                 { return createdAt;  }
    public void setCreatedAt(String createdAt)   { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "Income [incomeId=" + incomeId + ", title=" + title + ", amount=" + amount + "]";
    }
}
