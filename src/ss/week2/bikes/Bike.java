package ss.week2.bikes;

/**
 * Class for a rentable bike in a bikeshare system.
 */
public class Bike {
    private final int number;
    private Rider rider;
    public Bike(int number) {
        this.number = number;
        this.rider = null;
    }

    /**
     * Returns the bike's number.
     * @return bike's number
     */
    public int getNumber() {
        return number;
    }

    /**
     * Returns the bike's current rider.
     * @return bike's current rider, or null if none
     */
    public Rider getRider() {
        return rider;
    }

    /**
     * Sets the bike's current rider.
     * @param rider rider to assign the bike to
     */
    void setRider(Rider rider) {
        this.rider = rider;
    }

    @Override
    public String toString() {
        return "Bike " + number;
    }
}