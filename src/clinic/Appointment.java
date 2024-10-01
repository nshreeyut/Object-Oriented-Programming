package clinic;

/** clinic.Appointment Class
 * @author Shreeyut
 * @author Andy
 */
public class Appointment implements Comparable<Appointment> {
    private Date date;
    private Timeslot timeslot;
    private Profile patient;
    private Provider provider;

    /**
     * Constructor that initializes the given variables.
     * @param date Date of the Appointment
     * @param timeslot clinic.Timeslot of the clinic.Appointment
     * @param patient clinic.Patient details, First and Last Name.
     * @param provider Providers Details for that specific patient.
     */
    public Appointment(Date date, Timeslot timeslot, Profile patient, Provider provider) {
        this.date = date;
        this.timeslot = timeslot;
        this.patient = patient;
        this.provider = provider;
    }

    /**
     * Getter method to obtain the clinic.Date of the appointment.
     * @return date
     */
    public Date getDate() {
        return date;
    }

    /**
     * Getter method to obtain the clinic.Timeslot of the appointment.
     * @return timeslot.
     */
    public Timeslot getTimeslot() {
        return timeslot;
    }

    /**
     * Getter method to obtain clinic.Patient details.
     * @return patient
     */
    public Profile getPatient() {
        return patient;
    }

    /**
     * Getter method to return the clinic.Provider for the appointment.
     * @return provider
     */
    public Provider getProvider() {
        return provider;
    }

    /**
     * equals method that checks if the two given appointment are equal.
     * @param obj Passed in appointment as object.
     * @return A boolean value after the comparison happens.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Appointment other = (Appointment) obj;
        return this.date.equals(other.date) &&
                this.timeslot.equals(other.timeslot) &&
                this.patient.equals(other.patient) &&
                this.provider.equals(other.provider);
    }

    /**
     * Prints out the given appointment in String format.
     * @return String
     */
    @Override
    public String toString() {
        return String.format("%s %s %s [%s, %s, %s %s, %s]",
                date.toString(),
                timeslot.toString(),
                patient.toString(),
                provider.name(),
                provider.getLocation().getCity(),
                provider.getLocation().getCounty(),
                provider.getLocation().getZip(),
                provider.getSpecialty().toString());
    }

    /**
     * Method that compared the two given appointment with a passed in object.
     * @param other the object to be compared.
     * @return -1, 0 , 1
     */
    @Override
    public int compareTo(Appointment other) {
        int dateComparison = date.compareTo(other.date);
        if (dateComparison != 0) {
            return dateComparison;
        }

        int timeslotComparison = timeslot.compareTo(other.timeslot);
        if (timeslotComparison != 0) {
            return timeslotComparison;
        }
        int providerComparison = provider.compareTo(other.provider);
        if (providerComparison != 0) {
            return providerComparison;
        }
        return patient.compareTo(other.patient);
    }
}
