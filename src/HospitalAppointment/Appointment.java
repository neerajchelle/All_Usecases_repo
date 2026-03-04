package HospitalAppointment;

class Appointment {
    String patient;
    String doctor;
    String dateTime;

    Appointment(String patient, String doctor, String dateTime) {
        this.patient = patient;
        this.doctor = doctor;
        this.dateTime = dateTime;
    }

    public String toString() {
        return patient + " with " + doctor + " @ " + dateTime;
    }
}
