public abstract class Doctor extends Person implements Matchable {
    public Doctor(String name) {
        super(name);
    }

    public abstract String getSpecialty();
}
