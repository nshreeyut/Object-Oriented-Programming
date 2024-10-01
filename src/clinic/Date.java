package clinic;

/** clinic.Date Class
 * @author Shreeyut
 * @author Andy
 */
import java.util.Calendar;

public class Date implements Comparable<Date> {
    private int year;
    private int month;
    private int day;

    /**
     * Constructor to initialize the given variables.
     * @param year Year of the clinic.Date
     * @param month Month of the clinic.Date
     * @param day Day of the date
     */
    public Date(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    /**
     * Method to check if the provided date is a Valid date.
     * @return Boolean
     */
    public boolean isValid() {
        Calendar calendar = Calendar.getInstance();
        calendar.setLenient(false);
        try {
            calendar.set(year, month - 1, day);
            calendar.getTime();
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * Method that compares to two given dates
     * @param other the object to be compared.
     * @return -1. 0, 1
     */
    @Override
    public int compareTo(Date other) {
        if (this.year != other.year) {
            return this.year - other.year;
        }
        if (this.month != other.month) {
            return this.month - other.month;
        }
        return this.day - other.day;
    }

    /**
     * Method that checks if the two given dates are equal
     * @param obj
     * @return Boolean
     */
    @Override
    public boolean equals(Object obj){
        if(obj == this){
            return true;
        }
        if(!(obj instanceof Date d)){
            return false;
        }
        return this.day == d.day && this.month == d.month && this.year == d.year;
    }

    /**
     * Method to return the date in String format.
     * @return String
     */
    @Override
    public String toString() {
        return month + "/" + day + "/" + year;
    }

    /**
     * Method to check if the given date is more than six months ahead.
     * @return Boolean
     */
    public boolean isMoreThanSixMonthsAhead() {
        Calendar now = Calendar.getInstance();
        Calendar future = Calendar.getInstance();
        future.set(year, month - 1, day);

        now.add(Calendar.MONTH, 6);
        return future.after(now);
    }

    /**
     * Method to check if the given date is in the Past.
     * @return Boolean
     */
    public boolean isInPast() {
        Calendar now = Calendar.getInstance();
        Calendar date = Calendar.getInstance();
        date.set(year, month - 1, day);

        return date.before(now);
    }

    /**
     * Method to check if the given date is a Future clinic.Date.
     * @return Boolean
     */
    public boolean isFutureDate() {
        Calendar today = Calendar.getInstance();

        Calendar dateToCheck = Calendar.getInstance();
        dateToCheck.set(Calendar.YEAR, this.year);
        dateToCheck.set(Calendar.MONTH, this.month - 1);
        dateToCheck.set(Calendar.DAY_OF_MONTH, this.day);

        return dateToCheck.after(today);
    }

    /**
     * Method to check if the given date falls on a weekend.
     * @return Boolean
     */
    public boolean isWeekend() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month - 1, day);

        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        return (dayOfWeek == Calendar.SATURDAY || dayOfWeek == Calendar.SUNDAY);
    }

    /**
     * TESTBED MAIN TO TEST ALL THE POSSIBLE DATE CASES.
     * @param args argument that is passed in.
     */
    public static void main(String[] args) {
        Date Date1 = new Date(2024, 2, 29); // Leap year, valid date
        Date Date2 = new Date(2021, 12, 31); // End of the year, valid date
        Date Date3 = new Date(2023, 2, 29); // Non-leap year, invalid date
        Date Date4 = new Date(2019, 4, 31); // April has 30 days, invalid date
        Date Date5 = new Date(2022, 13, 1); // Invalid month (13th month)
        Date Date6 = new Date(2017, 6, 0);  // Invalid day (0th day)

        System.out.println(Date1 + " is " + (Date1.isValid() ? "valid" : "invalid")); // Expected: valid
        System.out.println(Date2 + " is " + (Date2.isValid() ? "valid" : "invalid")); // Expected: valid
        System.out.println(Date3 + " is " + (Date3.isValid() ? "valid" : "invalid")); // Expected: invalid
        System.out.println(Date4 + " is " + (Date4.isValid() ? "valid" : "invalid")); // Expected: invalid
        System.out.println(Date5 + " is " + (Date5.isValid() ? "valid" : "invalid")); // Expected: invalid
        System.out.println(Date6 + " is " + (Date6.isValid() ? "valid" : "invalid")); // Expected: invalid
    }
}
