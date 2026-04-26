package model;

import java.time.LocalDate;

public class Admin extends Staff {
    public Admin(String id, String fullName, String email, String phoneNumber,
                 LocalDate dateOfBirth, String employeeId, double salary,
                 LocalDate hireDate, String department) {
        super(id, fullName, email, phoneNumber, dateOfBirth, employeeId, salary, hireDate, department);
    }

    @Override
    public double calculateMonthlyBonus() {
        return getSalary() * 0.10; // بونص 10% حسب الوثيقة
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }
}
