/**
 * Class representing a medical record for a patient, managed by a doctor.
 */
public class MedicalRecord {
    private Patient patient;
    private Doctor doctor;
    private String diagnosis;

    /**
     * Constructor for MedicalRecord class.
     * @param patient Patient associated with the medical record
     * @param doctor Doctor managing the medical record
     * @param diagnosis Diagnosis in the medical record
     * @throws IllegalArgumentException if any parameter is null
     */
    public MedicalRecord(Patient patient, Doctor doctor, String diagnosis) {
        if (patient == null || doctor == null || diagnosis == null || diagnosis.isEmpty()) {
            throw new IllegalArgumentException("Patient, doctor, and diagnosis cannot be null or empty.\n");
        }
        this.patient = patient;
        this.doctor = doctor;
        this.diagnosis = diagnosis;
    }

    /**
     * Retrieves the patient associated with the medical record.
     * @return Patient object
     */
    public Patient getPatient() {
        return patient;
    }

    /**
     * Retrieves the doctor managing the medical record.
     * @return Doctor object
     */
    public Doctor getDoctor() {
        return doctor;
    }

    /**
     * Changes the doctor managing the medical record.
     * @param newDoctor New Doctor object to set
     * @throws IllegalArgumentException if newDoctor is null or same as current doctor
     */
    public void setDoctor(Doctor newDoctor) {
        if (newDoctor == null) {
            throw new IllegalArgumentException("Doctor cannot be null.\n");
        }
        if (newDoctor.equals(doctor)) {
            throw new IllegalArgumentException("Cannot assign the same doctor.\n");
        }
        this.doctor = newDoctor;
    }

    /**
     * Retrieves the diagnosis in the medical record.
     * @return Diagnosis in the medical record
     */
    public String getDiagnosis() {
        return diagnosis;
    }

    /**
     * Generates a string representation of the medical record object.
     * @return String representation of the medical record object
     */
    @Override
    public String toString() {
        return "Medical Record - Patient: " + patient.getName() + ", Doctor: " + doctor.getName() + ", Diagnosis: " + diagnosis;
    }
}
