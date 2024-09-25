import java.util.Scanner;
import java.util.StringTokenizer;

public class Scheduler {
    private List appointmentList;

    public Scheduler() {
        appointmentList = new List();
    }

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
                        printAppointmentsByDateTime();
                    }
                    break;
                case "PP":
                    if (appointmentList.getSize() == 0) {
                        System.out.println("The schedule calendar is empty.");
                    } else {
                        printAppointmentsByPatient();
                    }
                    break;
                case "PL":
                    if (appointmentList.getSize() == 0) {
                        System.out.println("The schedule calendar is empty.");
                    } else {
                        printAppointmentsByLocation();
                    }
                    break;
                case "Q":
                    System.out.println("Scheduler terminated.");
                    return;
                default:
                    System.out.println("Invalid command!");
                    break;
            }
        }
    }


    private void scheduleAppointment(StringTokenizer tokenizer) {
        try {
            Date date = parseDate(tokenizer.nextToken());
            Timeslot timeslot = parseTimeslot(tokenizer.nextToken());
            String firstName = tokenizer.nextToken();
            String lastName = tokenizer.nextToken();
            Date dob = parseDate(tokenizer.nextToken());
            Profile patientProfile = new Profile(firstName, lastName, dob);
            Provider provider = parseProvider(tokenizer.nextToken());

            Appointment newAppointment = new Appointment(date, timeslot, patientProfile, provider);
            if (appointmentList.contains(newAppointment)) {
                System.out.println("Appointment already exists.");
            } else {
                appointmentList.add(newAppointment);
                System.out.printf("%s %s %s [%s, %s, %s %s, %s] booked.\n", date, timeslot, firstName + " " + lastName, dob, provider.getLocation().getCity(), provider.getLocation().getCounty(), provider.getLocation().getZip(), provider.getSpecialty());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void cancelAppointment(StringTokenizer tokenizer) {
        try {
            Date date = parseDate(tokenizer.nextToken());
            Timeslot timeslot = parseTimeslot(tokenizer.nextToken());
            String firstName = tokenizer.nextToken();
            String lastName = tokenizer.nextToken();
            Date dob = parseDate(tokenizer.nextToken());
            Profile patientProfile = new Profile(firstName, lastName, dob);

            Appointment appointmentToCancel = new Appointment(date, timeslot, patientProfile, null);
            if (appointmentList.contains(appointmentToCancel)) {
                appointmentList.remove(appointmentToCancel);
                System.out.printf("%s %s %s %s has been canceled.\n", date, timeslot, firstName + " " + lastName, dob);
            } else {
                System.out.printf("%s %s %s %s does not exist.\n", date, timeslot, firstName + " " + lastName, dob);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void rescheduleAppointment(StringTokenizer tokenizer) {
        try {
            Date date = parseDate(tokenizer.nextToken());
            Timeslot oldTimeslot = parseTimeslot(tokenizer.nextToken());
            String firstName = tokenizer.nextToken();
            String lastName = tokenizer.nextToken();
            Date dob = parseDate(tokenizer.nextToken());
            Profile patientProfile = new Profile(firstName, lastName, dob);
            Timeslot newTimeslot = parseTimeslot(tokenizer.nextToken());

            Appointment oldAppointment = new Appointment(date, oldTimeslot, patientProfile, null);
            if (appointmentList.contains(oldAppointment)) {
                appointmentList.remove(oldAppointment);
                Appointment newAppointment = new Appointment(date, newTimeslot, patientProfile, null);
                appointmentList.add(newAppointment);
                System.out.println("Appointment rescheduled.");
            } else {
                System.out.println("Appointment not found.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }


    private void printAppointmentsByDateTime() {
        appointmentList.printByAppointment();
    }


    private void printAppointmentsByPatient() {
        appointmentList.printByPatient();
    }

    private void printAppointmentsByLocation() {
        appointmentList.printByLocation();
    }


    private Date parseDate(String dateStr) {
        String[] parts = dateStr.split("/");
        if (parts.length != 3) throw new IllegalArgumentException("Invalid date format.");
        int month = Integer.parseInt(parts[0]);
        int day = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        Date date = new Date(year, month, day);

        if (!date.isValid()) {
            throw new IllegalArgumentException(String.format("Appointment date: %s is not a valid calendar date.", dateStr));
        }

        Date today = new Date();
        if (date.compareTo(today) <= 0) {
            throw new IllegalArgumentException(String.format("Appointment date: %s is today or a date before today.", dateStr));
        }

        if (date.isWeekend()) {
            throw new IllegalArgumentException(String.format("Appointment date: %s is Saturday or Sunday.", dateStr));
        }

        return date;
    }

    private Timeslot parseTimeslot(String timeslotStr) {
        try {
            int slotNumber = Integer.parseInt(timeslotStr);
            return Timeslot.valueOf("SLOT" + slotNumber);
        } catch (Exception e) {
            throw new IllegalArgumentException(timeslotStr + " is not a valid time slot.");
        }
    }

    private Provider parseProvider(String providerStr) {
        try {
            return Provider.valueOf(providerStr.toUpperCase());
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid provider.");
        }
    }
}
