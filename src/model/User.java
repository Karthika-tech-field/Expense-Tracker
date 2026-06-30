package model;

/**
 * User.java - Model class for the 'users' table
 * 
 * This is a POJO (Plain Old Java Object) that represents a User.
 * It has fields matching the database columns, and getter/setter methods.
 * 
 * Beginner Tip: A Model class just holds data - like a container.
 */
public class User {

    // Fields matching the 'users' database table columns
    private int    userId;
    private String fullName;
    private String email;
    private String mobile;
    private String username;
    private String password;
    private String createdAt;

    // ===================== CONSTRUCTORS =====================

    // Default constructor (no arguments) - required for some frameworks
    public User() {}

    // Constructor with all fields (useful for creating a new user)
    public User(String fullName, String email, String mobile, String username, String password) {
        this.fullName = fullName;
        this.email    = email;
        this.mobile   = mobile;
        this.username = username;
        this.password = password;
    }

    // ===================== GETTERS & SETTERS =====================
    // Getters return the value; Setters change the value

    public int getUserId()               { return userId;    }
    public void setUserId(int userId)    { this.userId = userId; }

    public String getFullName()                  { return fullName;  }
    public void setFullName(String fullName)     { this.fullName = fullName; }

    public String getEmail()                     { return email;     }
    public void setEmail(String email)           { this.email = email; }

    public String getMobile()                    { return mobile;    }
    public void setMobile(String mobile)         { this.mobile = mobile; }

    public String getUsername()                  { return username;  }
    public void setUsername(String username)     { this.username = username; }

    public String getPassword()                  { return password;  }
    public void setPassword(String password)     { this.password = password; }

    public String getCreatedAt()                 { return createdAt; }
    public void setCreatedAt(String createdAt)   { this.createdAt = createdAt; }

    // toString() is useful for debugging - prints all fields
    @Override
    public String toString() {
        return "User [userId=" + userId + ", username=" + username + ", fullName=" + fullName + "]";
    }
}
