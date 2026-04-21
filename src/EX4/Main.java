package EX4;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        String fileName = "numbers.txt";

        List<Integer> result = FileUtil.readNumbers(fileName);

        displayNumbers(result);
    }

    private static void displayNumbers(List<Integer> numbers) {
        if (numbers.isEmpty()) {
            System.out.println("Aucun nombre trouvé dans le fichier.");
        } else {
            System.out.println("Liste des nombres :");
            for (Integer n : numbers) {
                System.out.println("-> " + n);
            }
        }
    }
}
