package clinic;

/** clinic.Visit Class
 * @author Shreeyut
 * @author Andy
 */
public class Visit {
    private Appointment appointment;
    private Visit next;

    /**
     * Constructor for visit with appointment.
     * @param appointment
     */
    public Visit(Appointment appointment) {
        this.appointment = appointment;
        this.next = null; // Initially, the next visit is null
    }

    /**
     * Returns an appointment associated with the clinic.Visit.
     * @return Appointment.
     */
    public Appointment getAppointment() {
        return appointment;
    }

    /**
     * Return the next visit in the Linked list.
     * @return The next visit.
     */
    public Visit getNext() {
        return next;
    }

    /**
     * Set the reference to the next visit.
     * @param next next visit to be set.
     */
    public void setNext(Visit next) {
        this.next = next;
    }

    /**
     * Returns a String representation of the visit.
     * @return
     */
    @Override
    public String toString() {
        return appointment.toString();
    }
}
