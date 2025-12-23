public class Dentist extends Doctor {
    public Dentist(String name) {
        super(name);
    }

    @Override
    public String getSpecialty() {
        return "Dentist";
    }

    @Override
    public boolean canHandle(Symptom symptom) {
        return symptom == Symptom.TOOTHACHE;
    }
}
