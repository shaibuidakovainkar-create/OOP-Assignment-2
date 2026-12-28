import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Employee("John", "Lennon", "Manager", 27045.78));
        people.add(new Employee("George", "Harrison", "Developer", 50000.00));
        people.add(new Student("Ringo", "Starr", 2.10));      // no stipend
        people.add(new Student("Paul", "McCartney", 3.50));   // gets stipend

        Collections.sort(people); // uses compareTo(): ascending by payment
        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Person person : people) {
            // Locale.US guarantees a dot as the decimal separator
            System.out.printf(Locale.US, "%s earns %.2f tenge%n",
                    person, person.getPaymentAmount());
        }
    }
}
