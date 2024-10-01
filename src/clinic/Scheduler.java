package clinic;

/** clinic.Scheduler Class
 * @author Shreeyut
 * @author Andy
 */
import java.util.Scanner;
import java.util.StringTokenizer;

public class Scheduler {
    private List appointmentList;
    private MedicalRecord medicalRecord;

    /**
     * Constructor for the clinic.Scheduler using clinic.List and clinic.MedicalRecord
     */
    public Scheduler() {
        appointmentList = new List();
        medicalRecord = new MedicalRecord();
    }

    /**
     * Starts the clinic.Scheduler, allowing people to input the Command.
     */
    public void run() {
        System.out.println("Scheduler is running.");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String commandLine = scanner.nextLine().trim();
            if (commandLine.isEmpty()) {
                System.out.println("Invalid command!");
                continue;
            }
            StringTokenizer tokenizer = new StringTokenizer(commandLine, ",");
            String command = tokenizer.nextToken();
            switch (command) {
                case "S":
                    scheduleAppointment(tokenizer);
                    break;
                case "C":
                    cancelAppointment(tokenizer);
                    break;
                case "R":
                    rescheduleAppointment(tokenizer);
                    break;
                case "PA":
                    if (appointmentList.getSize() == 0) {
                        System.out.println("The schedule calendar is empty.");
                    } else {
                        appointmentList.printByAppointment();
                    }
                    break;
                case "PP":
                    if (appointmentList.getSize() == 0) {
                        System.out.println("The schedule calendar is empty.");
                    } else {
                        appointmentList.printByPatient();
                    }
                    break;
                case "PL":
                    if (appointmentList.getSize() == 0) {
                        System.out.println("The schedule calendar is empty.");
                    } else {
                        appointmentList.printByLocation();
                    }
                    break;
                case "PS":
                    displayBillingStatements();
                    break;
                case "Q":
                    System.out.println("Scheduler is terminated.");
                    return;
                default:
                    System.out.println("Invalid command!");
                    break;
            }
        }
    }

    /**
     * Schedules a new appointment based in the input String.
     * @param tokenizer Tokenizer contains appointment details.
     */
    private void scheduleAppointment(StringTokenizer tokenizer) {
        try {
            Date appointmentDate = parseDate(tokenizer.nextToken(), true);
            Timeslot timeslot = parseTimeslot(tokenizer.nextToken());
            String firstName = tokenizer.nextToken();
            String lastName = tokenizer.nextToken();
            Date dob = parseDate(tokenizer.nextToken(), false);
            Profile patientProfile = new Profile(firstName, lastName, dob);
            Provider provider = parseProvider(tokenizer.nextToken());

            Appointment newAppointment = new Appointment(appointmentDate, timeslot, patientProfile, provider);

            if (appointmentList.contains(newAppointment)) {
                System.out.println(firstName + " " + lastName + " " + dob + " has an existing appointment at the same time slot.");
                return;
            }

            if (isTimeslotBooked(appointmentDate, timeslot, provider)) {
                return;
            }

            appointmentList.add(newAppointment);
            completeAppointment(newAppointment);
            System.out.printf("%s %s %s %s [%s, %s, %s %s, %s] booked.\n",
                    appointmentDate, timeslot, firstName + " " + lastName, dob, provider.getName(), provider.getLocation().getCity(),
                    provider.getLocation().getCounty(), provider.getLocation().getZip(), provider.getSpecialty());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Cancels an existing appointment based in the input.
     * Removes appointment from both clinic.List and Medical Record
     * @param tokenizer contains appointment details
     */
    private void cancelAppointment(StringTokenizer tokenizer) {
        try {
            Date date = parseDate(tokenizer.nextToken(), true);
            Timeslot timeslot = parseTimeslot(tokenizer.nextToken());
            String firstName = tokenizer.nextToken();
            String lastName = tokenizer.nextToken();
            Date dob = parseDate(tokenizer.nextToken(), false);
            Profile patientProfile = new Profile(firstName, lastName, dob);
            Provider provider = parseProvider(tokenizer.nextToken());


            Appointment appointmentToCancel = new Appointment(date, timeslot, patientProfile, provider);
            if (appointmentList.contains(appointmentToCancel)) {
                appointmentList.remove(appointmentToCancel);
                removeAppointmentFromMedicalRecord(appointmentToCancel);
                System.out.printf("%s %s %s %s has been canceled.\n", date, timeslot, firstName + " " + lastName, dob);
            } else {
                System.out.printf("%s %s %s %s does not exist.\n", date, timeslot, firstName + " " + lastName, dob);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Reschedules an existing appointment to a different timeslot.
     * Updates both appointment list and medical record.
     * @param tokenizer Contains new and old appointment details.
     */
    private void rescheduleAppointment(StringTokenizer tokenizer) {
        try {
            // Parse original appointment details
            Date date = parseDate(tokenizer.nextToken(), true);
            Timeslot oldTimeslot = parseTimeslot(tokenizer.nextToken());
            String firstName = tokenizer.nextToken();
            String lastName = tokenizer.nextToken();
            Date dob = parseDate(tokenizer.nextToken(), false);
            Profile patientProfile = new Profile(firstName, lastName, dob);

            Appointment existingAppointment = findAppointmentWithoutProvider(date, oldTimeslot, firstName, lastName, dob);
            if (existingAppointment == null) {
                System.out.printf("%s %s %s %s does not exist.\n", date, oldTimeslot, firstName + " " + lastName, dob);
                return;
            }

            int newTimeslotNumber = Integer.parseInt(tokenizer.nextToken());
            Timeslot newTimeslot;
            try {
                newTimeslot = Timeslot.valueOf("SLOT" + newTimeslotNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(newTimeslotNumber + " is not a valid time slot.");
                return;
            }

            Provider provider = existingAppointment.getProvider();

            if (isTimeslotBooked(date, newTimeslot, provider)) {
                return;
            }

            appointmentList.remove(existingAppointment);
            Appointment newAppointment = new Appointment(date, newTimeslot, patientProfile, provider);
            appointmentList.add(newAppointment);
            updateAppointmentInMedicalRecord(existingAppointment, newAppointment);
            System.out.printf("Rescheduled to %s %s %s %s [%s, %s, %s %s, %s]\n",
                    date, newTimeslot, firstName + " " + lastName, dob,
                    provider.getName(), provider.getLocation().getCity(),
                    provider.getLocation().getCounty(), provider.getLocation().getZip(), provider.getSpecialty());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Displays teh billing statement for all patients.
     */
    private void displayBillingStatements() {
        if (medicalRecord.getSize() == 0) {
            System.out.println("No completed appointments found.");
            return;
        }
        Patient[] sortedPatients = getSortedPatients(medicalRecord);

        System.out.println("\n** Billing statement ordered by patient **");
        for (int i = 0; i < sortedPatients.length; i++) {
            if (sortedPatients[i] == null) continue;

            double totalCharge = calculateTotalCharge(sortedPatients[i]);
            System.out.printf("(%d) %s [amount due: $%,.2f]\n",
                    i + 1, sortedPatients[i].getProfile().toString(), totalCharge);
        }
        System.out.println("** end of list **");
        clearAppointmentCalendar();
    }

    /**
     * Completes the appointment by adding it to the medical record.
     * @param appointment clinic.Appointment to be added.
     */
    private void completeAppointment(Appointment appointment) {
        Profile patientProfile = appointment.getPatient();
        Patient patient = medicalRecord.findPatient(patientProfile);

        if (patient == null) {
            patient = new Patient(patientProfile);
            medicalRecord.add(patient);
        }

        patient.addVisit(appointment);
    }

    /**
     * Removes an appointment from medical record
     * @param appointment clinic.Appointment to be removed
     */
    private void removeAppointmentFromMedicalRecord(Appointment appointment) {
        Profile patientProfile = appointment.getPatient();
        Patient patient = medicalRecord.findPatient(patientProfile);

        if (patient != null) {
            patient.removeVisit(appointment);
        }
    }

    /**
     * Updates medical record by removing old appointment and adding new one.
     * @param oldAppointment Old appointment to remove
     * @param newAppointment new appointment to add
     */
    private void updateAppointmentInMedicalRecord(Appointment oldAppointment, Appointment newAppointment) {
        removeAppointmentFromMedicalRecord(oldAppointment);
        completeAppointment(newAppointment);
    }

    /**
     * Clears both appointment list and medical record.
     */
    private void clearAppointmentCalendar() {
        appointmentList.clear();
        medicalRecord.clear();
    }

    /**
     * Parses a date from String.
     * @param dateStr String with the date
     * @param isAppointmentDate True if it is AppointmentDate, False of DOB
     * @return Parsed clinic.Date obj.
     */
    private Date parseDate(String dateStr, boolean isAppointmentDate) {
        String[] parts = dateStr.split("/");
        if (parts.length != 3) throw new IllegalArgumentException("Invalid date format.");
        int month = Integer.parseInt(parts[0]);
        int day = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        boolean dateDeez = isAppointmentDate;
        Date date = new Date(year, month, day);
        if(dateDeez){
            if (!date.isValid()) {
                throw new IllegalArgumentException(String.format("Appointment date: %s is not a valid calendar date.", dateStr));
            }
            if (isAppointmentDate) { // Additional checks only for appointment dates
                if (date.isInPast()) {
                    throw new IllegalArgumentException(String.format("Appointment date: %s is today or a date before today.", dateStr));
                }
                if (date.isMoreThanSixMonthsAhead()) {
                    throw new IllegalArgumentException(String.format("Appointment date: %s is not within six months.", dateStr));
                }
                if (date.isWeekend()) {
                    throw new IllegalArgumentException(String.format("Appointment date: %s is Saturday or Sunday.", dateStr));
                }
            }
        } else {
            if (!date.isValid()){
                throw new IllegalArgumentException(String.format("Patient dob: %s is not a valid calendar date.", dateStr));
            }
            if (date.isFutureDate()) {
                throw new IllegalArgumentException(String.format("Patient dob: %s is today or a date after today.", dateStr));
            }
        }
        return date;
    }

    /**
     * Parses a time slot from String.
     * @param timeslotStr String representing the timeslot number.
     * @return corresponding timeslot obj.
     */
    private Timeslot parseTimeslot(String timeslotStr) {
        try {
            int slotNumber = Integer.parseInt(timeslotStr);
            return Timeslot.valueOf("SLOT" + slotNumber);
        } catch (Exception e) {
            throw new IllegalArgumentException(timeslotStr + " is not a valid time slot.");
        }
    }

    /**
     * Parses a provider from a String.
     * @param providerStr The Strong that represents the provider.
     * @return Corresponding clinic.Provider obj
     */
    private Provider parseProvider(String providerStr) {
        try {
            return Provider.valueOf(providerStr.toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException( providerStr + " - provider doesn't exist.");
        }
    }

    /**
     * Checks if a given timeslot is already booked for the specified provider on a specific date.
     * @param appointmentDate date of the appointment.
     * @param timeslot timeslot to check
     * @param provider provider for appointment.
     * @return true if the timeslot is booked, false otherwise.
     */
    private boolean isTimeslotBooked(Date appointmentDate, Timeslot timeslot, Provider provider) {
        for (int i = 0; i < appointmentList.getSize(); i++) {
            Appointment existingAppointment = appointmentList.get(i);
            if (existingAppointment.getDate().equals(appointmentDate) &&
                    existingAppointment.getTimeslot().equals(timeslot) &&
                    existingAppointment.getProvider().equals(provider)) {

                System.out.printf("[%s, %s, %s %s, %s] is not available at slot %d.\n",
                        provider.getName(),
                        provider.getLocation().getCity(),
                        provider.getLocation().getCounty(),
                        provider.getLocation().getZip(),
                        provider.getSpecialty(),
                        timeslot.getSlotNumber());

                return true;
            }
        }
        return false;
    }

    /**
     * Finds an appointment without specifying a provider based on the date, timeslot, and patient's details.
     * @param appointmentDate date of the appointment
     * @param timeslot timeslot of the appointment
     * @param firstName name of the patient
     * @param lastName last name of the patient
     * @param dob dob of the patient
     * @return clinic.Appointment Obj
     */
    private Appointment findAppointmentWithoutProvider(Date appointmentDate, Timeslot timeslot, String firstName, String lastName, Date dob) {
        for (int i = 0; i < appointmentList.getSize(); i++) {
            Appointment appointment = appointmentList.get(i);
            Profile patientProfile = appointment.getPatient();

            if (appointment.getDate().equals(appointmentDate) &&
                    appointment.getTimeslot().equals(timeslot) &&
                    patientProfile.getFname().equals(firstName) &&
                    patientProfile.getLname().equals(lastName) &&
                    patientProfile.getDob().equals(dob)) {
                return appointment;
            }
        }
        return null;
    }

    /**
     * Calculate the total charge of the patient.
     * @param patient Person who's total charge is calculated.
     * @return the total charge
     */
    private double calculateTotalCharge(Patient patient) {
        return patient.charge();
    }

    /**
     * Sort alphabetically by their patient profile
     * @param medicalRecord Record from which patient are retrieved.
     * @return a stored array of patients
     */
    private Patient[] getSortedPatients(MedicalRecord medicalRecord) {
        Patient[] patients = new Patient[medicalRecord.getSize()];

        for (int i = 0; i < medicalRecord.getSize(); i++) {
            patients[i] = medicalRecord.getPatients()[i];
        }

        for (int i = 0; i < patients.length - 1; i++) {
            for (int j = 0; j < patients.length - i - 1; j++) {
                if (patients[j].compareTo(patients[j + 1]) > 0) {
                    Patient temp = patients[j];
                    patients[j] = patients[j + 1];
                    patients[j + 1] = temp;
                }
            }
        }
        return patients;
    }
}
