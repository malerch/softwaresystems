package ss.week2.bikes;

/**
 * Class for a station which bikes dock at.
 */
public class Station {
    private Bike[] docks;
    private final String name;
    private int dockedCount;

    public Station(String name, int numDocks) {
        this.name = name;
        this.docks = new Bike[numDocks];
        this.dockedCount = 0;
    }

    /**
     * Returns the name of the docking station.
     * @return name of station
     */
    public String getName() {
        return this.name;
    }

    /**
     * Returns the amount of docked bikes at the station.
     * @return docked bikes count
     */
    public int countBikes() {
        return this.dockedCount;
    }

    /**
     * Queries whether the station is full.
     * @return true if the station is full, false otherwise
     */
    public boolean isFull() {
        return countBikes() == docks.length;
    }

    /**
     * Puts a bike that isn't rented or parked into the first empty dock.
     * @param bike the bike to park
     * @return Boolean representing whether the method worked
     */
    public boolean park(Bike bike) {
        if (isFull()) {
            return false;
        }
        docks[dockedCount] = bike;
        dockedCount++;
        return true;
    }

    /**
     * Lets a rider rent a bike from the first dock that holds one.
     * @param rider The rider who wants to rent the bike
     * @return The bike, or null if no bike was available or the rider is already renting.
     */
    public Bike rentBike(Rider rider) {
        int bikeIdx = 0;
        for (int i = 0; i < docks.length; i++) {
            if (docks[i] != null) {
                bikeIdx = i;
                break;
            }
        }
        Bike bike = docks[bikeIdx];
        if (bike == null || rider.getBike() != null) {
            return null;
        }
        rider.rent(bike);
        docks[bikeIdx] = null;
        dockedCount--;
        return bike;
    }

    /**
     * Lets a rider give back their bike and parks it.
     * @param rider rider parking their bike
     * @return whether the method succeeded
     */
    public boolean returnBike(Rider rider) {
        if (rider.getBike() == null || isFull()) {
            return false;
        }
        Bike bike = rider.giveBack();
        return park(bike);
    }

    @Override
    public String toString() {
        StringBuilder stationString = new StringBuilder(String.format("Station %s:", name));
        for (int i = 0; i < docks.length; i++) {
            if (docks[i] == null) {
                stationString.append(" empty");
            } else {
                stationString.append(" ").append(docks[i].toString());
            }
            if (i != docks.length - 1) {
                stationString.append(",");
            }
        }
        return stationString.toString();
    }
}