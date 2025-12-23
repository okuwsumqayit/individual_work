package exceptions;

public class AppointmentNotFoundException extends Exception {
    public AppointmentNotFoundException(String msg) {
        super(msg);
    }
}