public class Person implements Payable, Comparable<Person> {
    private int id;
    private String name;
    private String surname;
    private static int index = 1;

    public Person() {
        this.id = index++;
    }

    public Person(String name, String surname) {
        this();
        this.name = name;
        this.surname = surname;
    }

    @Override
    public String toString() {

        return id + "." + name + " " + surname;
    }

    public int getId() {

        return id;
    }

    public void setName(String name) {

        this.name = name;
    }

    public void setSurname(String surname) {

        this.surname = surname;
    }

    public String getName() {

        return name;
    }

    public String getSurname() {

        return surname;
    }

    public String getPosition() {
        return "Student";
    }

    @Override
    public double getPaymentAmount() {
        return 0.00;
    }

    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }
}
