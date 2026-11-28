package ss.week2.camera;

import java.util.Arrays;

/**
 * Class representing a speed camera that records speeds one-by-one in a dynamic array.
 */
public class SpeedCamera {
    public static final int INITIAL_CAPACITY = 4;
    private int limit;
    private int[] measurements;
    private int count;

    /**
     * Creates a speed camera with limit 80 km/h.
     */
    public SpeedCamera() {
        this(80);
    }

    /**
     * Creates a speed camera with specified limit.
     * @param limit speed limit in km/h
     */
    public SpeedCamera(int limit) {
        this.limit = limit;
        this.measurements = new int[INITIAL_CAPACITY];
        this.count = 0;
    }

    /**
     * Returns the average speed of the previous k measurements.
     * @param k the number of measurements to average, >= 0
     * @return the average of the last k measurements in km/h; 0 if k is 0 or no measurements
     */
    public double averageLast(int k) {
        int total = 0;
        if (k == 0 || this.count == 0) {
            return 0.0;
        }

        for (int i = 0; i < k; i++) {
            int idx = this.count - i - 1;
            if (idx < 0) {
                break;
            }
            total += this.measurements[idx];
        }
        return total / (double) Math.min(k, this.count);
    }

    /**
     * Returns the number of speeding vehicles counted.
     * @return number of speeding vehicles
     */
    public int countSpeeding() {
        int speeding = 0;
        for (int measurement : this.measurements) {
            if (this.fine(measurement) != 0) {
                speeding++;
            }
        }
        return speeding;
    }

    /**
     * Returns the highest measured speed.
     * @return the highest speed or 0 if no measurements
     */
    public int fastest() {
        int fastest = 0;
        for (int measurement : this.measurements) {
            if (measurement > fastest) {
                fastest = measurement;
            }
        }

        return fastest;
    }

    /**
     * Returns the total number of measurements.
     * @return total number of measurements
     */
    public int getCount() {
        return this.count;
    }

    /**
     * Returns the speed limit.
     * @return the speed limit in km/h
     */
    public int getLimit() {
        return this.limit;
    }

    /**
     * Returns the measurement at an index. Returns -1 if invalid index.
     * @param index the index to check, from 0 to getCount() - 1
     * @return the speed at index in km/h
     */
    public int getSpeed(int index) {
        if (index < 0 || index >= this.count) {
            return -1;
        }
        return this.measurements[index];
    }

    /**
     * Record a new given measurement for a passing vehicle.
     * @param speed the measured speed
     */
    public void record(int speed) {
        if (count == this.measurements.length) {
            this.measurements = this.doubleArray(this.measurements);
        }
        this.measurements[count] = speed;
        count++;
    }

    /**
     * Helper method that creates a new array twice as long as the given array and copy its
     * elements to the new one.
     * @param arr given array to grow
     * @return new array with twice the length of arr and the same elements
     */
    private int[] doubleArray(int[] arr) {
        int[] newArr = new int[arr.length * 2];
        System.arraycopy(arr, 0, newArr, 0, arr.length);
        return newArr;
    }

    /**
     * Remove the oldest measurement. Remaining measurements shift one place forward.
     * Does nothing if there are no measurements
     */
    public void removeOldest() {
        if (count == 0) {
            return;
        }
        int[] newMeasurements = new int[this.measurements.length];
        System.arraycopy(this.measurements, 1, newMeasurements, 0, count - 1);
        this.measurements = newMeasurements;
        count--;
    }

    /**
     * Returns the total of the fines for all measurements.
     * @return total fines in euro
     */
    public int totalFines() {
        int total = 0;
        for (int measurement : this.measurements) {
            total += this.fine(measurement);
        }

        return total;
    }

    /**
     * Returns the fine for a single speed.
     * @param speed speed measured
     * @return associated fine for speed
     */
    private int fine(int speed) {
        if (speed <= this.limit) {
            return 0;
        }
        if (speed <= this.limit + 10) {
            return 50;
        }
        if (speed <= this.limit + 20) {
            return 100;
        }

        return 200;
    }

    /**
     * Returns a string representation of the camera.
     * @return String representation of the camera
     */
    public String toString() {
        String fstring = String.format("SpeedCamera (limit %d km/h):", this.limit);
        for (int i = 0; i < this.count; i++) {
            fstring += " " + this.measurements[i];
        }
        return fstring;
    }
}