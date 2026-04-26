package model;

import java.time.LocalDate;

public abstract class Staff extends Person {
    private final String employeeId;
    private double salary;
    private LocalDate hireDate;
    private String department;

    public Staff(String id, String fullName, String email, String phoneNumber,
                 LocalDate dateOfBirth, String employeeId, double salary,
                 LocalDate hireDate, String department) {
        super(id, fullName, email, phoneNumber, dateOfBirth);
        this.employeeId = employeeId;
        this.salary = salary;
        this.hireDate = hireDate;
        this.department = department;
    }

    // دالة مجردة لحساب المكافأة تختلف بين الطبيب والإداري
    public abstract double calculateMonthlyBonus();

    // Getters
    public String getEmployeeId() { return employeeId; }
    public double getSalary() { return salary; }
    public LocalDate getHireDate() { return hireDate; }
    public String getDepartment() { return department; }
}
