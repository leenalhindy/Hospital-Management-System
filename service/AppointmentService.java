package service;

import appointment.Appointment;
import model.Doctor;
import model.Patient;
import exception.ScheduleConflictException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AppointmentService {
    private List<Appointment> allAppointments = new ArrayList<>();

    public Appointment scheduleAppointment(Patient patient, Doctor doctor, LocalDateTime dateTime, String reason) {

        for (Appointment appt : allAppointments) {
            if (appt.getDoctor().equals(doctor) && appt.getDateTime().equals(dateTime)) {
                throw new ScheduleConflictException("Dr. " + doctor.getFullName() + " already has an appointment at " + dateTime);
            }
        }


        String apptId = "APT-" + (allAppointments.size() + 1);
        Appointment newAppt = new Appointment(apptId, patient, doctor, dateTime, reason);
        allAppointments.add(newAppt);
        return newAppt;
    }
}
