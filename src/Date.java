public class Date implements Comparable<Date>{
    public static final int QUADRENNIAL = 4;
    public static final int CENTENNIAL = 100;
    public static final int QUARTERCENTENNIAL = 400;
    public static final int[] LONGMONTH = {1, 3, 5, 7, 8, 10, 12};
    public static final int LONGMONTHLENGTH = 31;
    public static final int NUMMONTHSINYEAR = 12;
    public static final int FEBRUARY = 2;

    int numDaysLeapYear = 29;
    int numDaysNotLeapYear = 28;
    int numDaysMonth = 30;
    private int year;
    private int month;
    private int day;


    public boolean isValid() {
        if (this.year < 1 || this.month < 1 || this.month > NUMMONTHSINYEAR || this.day < 1) {
            return false;
        }
        if (isFutureDate()) {
            return false;
        }
        boolean isLeapYear = isLeapYear(this.year);
        if (this.month == FEBRUARY) {
            return (isLeapYear && this.day <= numDaysLeapYear) || (!isLeapYear && this.day <= numDaysNotLeapYear);
        } else if (isThirtyOneDayMonth(this.month)) {
            return this.day <= LONGMONTHLENGTH;
        } else {
            return this.day <= numDaysMonth;
        }

    }

    @Override
    public int compareTo(Date other) {
        // First compare years
        if (this.year != other.year) {
            return this.year - other.year;
        }
        // If years are equal, compare months
        else if (this.month != other.month) {
            return this.month - other.month;
        }
        // If both years and months are equal, compare days
        else {
            return this.day - other.day;
        }
    }


    @Override
    public String toString() {
        return month + "/" + day + "/" + year;
    }

    public Date(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public Date() {
        // Manually setting the current date using system time
        java.time.LocalDate currentDate = java.time.LocalDate.now();
        this.year = currentDate.getYear();
        this.month = currentDate.getMonthValue();
        this.day = currentDate.getDayOfMonth();
    }

    private boolean isThirtyOneDayMonth(int month){
        for (int i = 0; i < LONGMONTH.length; i++) {
            if (month == LONGMONTH[i]) {
                return true;
            }
        }
        return false;
    }

    private boolean isFutureDate() {
        Date today = new Date(); // Get today's date

        // Compare year, month, and day
        if (this.year > today.year) {
            return true;
        } else if (this.year == today.year && this.month > today.month) {
            return true;
        } else if (this.year == today.year && this.month == today.month && this.day > today.day) {
            return true;
        }

        return false; // Date is not in the future
    }

    private boolean isLeapYear(int year) {
        if (year % QUADRENNIAL == 0) {
            if (year % CENTENNIAL == 0) {
                return year % QUARTERCENTENNIAL == 0;
            } else {
                return true;
            }
        } else {
            return false;
        }
    }

    public boolean isWeekend() {
        // January and February are considered as months 13 and 14 of the previous year
        int adjustedMonth = (this.month - 3 + NUMMONTHSINYEAR) % NUMMONTHSINYEAR + 1;
        int adjustedYear = this.year - (adjustedMonth > 10 ? 1 : 0);

        int q = this.day;
        int m = adjustedMonth;
        int K = adjustedYear % 100; // The year of the century
        int J = adjustedYear / 100; // The zero-based century (actually floor(year / 100))

        int h = (q + (13 * (m + 1)) / 5 + K + (K / 4) + (J / 4) + 5 * J) % 7;

        // h will be: 0 = Saturday, 1 = Sunday, 2 = Monday, ..., 6 = Friday
        return h == 0 || h == 1;
    }
}
