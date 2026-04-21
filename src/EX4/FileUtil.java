package EX4;

import java.io.*;
import java.util.*;

public class FileUtil {

    private static final String LOG_FILE = "error.log";

    public static List<Integer> readNumbers(String filePath) {
        List<Integer> numbers = new LinkedList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String currentLine;

            while ((currentLine = br.readLine()) != null) {
                processLine(currentLine, numbers);
            }

            br.close();

        } catch (IOException e) {
            logError("Erreur de lecture fichier : " + e.getMessage());
        }

        return numbers;
    }

    private static void processLine(String line, List<Integer> numbers) {
        String cleaned = line.trim();

        if (cleaned.length() == 0) return;

        try {
            numbers.add(Integer.valueOf(cleaned));
        } catch (NumberFormatException e) {
            logError("Valeur non valide : " + cleaned);
        }
    }

    private static void logError(String message) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            bw.write(message);
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture du log");
        }
    }
}
