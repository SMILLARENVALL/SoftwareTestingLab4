import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Search {

    private static void searchInFile(String word, String file) throws FileNotFoundException {
        File searchFile = new File(file);
        try (Scanner inputFile = new Scanner(searchFile)) {

            while (inputFile.hasNextLine()) {
                String line = inputFile.nextLine();
                if (line.contains(word)) {
                    System.out.println(line);
                }
            }
        }

    }

    public static void main(String[] args) {

        if (args.length != 2) {
            throw new IllegalArgumentException("Usage: search <pattern> <file>");
        }

        String word = args[0];
        String file = args[1];

        try {
            searchInFile(word, file);
        } catch (FileNotFoundException e) {
            System.err.println("Error: Could not open file: " + file);
            System.exit(1);
        }
    }
}
