import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws IOException {
        try {
            System.out.println("ja se bude jmenovat soubor?");
            String jmenoSouboru = sc.nextLine();

            Path soubor = Path.of("data", jmenoSouboru+".txt");

            if (!Files.exists(soubor.getParent())) {
                Files.createDirectories(soubor.getParent());
            }

            System.out.println("Obsah souboru: ");

            List<String> radky = new ArrayList<>();

            while(true) {
                String text = sc.nextLine();
                if (text.isEmpty()) {
                    break;
                }else{
                    radky.add(text);
                }
            }

            Files.write(soubor, radky);

            System.out.println("Zápis proběhl úspěšně.");
            System.out.println("Absolutní cesta: " + soubor.toAbsolutePath());
            System.out.println(Files.readString(soubor));

        } catch (IOException e) {
            System.out.println("Chyba při práci se souborovým systémem:");
            e.printStackTrace();
        }
    }
}