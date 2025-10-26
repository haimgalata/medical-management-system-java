/**
 * Abstract class representing a person with name, age, and ID.
 */
public abstract class Person {
    private String name;
    private int age;
    private String id;

    /**
     * Constructor for Person class.
     * @param name Name of the person
     * @param age Age of the person
     * @param id ID of the person
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Person(String name, int age, String id) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.\n");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be a positive number.\n");
        }
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty.\n");
        }
        this.name = name;
        this.age = age;
        this.id = id;
    }

    /**
     * Retrieves the name of the person.
     * @return Name of the person
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the ID of the person.
     * @return ID of the person
     */
    public String getId() {
        return id;
    }

    /**
     * Generates a string representation of the person object.
     * @return String representation of the person object
     */
    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", ID: " + id;
    }
}
