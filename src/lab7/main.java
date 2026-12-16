package lab7;

import javax.swing.*;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class main {
    public static void main(String[] args) throws IOException {
        // write your code here
        LSystem ls = new LSystem();
        ls.setName("Sierpinski triangles");
        ls.setAxiom("F-G-G");
        ls.addRule('F', "F-G+F+G-F");
        ls.addRule('G', "GG");
        ls.setStepLength(6);
        ls.setAngleIncrement(120);
        ls.setIterations(3);
        ls.setAllLetterForward(true);

        var ex = ls.rewrite();
        System.out.println(ex);
        String js = ls.toJson();
        new PrintStream("sierpinski-triangles.json","UTF-8").append(js);

        // Pliki JSON do wyświetlenia: z argumentów programu, a gdy ich brak - zestaw przykładów
        String[] files = args.length > 0 ? args : new String[]{
                "sierpinski-triangles.json",
                "dragon-curve.json",
                "plant.json",
                "tree.json",
                "christmas-tree.json"
        };

        int n = 0;
        for (String file : files) {
            // wczytaj obiekt LSystem z pliku JSON
            LSystem loaded = LSystem.fromJson(Files.readString(Path.of(file)));

            // nazwa L-systemu w pasku tytułowym ramki
            JFrame frame = new JFrame(loaded.getName());

            frame.setContentPane(new DrawPanel(loaded));

            frame.setSize(1000, 700);
            frame.setLocationRelativeTo(null);
            // przesunięcie kolejnych okien, żeby się nie nakładały idealnie
            frame.setLocation(frame.getX() + n * 30 - 60, frame.getY() + n * 30 - 60);
            n++;
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setResizable(true);
            frame.setVisible(true);
        }
    }
}