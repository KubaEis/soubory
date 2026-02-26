import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class Slova {
    public static void main(String[] args) throws IOException {
        Path path = Paths.get("data","slova.txt");
        if (!Files.exists(path.getParent())) {
            Files.createDirectories(path.getParent());
        }

        // vytvoření souboru
        List<String> slova = List.of("Java", "Programovani", "NIO", "Soubor", "Text");
        Files.write(path, slova);

        // načtení souboru
        List<String> nactenaSlova = Files.readAllLines(path);

        int soucetDelky = 0;

        System.out.println("Slova:");
        for (String s : nactenaSlova) {
            System.out.println(s);
            soucetDelky += s.length();
        }

        int pocet = nactenaSlova.size();
        double prumer = (double) soucetDelky / pocet;

        System.out.println("Pocet slov: " + pocet);
        System.out.println("Prumerna delka: " + prumer);
    }
}
