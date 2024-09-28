public class List {
    private static final int INITIAL_CAPACITY = 4; // Initial capacity of the list
    private static final int GROWTH_FACTOR = 4;    // Amount to grow the list when needed
    private static final int NOT_FOUND = -1;       // Constant to indicate an appointment was not found

    private Appointment[] appointments;  // Array to hold the appointments
    private int size;                    // Number of appointments in the array


    public List() {
        appointments = new Appointment[INITIAL_CAPACITY];
        size = 0;
    }

    private int find(Appointment appointment) {
        for (int i = 0; i < size; i++) {
            if (appointments[i].equals(appointment)) {
                return i;
            }

        }
        return NOT_FOUND;
    }

    private void grow() {
        Appointment[] newAppointments = new Appointment[appointments.length + GROWTH_FACTOR];
        for (int i = 0; i < size; i++) {
            newAppointments[i] = appointments[i];
        }
        appointments = newAppointments;
    }

    public boolean contains(Appointment appointment) {
        return find(appointment) != NOT_FOUND;
    }

    public void add(Appointment appointment) {
        if (size == appointments.length) {
            grow();
        }
        appointments[size++] = appointment;
    }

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
    public int getSize(){
        return size;
    }

    public Appointment get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds.");
        }
        return appointments[index];
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            appointments[i] = null;
        }
        size = 0;
    }

    public void printByPatient() {
        sortByPatient();
        for (int i = 0; i < size; i++) {
            System.out.println(appointments[i].toString());
        }
    }

    public void printByLocation() {
        sortByLocation();
        for (int i = 0; i < size; i++) {
            System.out.println(appointments[i].toString());
        }
    }

    public void printByAppointment() {
        sortByAppointment();
        for (int i = 0; i < size; i++) {
            System.out.println(appointments[i].toString());
        }
    }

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

    private void sortByLocation() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (appointments[j].getProvider().getLocation().compareTo(appointments[j + 1].getProvider().getLocation()) > 0) {
                    Appointment temp = appointments[j];
                    appointments[j] = appointments[j + 1];
                    appointments[j + 1] = temp;
                }
            }
        }
    }


    private void sortByAppointment() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (appointments[j].compareTo(appointments[j + 1]) > 0) {
                    Appointment temp = appointments[j];
                    appointments[j] = appointments[j + 1];
                    appointments[j + 1] = temp;
                }
            }
        }
    }
    private void sortByProvider() {
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (appointments[j].getProvider().compareTo(appointments[j + 1].getProvider()) > 0) {
                    Appointment temp = appointments[j];
                    appointments[j] = appointments[j + 1];
                    appointments[j + 1] = temp;
                }
            }
        }
    }
}
