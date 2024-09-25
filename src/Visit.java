public class Visit {
    private Appointment appointment; // A reference to an appointment object
    private Visit next;              // A reference to the next visit in the linked list

    public Visit(Appointment appointment) {
        this.appointment = appointment;
        this.next = null; // Initially, the next visit is null
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public Visit getNext() {
        return next;
    }

    public void setNext(Visit next) {
        this.next = next;
    }

    @Override
    public String toString() {
        return appointment.toString();
    }
}
