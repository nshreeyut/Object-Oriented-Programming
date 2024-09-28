
public class MedicalRecord {
    private Patient[] patients; // Array to hold the Patient objects
    private int size;           // Number of patients in the array
    private static final int INITIAL_CAPACITY = 4; // Initial capacity of the array
    private static final int GROWTH_FACTOR = 4;    // Amount to grow the array when needed

    public MedicalRecord() {
        patients = new Patient[INITIAL_CAPACITY];
        size = 0;
    }

    public void add(Patient patient) {
        if (size == patients.length) {
            grow();
        }
        patients[size++] = patient;
    }

    private void grow() {
        Patient[] newPatients = new Patient[patients.length + GROWTH_FACTOR];
        for (int i = 0; i < size; i++) {
            newPatients[i] = patients[i];
        }
        patients = newPatients;
    }

    public Patient findPatient(Profile profile) {
        for (int i = 0; i < size; i++) {
            if (patients[i].getProfile().equals(profile)) {
                return patients[i];
            }
        }
        return null;
    }

    public Patient[] getPatients() {
        return patients;
    }

    public int getSize() {
        return size;
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            patients[i] = null;
        }
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append(patients[i].toString()).append("\n");
        }
        return sb.toString();
    }
}
