package clinic;

/** clinic.Provider Enum Class
 * @author Shreeyut
 * @author Andy
 */
public enum Provider {
    PATEL(Location.BRIDGEWATER, Specialty.FAMILY),
    LIM(Location.BRIDGEWATER, Specialty.PEDIATRICIAN),
    ZIMNES(Location.CLARK, Specialty.FAMILY),
    HARPER(Location.CLARK, Specialty.FAMILY),
    KAUR(Location.PRINCETON, Specialty.ALLERGIST),
    TAYLOR(Location.PISCATAWAY, Specialty.PEDIATRICIAN),
    RAMESH(Location.MORRISTOWN, Specialty.ALLERGIST),
    CERAVOLO(Location.EDISON, Specialty.PEDIATRICIAN);

    private final Location location;
    private final Specialty specialty;

    /**
     * Constructor with clinic.Location and clinic.Specialty
     * @param location clinic.Location of the provider
     * @param specialty clinic.Specialty of the provider.
     */
    Provider(Location location, Specialty specialty) {
        this.location = location;
        this.specialty = specialty;
    }

    /**
     * Returns the location
     * @return clinic.Location
     */
    public Location getLocation() {
        return location;
    }

    /**
     * Returns the clinic.Specialty
     * @return clinic.Specialty
     */
    public Specialty getSpecialty(){
        return specialty;
    }

    /**
     * Returns the String representation of the provider.
     * @return String
     */
    public String getName(){
        return name();
    }

    /**
     * Returns the String representation of the provider.
     * @return String
     */
    @Override
    public String toString() {
        return String.format("%s, %s, %s", this.name(), location.getCity(), specialty);
    }
}