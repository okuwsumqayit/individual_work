import exceptions.AppointmentNotFoundException;
import exceptions.NoDoctorFoundException;
import exceptions.PatientBlockedException;

import java.util.ArrayList;
import java.util.List;

public class ClinicService {
    private final List<Doctor> doctors = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();

    public ClinicService() {
        doctors.add(new Therapist("Dr. House"));
        doctors.add(new Dentist("Dr. Tooth"));
    }

    public Appointment book(Patient patient, Symptom symptom)
            throws PatientBlockedException, NoDoctorFoundException {

        if (patient.isBlocked()) {
            throw new PatientBlockedException("Пациент заблокирован");
        }

        for (Doctor d : doctors) {
            if (d.canHandle(symptom)) {
                Appointment a = new Appointment(patient, d);
                appointments.add(a);
                return a;
            }
        }
        throw new NoDoctorFoundException("Нет врача под этот симптом");
    }

    public void cancel(int id) throws AppointmentNotFoundException {
        Appointment a = find(id);
        a.setStatus(AppointmentStatus.CANCELLED);
        a.getPatient().punish(1);
    }

    public void noShow(int id) throws AppointmentNotFoundException {
        Appointment a = find(id);
        a.setStatus(AppointmentStatus.NO_SHOW);
        a.getPatient().punish(2);
    }

    public void done(int id) throws AppointmentNotFoundException {
        Appointment a = find(id);
        a.setStatus(AppointmentStatus.DONE);
        a.getPatient().reward();
    }

    public void printAll() {
        appointments.forEach(System.out::println);
    }

    private Appointment find(int id) throws AppointmentNotFoundException {
        return appointments.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new AppointmentNotFoundException("Запись не найдена"));
    }
}
