public abstract class Person implements Payable, Comparable<Person> {

    protected static int nextId = 1;

    protected int id;
    protected String name;
    protected String surname;

    // Конструктор по умолчанию
    public Person() {
        this.id = nextId++;
    }

    // Конструктор с параметрами
    public Person(String name, String surname) {
        this.id = nextId++;
        this.name = name;
        this.surname = surname;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    // По заданию
    public String getPosition() {
        return "Student";
    }

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }
}