import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Ceasar {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws IOException {
        try {
            /*System.out.println("ja se bude jmenovat soubor?");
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
            System.out.println(Files.readString(soubor));*/
            int posun = 3;

            Path soubor1 = Path.of("data", "vystup.txt");
            if (!Files.exists(soubor1.getParent())) {
                Files.createDirectories(soubor1.getParent());
            }

            Path soubor = Path.of("data", "vstup.txt");
            String text = Files.readString(soubor);
            System.out.println(Files.readString(soubor));


            StringBuilder vystup = new StringBuilder();
            for (char c : text.toCharArray()) {
                if (Character.isLetter(c)) {
                    char zaklad = Character.isUpperCase(c) ? 'A' : 'a';
                    vystup.append((char) ((c - zaklad + posun) % 26 + zaklad));
                } else {
                    vystup.append(c);
                }
            }

            Files.writeString(soubor1, vystup.toString());

            // 3. Zápis výsledku do nového souboru
            Files.writeString(Path.of("vystup.txt"), vystup.toString());
            System.out.println("Hotovo!");
            System.out.println(Files.readString(soubor1));
        } catch (IOException e) {
            System.out.println("Chyba při práci se souborovým systémem:");
            e.printStackTrace();
        }
    }
}