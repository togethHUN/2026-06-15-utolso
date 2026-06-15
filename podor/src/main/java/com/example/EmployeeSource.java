package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EmployeeSource {
    Database database;


    public EmployeeSource(Database database) {
        this.database = database;
    }

    public void addEmployee (Employee emp) {
        try {
            tryAddEmployee(emp);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    private void tryAddEmployee (Employee emp) throws SQLException{
        Connection conn = database.connect();
        String sql = """
            INSERT INTO employees
            (name, city, salary)
            values
            (?, ?, ?)
        """;
        PreparedStatement ps  = conn.prepareStatement(sql);
        ps.setString(1, emp.name);
        ps.setString(2, emp.city);
        ps.setInt(3, emp.salary);
        ps.executeUpdate();
                
                
        conn.close();
    }
}
