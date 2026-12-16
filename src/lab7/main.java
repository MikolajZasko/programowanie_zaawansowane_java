package lab7;

import javax.swing.*;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.io.File;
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
                "sierpinski-arrowhead.json",
                "plant.json",
                "tree.json",
                "christmas-tree.json"
        };

        int n = 0;
        for (String file : files) {
            if (!Files.exists(Path.of(file))) {
                System.err.println("Brak pliku " + file + " w katalogu roboczym: "
                        + Path.of("").toAbsolutePath() + " - pomijam");
                continue;
            }
            // wczytaj obiekt LSystem z pliku JSON
            LSystem loaded = LSystem.fromJson(Files.readString(Path.of(file)));

            // nazwa L-systemu w pasku tytułowym ramki
            JFrame frame = new JFrame(loaded.getName());

            DrawPanel panel = new DrawPanel(loaded);
            frame.setContentPane(panel);

            // menu Plik -> Zapisz jako obraz (PNG / JPG), skrót Ctrl+S (Cmd+S na Macu)
            JMenuItem save = new JMenuItem("Zapisz jako obraz...");
            save.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S,
                    Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx()));
            save.addActionListener(e -> {
                JFileChooser chooser = new JFileChooser();
                chooser.setSelectedFile(new File(loaded.getName().replace(' ', '-').toLowerCase() + ".png"));
                if (chooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
                    File target = chooser.getSelectedFile();
                    if (!target.getName().contains(".")) {
                        target = new File(target.getPath() + ".png");
                    }
                    try {
                        panel.saveImage(target);
                    } catch (IOException err) {
                        JOptionPane.showMessageDialog(frame, "Nie udało się zapisać: " + err.getMessage());
                    }
                }
            });
            JMenu menu = new JMenu("Plik");
            menu.add(save);
            JMenuBar menuBar = new JMenuBar();
            menuBar.add(menu);
            frame.setJMenuBar(menuBar);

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
