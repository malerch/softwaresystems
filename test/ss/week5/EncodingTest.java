package ss.week5;

import java.util.HexFormat;

/**
 * A simple class that experiments with the hexadecimal encoding
 * of the HexFormat class from the Java API.
 *
 */
public class EncodingTest {
    public static void main(String[] args) {
        String input = "Hello World";

        System.out.println(HexFormat.of().formatHex(input.getBytes()));
    }
}
