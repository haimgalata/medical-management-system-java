/**
 * Class representing a patient, inheriting from Person.
 */
public class Patient extends Person {

    /**
     * Constructor for Patient class.
     * @param name Name of the patient
     * @param age Age of the patient
     * @param id ID of the patient
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Patient(String name, int age, String id) {
        super(name, age, id);
    }

    /**
     * Generates a string representation of the patient object.
     * @return String representation of the patient object
     */
    @Override
    public String toString() {
        return "Patient - " + super.toString();
    }
}
