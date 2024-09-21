import java.util.Scanner;
import java.util.StringTokenizer;

public class Scheduler {

    private List appointmets; // Assuming List is a class to manage appointments

    public Scheduler() {
         appointmets = new List(); // Initialize your appointment list here
    }

    public void run() {
        System.out.println("Scheduler is running.");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                continue;
            }

            StringTokenizer tokenizer = new StringTokenizer(input, ",");
            String commandInput = tokenizer.nextToken();

            switch (commandInput) {
                case "S":

                    break;
                case "C":

                    break;
                case "R":

                    break;
                case "PA":
                    appointmets.printByAppointment();
                    break;
                case "PP":
                    appointmets.printByPatient();
                    break;
                case "PL":
                    appointmets.printByLocation();
                    break;
                case "PS":

                    break;
                case "Q":
                    System.out.println("Scheduler terminated.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid command.");
            }
        }
    }
}