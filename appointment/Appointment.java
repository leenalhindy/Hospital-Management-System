package appointment;

import model.Doctor;
import model.Patient;
import java.time.LocalDateTime;

public class Appointment {

    private final String appointmentId;
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime dateTime;
    private final String reason;
    private AppointmentStatus status;

    public Appointment(String appointmentId, Patient patient, Doctor doctor, LocalDateTime dateTime, String reason) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.dateTime = dateTime;
        this.reason = reason;
        this.status = AppointmentStatus.SCHEDULED;
    }


    public void confirm() { this.status = AppointmentStatus.CONFIRMED; }
    public void cancel() { this.status = AppointmentStatus.CANCELLED; }


    public String getAppointmentId() { return appointmentId; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDateTime getDateTime() { return dateTime; }
    public AppointmentStatus getStatus() { return status; }
}
