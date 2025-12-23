public class Appointment {
    private static int counter = 1;

    private final int id;
    private final Patient patient;
    private final Doctor doctor;
    private AppointmentStatus status = AppointmentStatus.BOOKED;

    public Appointment(Patient patient, Doctor doctor) {
        this.id = counter++;
        this.patient = patient;
        this.doctor = doctor;
    }

    public int getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "#" + id + " | " + patient + " -> " +
                doctor.getSpecialty() + " | " + status;
    }
}
