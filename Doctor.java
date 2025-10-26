public class Doctor extends Person
{
    private String specialization;
    private Patient[] patients;
    private int numPatients;

    public Doctor(String name, int age, String id, String specialization){
        super(name, age, id);
        patients = new Patient[5];
        numPatients = 0;
        this.specialization = specialization;
    }

    public String toString(){
        return super.toString() + "\nSpecialization: " + specialization + "\nPatients: " + numPatients;
    }

    public int getNumPatients(){
        return numPatients;
    }

    public void addPatient(Patient patient) {
        if (numPatients >= 5) {
            throw new IllegalStateException("Doctor cannot handle more than 5 patients\n");
        }
        for (int i = 0; i < numPatients; i++) {
            if (patients[i].getId().equals(patient.getId())) {
                throw new IllegalArgumentException("Patient already exists\n");
            }
        }
        patients[numPatients] = patient;
        numPatients++;
    }

    public void removePatient(Patient patient) {
        for(int i = 0; i < numPatients; i++){
            if(patients[i].getId().equals(patient.getId())) {
                patients[i] = patients[numPatients-1];
                patients[numPatients-1] = null;
                numPatients--;
                return;
            }
        }
        throw new IllegalArgumentException("Patient not found\n");
    }
}