import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> person = new ArrayList<>();
        person.add(new Employee("John", "Lennon", "Manager", 27045.78));
        person.add(new Employee("George", "Harrison", "Doctor", 50000.00));
        person.add(new Student("Ringo", "Starr", 1.0));
        person.add(new Student("Paul", "McCartney", 3.0));
        Collections.sort(person);
        printData(person);
    }

    public static void printData(Iterable<Person> person) {
        for (Person p : person) {
            System.out.printf(Locale.US, "%s earns %.2f tenge%n", p.toString(), p.getPaymentAmount());
        }
    }
}
