public class Appointment implements Comparable<Appointment> {
    private Date date;       // Date of the appointment
    private Timeslot timeslot; // Timeslot of the appointment
    private Profile patient;  // Patient profile associated with the appointment
    private Provider provider; // Provider associated with the appointment

    // Constructor
    public Appointment(Date date, Timeslot timeslot, Profile patient, Provider provider) {
        this.date = date;
        this.timeslot = timeslot;
        this.patient = patient;
        this.provider = provider;
    }

    public Date getDate() {
        return date;
    }

    public Timeslot getTimeslot() {
        return timeslot;
    }

    public Profile getPatient() {
        return patient;
    }

    public Provider getProvider() {
        return provider;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // Same reference
        if (obj == null || getClass() != obj.getClass()) return false; // Null or different class

        Appointment other = (Appointment) obj;
        return date.equals(other.date) &&
                timeslot.equals(other.timeslot) &&
                patient.equals(other.patient) &&
                provider.equals(other.provider);
    }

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

        return patient.compareTo(other.patient);
    }
}
