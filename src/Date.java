import java.util.Calendar;

public class Date implements Comparable<Date> {
    private int year;
    private int month;
    private int day;

    // Constructor to initialize the date
    public Date(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    // Method to check if the date is valid
    public boolean isValid() {
        Calendar calendar = Calendar.getInstance();
        calendar.setLenient(false); // Enable strict date validation
        try {
            calendar.set(year, month - 1, day); // month - 1 because Calendar months are 0-based
            calendar.getTime(); // Will throw an exception if the date is invalid
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    // Method to compare two dates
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

    @Override
    public String toString() {
        return month + "/" + day + "/" + year;
    }

    // Public method to check if the date is more than six months ahead
    public boolean isMoreThanSixMonthsAhead() {
        Calendar now = Calendar.getInstance();
        Calendar future = Calendar.getInstance();
        future.set(year, month - 1, day);

        now.add(Calendar.MONTH, 6);
        return future.after(now);
    }

    // Public method to check if the date is in the past
    public boolean isInPast() {
        Calendar now = Calendar.getInstance();
        Calendar date = Calendar.getInstance();
        date.set(year, month - 1, day);

        return date.before(now);
    }

    public boolean isFutureDate() {
        Calendar today = Calendar.getInstance();

        Calendar dateToCheck = Calendar.getInstance();
        dateToCheck.set(Calendar.YEAR, this.year);
        dateToCheck.set(Calendar.MONTH, this.month - 1);
        dateToCheck.set(Calendar.DAY_OF_MONTH, this.day);

        return dateToCheck.after(today);
    }

    // Public method to check if the date is on a weekend
    public boolean isWeekend() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month - 1, day);

        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        return (dayOfWeek == Calendar.SATURDAY || dayOfWeek == Calendar.SUNDAY);
    }

}
