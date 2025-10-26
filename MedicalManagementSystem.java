import java.util.Scanner;

// Main class to test the medical management system
public class MedicalManagementSystem {
    // Constants for maximum number of patients, doctors, and medical records
    private static final int MAX_PERSONS = 50;
    private static final int MAX_MEDICAL_RECORDS = 40;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MedicalRecord[] medicalRecords = new MedicalRecord[MAX_MEDICAL_RECORDS]; // Array for maximum 40 medical records
        int medicalRecordsCount = 0; // Counter for medical records in the array

        Person[] persons = new Person[MAX_PERSONS]; // Array for persons
        int personCount = 0; // Counter for persons in the array


        // Menu-driven system
        while (true) {
            System.out.println("Welcome to Medical Management System");
            System.out.println("1. Add Medical Record");
            System.out.println("2. Delete Medical Record");
            System.out.println("3. Change Doctor for a Medical Record");
            System.out.println("4. Add Patient");
            System.out.println("5. Add Doctor");
            System.out.println("6. Print All Patients");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline character


            switch (choice) {
                case 1:
                    if(addMedicalRecord(scanner, medicalRecords, persons, medicalRecordsCount, personCount))
                        medicalRecordsCount++; // Increment medical records count after adding
                    break;
                case 2:
                    if(removeMedicalRecord(scanner, medicalRecords, medicalRecordsCount))
                        medicalRecordsCount--; // Decrement medical records count after removing
                    break;
                case 3:
                    changeDoctorForMedicalRecord(scanner, medicalRecords, persons, medicalRecordsCount, personCount);
                    break;
                case 4:
                    if (addPatient(scanner, persons, personCount))
                        personCount++;
                    break;
                case 5:
                    if (addDoctor(scanner, persons, personCount))
                        personCount++;
                    break;
                case 6:
                    printAllPatients(persons, personCount);
                    break;
                case 7:
                    System.out.println("Exiting Medical Management System. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a valid option (1-7).");
            }

        }
    }

    public static boolean addMedicalRecord(Scanner scanner,  MedicalRecord[] medicalRecords, Person[] persons, int medicalRecordsCount, int personCount) {
        System.out.print("Enter patient's id: ");
        String patientId = scanner.nextLine();
        System.out.print("Enter doctor's id: ");
        String doctorId = scanner.nextLine();
        System.out.print("Enter patient's diagnosis:  ");
        String diagnosis = scanner.nextLine();

        Patient p;
        Doctor d;
        if(findPersonById(persons,personCount,patientId) instanceof Patient) {
            p = (Patient)findPersonById(persons,personCount,patientId);
        }else{
            System.out.println("Patient not found\n");
            return false;
        }

        if (findPersonById(persons,personCount,doctorId) instanceof Doctor){
            d = (Doctor)findPersonById(persons,personCount,doctorId);
        }else{
            System.out.println("Doctor not found\n");
            return false;
        }

        try {
            medicalRecords[medicalRecordsCount] = new MedicalRecord(p, d, diagnosis);
            d.addPatient(p);
            System.out.println("Medical records added successfully.\n");
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }

    }

    public static boolean removeMedicalRecord(Scanner scanner,  MedicalRecord[] medicalRecords, int medicalRecordsCount) {
        System.out.print("Enter patient's id: ");
        String patientId = scanner.nextLine();
        for (int i = 0; i < medicalRecordsCount; i++) {
            if (medicalRecords[i].getPatient().getId().equals(patientId)) {
                medicalRecords[i].getDoctor().removePatient(medicalRecords[i].getPatient());
                medicalRecords[i] = medicalRecords[medicalRecordsCount - 1];
                medicalRecords[medicalRecordsCount - 1] = null;
                System.out.println("Medical records removed successfully.\n");
                return true;
            }
        }
        System.out.println("Error: Patient not found.\n");
        return  false;
    }

    public static void changeDoctorForMedicalRecord(Scanner scanner,MedicalRecord[] medicalRecords, Person[] persons, int medicalRecordsCount, int personCount){
        System.out.print("Enter patient's id: ");
        String patientId = scanner.nextLine();

        try {
            for (int i = 0; i < medicalRecordsCount; i++) {
                if (medicalRecords[i].getPatient().getId().equals(patientId)) {
                    System.out.print("Enter the new doctor's id: ");
                    String doctorId = scanner.nextLine();

                    Doctor d;
                    if (findPersonById(persons,personCount,doctorId) instanceof Doctor){
                        d = (Doctor)findPersonById(persons,personCount,doctorId);
                    }else{
                        System.out.println("Doctor not found\n");
                        return;
                    }

                    try {
                        d.addPatient(medicalRecords[i].getPatient());
                        medicalRecords[i].getDoctor().removePatient(medicalRecords[i].getPatient());
                        System.out.println("Medical records changed successfully.\n");
                        return;
                    }catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                        return;
                    }
                }
            }
            System.out.println("Error: Patient not found.\n");
            return;
        }catch(IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

    }

    public static boolean addPatient(Scanner scanner, Person[] persons, int personCount) {
        System.out.println("Adding Patient:");
        System.out.print("Enter patient's name: ");
        String name = scanner.nextLine();
        System.out.print("Enter patient's age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume newline character
        System.out.print("Enter patient's ID: ");
        String id = scanner.nextLine();

        // Check if patient already exists
        if (findPersonById(persons, personCount, id) != null) {
            System.out.println("Patient with ID " + id + " already exists. Patient not added.\n");
            return false; // No change in person count
        }

        // Add the new patient
        try {
            persons[personCount++] = new Patient(name, age, id);
            System.out.println("Patient added successfully.\n");
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    public static boolean addDoctor(Scanner scanner, Person[] persons, int personCount) {
        System.out.println("Adding Doctor:");
        System.out.print("Enter doctor's name: ");
        String name = scanner.nextLine();
        System.out.print("Enter doctor's age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter doctor's ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter doctor's specialization: ");
        String specialization = scanner.nextLine();

        if (findPersonById(persons, personCount, id) != null) {
            System.out.println("Doctor with ID " + id + " already exists. Doctor not added.\n");
            return false;
        }
        try{
            persons[personCount] = new Doctor(name,age,id,specialization);
            System.out.println("Doctor added successfully.\n");
            return true;
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }

    }

    public static void printAllPatients(Person[] persons, int personCount) {
        for (int i = 0; i < personCount; i++) {
            if(persons[i] instanceof  Patient){
                System.out.println(persons[i]);
            }
        }
        System.out.println();
        for (int i = 0; i < personCount; i++) {
            if(persons[i] instanceof  Doctor){
                System.out.println(persons[i]);
            }
        }
    }

    private static Person findPersonById(Person[] persons, int personCount, String id) {
        for (int i = 0; i < personCount; i++) {
            if (persons[i].getId().equals(id)) {
                return persons[i];
            }
        }
        return null; // Person not found
    }
}
