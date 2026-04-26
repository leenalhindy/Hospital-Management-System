package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Patient extends Person {
    private final String medicalRecordNumber;
    private String bloodType;
    private List<String> allergies;
    private List<String> appointmentHistory;

    public Patient(String id, String fullName, String email, String phoneNumber,
                   LocalDate dateOfBirth, String medicalRecordNumber, String bloodType) {

        super(id, fullName, email, phoneNumber, dateOfBirth);

        this.medicalRecordNumber = medicalRecordNumber;
        this.bloodType = bloodType;
        this.allergies = new ArrayList<>();
        this.appointmentHistory = new ArrayList<>();
    }


    public void addAllergy(String allergy) {
        this.allergies.add(allergy);
    }


    @Override
    public String getRole() {
        return "PATIENT";
    }


    public String getMedicalRecordNumber() { return medicalRecordNumber; }
    public String getBloodType() { return bloodType; }
    public List<String> getAllergies() { return new ArrayList<>(allergies); }

    public void setBloodType(String bloodType) { this.bloodType = bloodType; }
}