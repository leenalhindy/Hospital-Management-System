package model;

import java.time.LocalDate;

public class Doctor extends Staff {
    private String specialization;

    public Doctor(String id, String fullName, String email, String phoneNumber,
                  LocalDate dateOfBirth, String employeeId, double salary,
                  LocalDate hireDate, String department, String specialization) {
        super(id, fullName, email, phoneNumber, dateOfBirth, employeeId, salary, hireDate, department);
        this.specialization = specialization;
    }

    @Override
    public double calculateMonthlyBonus() {
        return getSalary() * 0.15; // بونص 15% حسب الوثيقة
    }

    @Override
    public String getRole() {
        return "DOCTOR";
    }

    public String getSpecialization() { return specialization; }
}
