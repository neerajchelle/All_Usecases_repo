package HospitalAppointment;

import java.util.ArrayList;


public class AppointmentScheduler {
    private ArrayList<Appointment> appointments;

    public AppointmentScheduler() {
        appointments = new ArrayList<>();
    }

    public void book(String patient, String doctor, String dateTime) {
        for (Appointment a : appointments) {
            if (a.doctor.equalsIgnoreCase(doctor) && a.dateTime.equalsIgnoreCase(dateTime)) {
                System.out.println("Slot not available");
                return;
            }
        }
        appointments.add(new Appointment(patient, doctor, dateTime));
        System.out.println("Booked: " + patient + " -> " + doctor + " @ " + dateTime);
    }

    public void cancel(String patient, String dateTime) {
        for (int i = 0; i < appointments.size(); i++) {
            Appointment a = appointments.get(i);
            if (a.patient.equalsIgnoreCase(patient) && a.dateTime.equalsIgnoreCase(dateTime)) {
                appointments.remove(i);
                System.out.println("Cancelled for " + patient + " @ " + dateTime);
                return;
            }
        }
        System.out.println("Appointment not found");
    }

    public void findByDoctor(String doctor) {
        ArrayList<Appointment> result = new ArrayList<>();
        for (Appointment a : appointments) if (a.doctor.equalsIgnoreCase(doctor)) result.add(a);
        System.out.println("Appointments for " + doctor + ": " + result);
    }

    public void listAll() {
        System.out.println("All Appointments: " + appointments);
    }

    public static void main(String[] args) {
        AppointmentScheduler s = new AppointmentScheduler();
        s.book("Meera", "Dr.Ajay", "2026-03-05 10:00");
        s.book("Amit", "Dr.Ajay", "2026-03-05 10:00");
        s.book("Amit", "Dr.Ajay", "2026-03-05 10:30");
        s.findByDoctor("Dr.Ajay");
        s.cancel("Meera", "2026-03-05 10:00");
        s.listAll();
    }
}
