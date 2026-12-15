package ss.week5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads text files.
 */
public class TextFiles {
    /**
     * Reads all lines of a text file.
     * @param filename the name of the file, for example
     *                 "test/ss/week5/words.txt"
     * @return the lines of the file, without their line ends
     * @throws IOException if the file cannot be read
     */
    public static List<String> readLines(String filename)
            throws IOException {
        List<String> lines = new ArrayList<>();
        // try-with-resources: the file is closed at the end of the block,
        // also when an exception is thrown in it
        try (BufferedReader reader =
                 new BufferedReader(new FileReader(filename))) {
            // readLine returns null at the end of the file
            String line = reader.readLine();
            while (line != null) {
                lines.add(line);
                line = reader.readLine();
            }
        }
        return lines;
    }

    /**
     * Reads a whole text file.
     * @param filename the name of the file
     * @return the contents of the file, with a newline after every line
     * @throws IOException if the file cannot be read
     */
    public static String readText(String filename) throws IOException {
        String text = "";
        for (String line : readLines(filename)) {
            text = text + line + "\n";
        }
        return text;
    }
}
