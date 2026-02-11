package opgave04;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Opgave4 {
    public static void main(String[] args) throws FileNotFoundException {

        Map<String, Integer> karakterAntal = new HashMap<>();
        Map<String, Integer> karakterSum = new HashMap<>();


        File file = new File("C:\\Users\\noahv\\Desktop\\IntelliJ workspace\\Pro2Lektion6\\src\\opgave04\\opgave4");
        Scanner scanner = new Scanner(file);
        if (scanner.hasNextInt()) {
            scanner.nextInt();
            scanner.nextLine();
        }
        while (scanner.hasNextLine()) {
            String filmTitel = scanner.nextLine();
            if (scanner.hasNextLine()) {
                int filmKarakter = Integer.parseInt(scanner.nextLine());

                int antal = karakterAntal.get(filmTitel) == null ? 0 : karakterAntal.get(filmTitel);
                antal++;
                karakterAntal.put(filmTitel, antal);

                int sum = karakterSum.get(filmTitel) == null ? 0 : karakterSum.get(filmTitel);
                sum += filmKarakter;
                karakterSum.put(filmTitel,sum);

                System.out.println(karakterAntal);
                System.out.println(karakterSum);
            }
            for (String titel : karakterAntal.keySet()){
                System.out.println(titel);
            }
        }
    }
}


