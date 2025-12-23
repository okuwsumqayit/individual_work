import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ClinicService clinic = new ClinicService();

        System.out.print("Имя пациента: ");
        Patient patient = new Patient(sc.nextLine());

        while (true) {
            System.out.println("""
                    1) Записаться
                    2) Отменить
                    3) Не пришёл
                    4) Приём завершён
                    5) Показать записи
                    0) Выход
                    """);

            try {
                int c = Integer.parseInt(sc.nextLine());

                switch (c) {
                    case 1 -> {
                        System.out.println("Симптом: 1-COUGH 2-FEVER 3-TOOTHACHE");
                        Symptom s = Symptom.values()
                                [Integer.parseInt(sc.nextLine()) - 1];
                        System.out.println(clinic.book(patient, s));
                    }
                    case 2 -> {
                        System.out.print("ID: ");
                        clinic.cancel(Integer.parseInt(sc.nextLine()));
                    }
                    case 3 -> {
                        System.out.print("ID: ");
                        clinic.noShow(Integer.parseInt(sc.nextLine()));
                    }
                    case 4 -> {
                        System.out.print("ID: ");
                        clinic.done(Integer.parseInt(sc.nextLine()));
                    }
                    case 5 -> clinic.printAll();
                    case 0 -> System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}
