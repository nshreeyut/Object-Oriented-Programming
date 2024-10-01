package clinic;

/** clinic.MedicalRecord Class
 * @author Shreeyut
 * @author Andy
 */
public class MedicalRecord {
    private Patient[] patients;
    private int size;
    private static final int INITIAL_CAPACITY = 4;
    private static final int GROWTH_FACTOR = 4;

    /**
     * Constructor for clinic.MedicalRecord which stores Patients.
     */
    public MedicalRecord() {
        patients = new Patient[INITIAL_CAPACITY];
        size = 0;
    }

    /**
     * Method to add a patient to medical record. If array is full, gorw.
     * @param patient
     */
    public void add(Patient patient) {
        if (size == patients.length) {
            grow();
        }
        patients[size++] = patient;
    }

    /**
     * Increases the array size by the growth factor.
     */
    private void grow() {
        Patient[] newPatients = new Patient[patients.length + GROWTH_FACTOR];
        for (int i = 0; i < size; i++) {
            newPatients[i] = patients[i];
        }
        patients = newPatients;
    }

    /**
     * Finds patient in medical record by the given clinic.Profile
     * @param profile profile obj to search
     * @return patient object when found, NULL if not found.
     */
    public Patient findPatient(Profile profile) {
        for (int i = 0; i < size; i++) {
            if (patients[i].getProfile().equals(profile)) {
                return patients[i];
            }
        }
        return null;
    }

    /**
     * Returns an array with all the patients in medical record.
     * @return
     */
    public Patient[] getPatients() {
        return patients;
    }

    /**
     * Number of patient in medical record
     * @return int
     */
    public int getSize() {
        return size;
    }

    /**
     * Clears the medical record list, resets to size to 0.
     */
    public void clear() {
        for (int i = 0; i < size; i++) {
            patients[i] = null;
        }
        size = 0;
    }

    /**
     * Method to print out the string representation.
     * @return String
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            sb.append(patients[i].toString()).append("\n");
        }
        return sb.toString();
    }
}
