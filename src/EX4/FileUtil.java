package EX4;



import java.io.*;
import java.util.*;

public class FileUtil {

    public static List<Integer> readNumbers(String path) {
        List<Integer> list = new ArrayList<>();

        
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                list.add(Integer.parseInt(line));
            }

        } catch (IOException e) {
          
            try (FileWriter fw = new FileWriter("error.log", true)) {
                fw.write("I/O error: " + e.getMessage() + "\n");
            } catch (IOException logEx) {
                
                logEx.printStackTrace();
            }

        } catch (NumberFormatException e) {
           
            try (FileWriter fw = new FileWriter("error.log", true)) {
                fw.write("Format invalide dans le fichier: " + e.getMessage() + "\n");
            } catch (IOException logEx) {
                logEx.printStackTrace();
            }
        }

        return list;
    }
}