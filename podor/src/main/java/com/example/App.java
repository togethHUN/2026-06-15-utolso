package com.example;

public class App {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.name = "Para Lóránt";
        emp.city = "Szeged";
        emp.salary = 398;


        new EmployeeSource(new Sqlite()).addEmployee(emp);
    }
}
