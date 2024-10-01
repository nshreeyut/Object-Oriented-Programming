package clinic;

/** clinic.Patient Class
 * @author Shreeyut
 * @author Andy
 */
public class Patient implements Comparable<Patient> {
    private Profile profile; // The profile of the patient
    private Visit visits;    // A linked list of visits (completed appointments)

    /**
     * Constructor for new clinic.Patient
     * @param profile
     */
    public Patient(Profile profile) {
        this.profile = profile;
        this.visits = null; // Initially, there are no completed visits
    }

    /**
     * Method to add the visit for completed appointments.
     * @param appointment
     */
    public void addVisit(Appointment appointment) {
        Visit newVisit = new Visit(appointment);
        if (visits == null) {
            visits = newVisit;
        } else {
            Visit current = visits;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(newVisit);
        }
    }

    /**
     * Removes a visit associated with appointment from patients visits.
     * @param appointment clinic.Appointment to be removed.
     */
    public void removeVisit(Appointment appointment) {
        if (visits == null) return;

        if (visits.getAppointment().equals(appointment)) {
            visits = visits.getNext(); // Remove the head of the list
            return;
        }

        Visit previous = visits;
        Visit current = visits.getNext();

        while (current != null) {
            if (current.getAppointment().equals(appointment)) {
                previous.setNext(current.getNext()); // Remove the current visit
                return;
            }
            previous = current;
            current = current.getNext();
        }
    }

    /**
     * Method to calculate the total charge for clinic.Patient according to their visit.
     * @return total charge for all visits.
     */
    public int charge() {
        Visit currentVisit = visits;
        int totalCharge = 0;

        while (currentVisit != null) {
            Appointment appointment = currentVisit.getAppointment();
            Provider provider = appointment.getProvider();
            Specialty specialty = provider.getSpecialty();

            totalCharge += specialty.getCharge();

            currentVisit = currentVisit.getNext();
        }
        return totalCharge;
    }

    /**
     * Method ot check if clinic.Patient is equal to another object.
     * @param obj object to compare with.
     * @return Boolean
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Patient patient = (Patient) obj;
        return profile.equals(patient.profile);
    }

    /**
     * Method to return a String Representation.
     * @return String
     */
    @Override
    public String toString() {
        return profile.toString();
    }

    /**
     * Compares the two patient based on their profiles.
     * @param other the object to be compared.
     * @return -1, 0, 1
     */
    @Override
    public int compareTo(Patient other) {
        return profile.compareTo(other.profile);
    }

    /**
     * Getter method for the clinic.Profile
     * @return Patients clinic.Profile
     */
    public Profile getProfile() {
        return profile;
    }

}
