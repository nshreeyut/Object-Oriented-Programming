public enum Timeslot {
    SLOT1(9, 0),
    SLOT2(10, 45),
    SLOT3(11, 15),
    SLOT4(13, 30),
    SLOT5(15, 0),
    SLOT6(16, 15);

    private final int hour;
    private final int minute;

    Timeslot(int hour, int minute) {
        this.hour = hour;
        this.minute = minute;
    }

    public int getHour(){
        return hour;
    }
    public int getMinute(){
        return minute;
    }

    public int getSlotNumber(){
        return this.ordinal() + 1;
    }

    @Override
    public String toString() {
        int hour12;
        if (hour == 0 || hour == 12) {
            hour12 = 12;
        } else if (hour > 12) {
            hour12 = hour - 12;
        } else {
            hour12 = hour;
        }

        String period;
        if (hour < 12) {
            period = "AM";
        } else {
            period = "PM";
        }

        return String.format("%02d:%02d %s", hour12, minute, period);
    }

}
