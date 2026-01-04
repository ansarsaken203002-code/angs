public class Person implements Payable, Comparable<Person> {

    protected int id;
    protected String name;
    protected String surname;

    private static int counter = 1;

    public Person() {
        id = counter++;
    }

    public Person(String name, String surname) {
        id = counter++;
        this.name = name;
        this.surname = surname;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPosition() {
        return "Student";
    }

    public double getPaymentAmount() {
        return 0;
    }

    public String toString() {
        return id + ". " + name + " " + surname;
    }

    public int compareTo(Person p) {
        return Double.compare(getPaymentAmount(), p.getPaymentAmount());
    }
}
