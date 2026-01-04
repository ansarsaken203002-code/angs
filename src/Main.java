import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {

        ArrayList<Person> people = new ArrayList<>();

        people.add(new Employee("John", "Lennon", "Singer", 27045.78));
        people.add(new Employee("George", "Harrison", "Guitarist", 50000));
        people.add(new Student("Ringo", "Starr", 2.1));
        people.add(new Student("Paul", "McCartney", 3.8));

        Collections.sort(people);

        printData(people);
    }

    public static void printData(Iterable<Person> persons) {
        for (Person p : persons) {
            System.out.println(
                    p.toString() + " earns " +
                            String.format("%.2f", p.getPaymentAmount()) +
                            " tenge"
            );
        }
    }
}
