public class Patient implements Comparable<Patient> {
    private Profile profile; // The profile of the patient
    private Visit visits;    // A linked list of visits (completed appointments)

    public Patient(Profile profile) {
        this.profile = profile;
        this.visits = null; // Initially, there are no completed visits
    }

    public void addVisit(Appointment appointment) {
        Visit newVisit = new Visit(appointment);
        if (visits == null) {
            visits = newVisit;
        } else {
            Visit current = visits;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(newVisit);
        }
    }

    public int charge() {
        int totalCharge = 0;
        Visit current = visits;
        while (current != null) {
            totalCharge += current.getAppointment().getProvider().getSpecialty().getCharge();
            current = current.getNext();
        }
        return totalCharge;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Patient patient = (Patient) obj;
        return profile.equals(patient.profile);
    }

    @Override
    public String toString() {
        return profile.toString();
    }

    @Override
    public int compareTo(Patient other) {
        return profile.compareTo(other.profile);
    }


    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }

    public Visit getVisits() {
        return visits;
    }

    public void setVisits(Visit visits) {
        this.visits = visits;
    }
}
