public class Patient extends Person {
    private int rating = 5;

    public Patient(String name) {
        super(name);
    }

    public int getRating() {
        return rating;
    }

    public void reward() {
        if (rating < 5) rating++;
    }

    public void punish(int value) {
        rating -= value;
        if (rating < 0) rating = 0;
    }

    public boolean isBlocked() {
        return rating <= 1;
    }

    @Override
    public String toString() {
        return name + " (rating=" + rating + ")";
    }
}
