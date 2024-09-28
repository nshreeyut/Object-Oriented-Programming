
public class Profile implements Comparable<Profile> {
    private String fname; // First name of the patient
    private String lname; // Last name of the patient
    private Date dob;     // Date of birth of the patient


    public Profile(String fname, String lname, Date dob) {
        this.fname = fname;
        this.lname = lname;
        this.dob = dob;
    }

    public String getFname() {
        return fname;
    }

    public String getLname() {
        return lname;
    }

    public Date getDob() {
        return dob;
    }


//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) return true;
//        if (obj == null || getClass() != obj.getClass()) return false;
//
//        Profile other = (Profile) obj;
//        return fname.equalsIgnoreCase(other.fname) &&
//                lname.equalsIgnoreCase(other.lname) &&
//                dob.equals(other.dob);
//    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // Check if they are the same object
        if (obj == null || getClass() != obj.getClass()) return false; // Null or different class check

        Profile other = (Profile) obj;
        return this.fname.equalsIgnoreCase(other.fname) && // Case-insensitive first name comparison
                this.lname.equalsIgnoreCase(other.lname) && // Case-insensitive last name comparison
                this.dob.equals(other.dob); // Date of birth comparison using Date's equals method
    }

    @Override
    public String toString() {
        return String.format("%s %s %s", fname, lname, dob.toString());
    }

    @Override
    public int compareTo(Profile other) {
        int lastNameComparison = this.lname.compareToIgnoreCase(other.lname);
        if (lastNameComparison != 0) {
            return lastNameComparison;
        }

        int firstNameComparison = this.fname.compareToIgnoreCase(other.fname);
        if (firstNameComparison != 0) {
            return firstNameComparison;
        }

        return this.dob.compareTo(other.dob);
    }

    public static void main(String[] args) {
        // Test cases
        Profile p1 = new Profile("John", "Doe", new Date(1990, 1, 1));
        Profile p2 = new Profile("Jane", "Doe", new Date(1992, 5, 15));
        Profile p3 = new Profile("John", "Doe", new Date(1990, 1, 1));

        System.out.println(p1.equals(p2)); // Expected: false
        System.out.println(p1.equals(p3)); // Expected: true

        System.out.println(p1.compareTo(p2)); // Expected: <0 (because "John" < "Jane")
        System.out.println(p2.compareTo(p1)); // Expected: >0 (because "Jane" > "John")
        System.out.println(p1.compareTo(p3)); // Expected: 0 (because they are the same)
    }
}
