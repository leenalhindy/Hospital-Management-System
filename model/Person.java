package model;

import java.time.LocalDate;

public abstract class Person {

    private final String id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private final LocalDate dateOfBirth; // Immutable [cite: 65]


    public Person(String id, String fullName, String email, String phoneNumber, LocalDate dateOfBirth) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dateOfBirth = dateOfBirth;
    }


    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }

    // Setters - فقط للمتغيرات القابلة للتعديل [cite: 65]
    public void setFullName(String fullName) { this.fullName = fullName; }


    public void setEmail(String email) { this.email = email; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }


    public abstract String getRole();

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Role: %s", id, fullName, getRole());
    }
}
