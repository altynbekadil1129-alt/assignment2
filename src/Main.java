import java.util.ArrayList;
import java.util.Collections;

public class Main {

    public static void printData(Iterable<Person> persons) {
        for (Person p : persons) {
            System.out.println(p.toString() + " earns " + String.format("%.2f", p.getPaymentAmount()) + " tenge");
        }
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("John", "Lennon", "Manager", 27045.78);
        Employee e2 = new Employee("George", "Harrison", "Developer", 50000.00);

        Student s1 = new Student("Ringo", "Starr", 2.5);
        Student s2 = new Student("Paul", "McCartney", 3.2);

        ArrayList<Person> persons = new ArrayList<>();
        persons.add(e1);
        persons.add(e2);
        persons.add(s1);
        persons.add(s2);

        Collections.sort(persons);

        printData(persons);

    }
}
