package employee.management.system;

import java.sql.*;

public class Conn {
    
    public static Connection c;
    public static Statement s;

    public Conn () {
        try {
            // Use SQLite instead of MySQL for easier setup
            Class.forName("org.sqlite.JDBC");
            c = DriverManager.getConnection("jdbc:sqlite:employeemanagementsystem.db");
            s = c.createStatement();
            
            // Create tables if they don't exist
            createTablesIfNotExists();
            
            // Reset auto-increment if table is empty
            resetAutoIncrement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void createTablesIfNotExists() {
        try {
            // Create employee table
            String createTableSQL = "CREATE TABLE IF NOT EXISTS employee (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT NOT NULL," +
                    "fname TEXT," +
                    "dob TEXT," +
                    "salary TEXT," +
                    "address TEXT," +
                    "phone TEXT," +
                    "email TEXT," +
                    "education TEXT," +
                    "designation TEXT," +
                    "aadhar TEXT UNIQUE" +
                    ")";
            s.executeUpdate(createTableSQL);
            System.out.println("Employee table created/verified successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void resetAutoIncrement() {
        try {
            // Check if table is empty
            ResultSet rs = s.executeQuery("SELECT COUNT(*) as count FROM employee");
            if (rs.next() && rs.getInt("count") == 0) {
                // Delete any leftover sequence
                try {
                    s.executeUpdate("DELETE FROM sqlite_sequence WHERE name='employee'");
                } catch (Exception e) {
                    // Table might not exist yet, that's ok
                }
                System.out.println("Auto-increment sequence reset");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
