package ss.week2.bikes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests station functionality.
 */
public class StationTest {
    private Station station;
    private Bike bike7;
    private Bike bike8;
    private Rider ann;

    @BeforeEach
    public void setUp() {
        station = new Station("Central", 2);
        bike7 = new Bike(7);
        bike8 = new Bike(8);
        ann = new Rider("ann");
    }

    /** Tests renting from an empty station. */
    @Test
    public void testRentEmptyStation() {
        assertNull(station.rentBike(ann));
        assertNull(ann.getBike());
    }

    /** Tests renting a bike to a rider. */
    @Test
    public void testRent() {
        station.park(bike7);
        station.park(bike8);
        station.rentBike(ann);
        assertSame(bike7, ann.getBike());
        assertEquals(1, station.countBikes());
        assertFalse(station.isFull());
    }

    /** Tests returning a bike to a full station. */
    @Test
    public void testReturnFullStation() {
        station.park(bike7);
        station.park(bike8);
        station.rentBike(ann);
        station.park(new Bike(9));
        assertFalse(station.returnBike(ann));
        assertSame(bike7, ann.getBike());
    }
}
