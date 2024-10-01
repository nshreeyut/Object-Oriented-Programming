package clinic;

/** clinic.List Class
 * @author Shreeyut
 * @author Andy
 */
public class List {
    private static final int INITIAL_CAPACITY = 4;
    private static final int GROWTH_FACTOR = 4;
    private static final int NOT_FOUND = -1;
    private Appointment[] appointments;  // Array to hold the appointments
    private int size;                    // Number of appointments in the array

    /**
     * Constructor to initialize appointments to be stored.
     */
    public List() {
        appointments = new Appointment[INITIAL_CAPACITY];
        size = 0;
    }

    /**
     * Method to find the appointment in the list.
     * @param appointment appointment that's passed in.
     * @return int
     */
    private int find(Appointment appointment) {
        for (int i = 0; i < size; i++) {
            if (appointments[i].equals(appointment)) {
                return i;
            }

        }
        return NOT_FOUND;
    }

    /**
     * Method that increases the length of the Array when needed.
     */
    private void grow() {
        Appointment[] newAppointments = new Appointment[appointments.length + GROWTH_FACTOR];
        for (int i = 0; i < size; i++) {
            newAppointments[i] = appointments[i];
        }
        appointments = newAppointments;
    }

    /**
     * Method that checks if clinic.Appointment is contained in the list.
     * @param appointment Passed in OBJ
     * @return Boolean
     */
    public boolean contains(Appointment appointment) {
        return find(appointment) != NOT_FOUND;
    }

    /**
     * Method to add new appointment to the clinic.List.
     * @param appointment Passed in OBJ.
     */
    public void add(Appointment appointment) {
        if (size == appointments.length) {
            grow();
        }
        appointments[size++] = appointment;
    }

    /**
     * Method to remove an appointment from the list.
     * @param appointment Passed in OBJ
     */
    public void remove(Appointment appointment) {
        int index = find(appointment);
        if (index == NOT_FOUND) {
            return;
        }
        for (int i = index; i < size - 1; i++) {
            appointments[i] = appointments[i + 1];
        }
        appointments[--size] = null;
    }

    /**
     * Getter method to return the size.
     * @return int
     */
    public int getSize(){
        return size;
    }

    /**
     * Method to return the index of the given clinic.Appointment.
     * @param index
     * @return
     */
    public Appointment get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds.");
        }
        return appointments[index];
    }

    /**
     * Method that clears the clinic.List.
     */
    public void clear() {
        for (int i = 0; i < size; i++) {
            appointments[i] = null;
        }
        size = 0;
    }

    /**
     * Method to help printed the Sorted clinic.List by clinic.Patient.
     */
    public void printByPatient() {
        sortByPatient();
        System.out.println("\n** Appointments ordered by patient/date/time **");
        for (int i = 0; i < size; i++) {
            System.out.println(appointments[i].toString());
        }
        System.out.print("** end of list **\n");
    }

    /**
     * Method to help print the Sorted clinic.List by clinic.Location.
     */
    public void printByLocation() {
        sortByLocation();
        System.out.println("\n** Appointments ordered by county/date/time **");
        for (int i = 0; i < size; i++) {
            System.out.println(appointments[i].toString());
        }
        System.out.print("** end of list **\n");
    }

    /**
     * Method to print the Sorted clinic.List by clinic.Appointment.
     */
    public void printByAppointment() {
        sortByAppointment();
        System.out.println("\n** Appointments ordered by date/time/provider **");
        for (int i = 0; i < size; i++) {
            System.out.println(appointments[i].toString());
        }
        System.out.print("** end of list **\n");
    }

    /**
     * Method that uses a sorting algorithm to sort by patient.
     */
    private void sortByPatient() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                Profile patient1 = appointments[j].getPatient();
                Profile patient2 = appointments[j + 1].getPatient();

                int comparisonResult = patient1.compareTo(patient2);

                // If patients are identical, compare appointment date and time
                if (comparisonResult == 0) {
                    // Compare appointment dates
                    comparisonResult = appointments[j].getDate().compareTo(appointments[j + 1].getDate());

                    if (comparisonResult == 0) {
                        // Compare timeslots if dates are the same
                        comparisonResult = appointments[j].getTimeslot().compareTo(appointments[j + 1].getTimeslot());
                    }
                }

                // Swap if the current element is "greater" than the next element
                if (comparisonResult > 0) {
                    Appointment temp = appointments[j];
                    appointments[j] = appointments[j + 1];
                    appointments[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Method that uses a Sorting algorithm to sort by clinic.Location.
     */
    private void sortByLocation() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                String county1 = appointments[j].getProvider().getLocation().getCounty();
                String county2 = appointments[j + 1].getProvider().getLocation().getCounty();

                int comparisonResult = county1.compareToIgnoreCase(county2);

                if (comparisonResult == 0) {
                    comparisonResult = appointments[j].getDate().compareTo(appointments[j + 1].getDate());

                    if (comparisonResult == 0) {
                        comparisonResult = appointments[j].getTimeslot().compareTo(appointments[j + 1].getTimeslot());
                    }
                }
                if (comparisonResult > 0) {
                    Appointment temp = appointments[j];
                    appointments[j] = appointments[j + 1];
                    appointments[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Method that uses a sorting algorithm to sort by clinic.Appointment.
     */
    private void sortByAppointment() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                int comparisonResult = appointments[j].getDate().compareTo(appointments[j + 1].getDate());

                if (comparisonResult == 0) {
                    comparisonResult = appointments[j].getTimeslot().compareTo(appointments[j + 1].getTimeslot());

                    if (comparisonResult == 0) {
                        String providerName1 = appointments[j].getProvider().getName();
                        String providerName2 = appointments[j + 1].getProvider().getName();
                        comparisonResult = providerName1.compareToIgnoreCase(providerName2);
                    }
                }
                if (comparisonResult > 0) {
                    Appointment temp = appointments[j];
                    appointments[j] = appointments[j + 1];
                    appointments[j + 1] = temp;
                }
            }
        }
    }

}
