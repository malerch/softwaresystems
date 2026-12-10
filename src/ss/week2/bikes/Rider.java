package ss.week2.bikes;

/**
 * Class for a rider in a bikeshare system.
 */
public class Rider {
    private final String name;
    private Bike bike;

    public Rider(String name) {
        this.name = name;
        this.bike = null;
    }

    /**
     * Returns the name of a rider.
     * @return rider's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the rider's current bike.
     * @return rider's bike, or null if none
     */
    public Bike getBike() {
        return bike;
    }

    /**
     * Lets the rider rent a bike and returns whether it succeeded.
     * @param bike the bike that the rider is renting
     * @return true if the rider has no bike yet and the bike has no rider, false otherwise
     */
    public boolean rent(Bike bike) {
        if (this.bike != null || bike.getRider() != null) {
            return false;
        }
        bike.setRider(this);
        this.bike = bike;
        return true;
    }

    /**
     * Ends the rental and returns the rider's bike.
     * @return the rider's bike, or null if rider had no bike
     */
    public Bike giveBack() {
        Bike currentBike = bike;
        if (currentBike == null) {
            return null;
        }

        currentBike.setRider(null);
        bike = null;
        return currentBike;
    }

    @Override
    public String toString() {
        return "Rider " + name;
    }
}