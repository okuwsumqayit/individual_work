public class Therapist extends Doctor {
    public Therapist(String name) {
        super(name);
    }

    @Override
    public String getSpecialty() {
        return "Therapist";
    }

    @Override
    public boolean canHandle(Symptom symptom) {
        return symptom == Symptom.COUGH || symptom == Symptom.FEVER;
    }
}
