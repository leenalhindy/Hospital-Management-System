

import model.*;
import appointment.*;
import service.AppointmentService;
import exception.ScheduleConflictException;
import java.time.LocalDateTime;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // 1. تجهيز البيانات
        AppointmentService apptSvc = new AppointmentService();

        Doctor doctor = new Doctor("D1", "Dr. Sara", "sara@h.com", "079",
                LocalDate.of(1990,1,1), "EMP1", 3000,
                LocalDate.now(), "General", "MD");

        Patient patient1 = new Patient("P1", "Ahmad", "a@a.com", "078",
                LocalDate.of(1995,5,5), "MRN1", "O+");

        Patient patient2 = new Patient("P2", "Laila", "l@l.com", "077",
                LocalDate.of(1998,2,2), "MRN2", "A+");

        LocalDateTime time = LocalDateTime.now().plusDays(1);

        try {
            // الحالة الأولى: حجز موعد ناجح
            System.out.println("Attempting to book 1st appointment...");
            Appointment appt1 = apptSvc.scheduleAppointment(patient1, doctor, time, "Checkup");
            System.out.println("Success! Appt ID: " + appt1.getAppointmentId());

            // الحالة الثانية: حجز موعد متضارب (نفس الدكتور ونفس الوقت)
            System.out.println("\nAttempting to book conflicting appointment...");
            apptSvc.scheduleAppointment(patient2, doctor, time, "Urgent");

        } catch (ScheduleConflictException e) {
            // هون بنشوف إذا الـ Exception تبعك شغال صح
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}