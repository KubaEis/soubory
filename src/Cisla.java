import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Cisla {
    public static void main(String[] args) throws IOException {
        Path path = Paths.get("data","cisla.txt");
        if (!Files.exists(path.getParent())) {
            Files.createDirectories(path.getParent());
        }

        List<String> cisla = List.of("10", "-5", "20", "3");
        Files.write(path, cisla);

        List<String> radky = Files.readAllLines(path);

        int soucet = 0;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < radky.size(); i++) {
            int cislo = Integer.parseInt(radky.get(i));
            soucet += cislo;

            sb.append(cislo);
            if (i < radky.size() - 1) {
                sb.append(" + ");
            }
        }

        sb.append(" = ").append(soucet);

        System.out.println(sb);
    }
}
