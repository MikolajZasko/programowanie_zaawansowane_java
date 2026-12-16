package lab7;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import javax.imageio.ImageIO;


public class DrawPanel extends JPanel {

    Image img = Toolkit.getDefaultToolkit().getImage("bird.png");
    Scene scene = new Scene();
    LSystem ls;
    boolean hasBackground = false;

    public DrawPanel(LSystem ls) {
        this.ls = ls;

        setBackground(Color.BLACK);
        // możesz też ustawić bitmapę jako tło
        // bitmapa ładowana jest raz, tutaj (nie w paintComponent)
        String bg = ls.getBackgroundUrl();
        if (bg != null && !bg.isEmpty()) {
            try {
                if (!bg.contains("://") && !new File(bg).exists()) {
                    // Toolkit.getImage nie zgłasza błędu dla nieistniejącego pliku, więc sprawdzamy sami
                    System.err.println("Brak pliku tła: " + new File(bg).getAbsolutePath());
                } else {
                    img = Toolkit.getDefaultToolkit().getImage(
                            bg.contains("://") ? URI.create(bg).toURL() : new File(bg).toURI().toURL());
                    hasBackground = true;
                }
            } catch (Exception e) {
                System.err.println("Nie udało się wczytać tła: " + bg);
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        if (hasBackground) {
            g2.drawImage(img, 0, 0, getWidth(), getHeight(), this);
        }

        if (scene.lines.isEmpty()) {
            String commands = ls.rewrite();
            scene.render(commands, ls.getStepLength(), ls.getAngleIncrement(), ls.isAllLetterForward(), ls.getSymbolColors());
            System.out.printf("Wygenerowaneo %d linii", scene.lines.size());
        }

        // Ustal granice sceny
        Rectangle2D bounds = scene.getBounds();

        if (bounds.getWidth() == 0 && bounds.getHeight() == 0) {
            return; // nothing to draw, avoids division by zero
        }

        // Wycentruj i wyskaluj obraz

        // Przenieś układ współrzędnych na środek panelu
        g2.translate(getWidth() / 2.0, getHeight() / 2.0);

        // Rotacja - dopasowanie do przykładów
        g2.rotate(-Math.PI / 2);

        // Skalowanie – dopasowanie sceny do panelu z marginesem
        // Zamieniona wysokość i szerokość ze wzgledu na obrót
        int margin = 20;
        double scaleX = (getHeight() - 2.0 * margin) / Math.max(bounds.getWidth(), 1e-9);
        double scaleY = (getWidth() - 2.0 * margin) / Math.max(bounds.getHeight(), 1e-9);
        double scale = Math.min(scaleX, scaleY);

        g2.scale(scale, -scale);

        // Przesunięcie środka sceny do (0, 0)
        double cx = bounds.getCenterX();
        double cy = bounds.getCenterY();
        g2.translate(-cx, -cy);

        // Rysowanie
        // zmieniaj kolory i rysuj linie

        // Drawing: keep the line thickness constant on screen (compensate for scale)
        g2.setStroke(new BasicStroke((float) (1.0 / scale)));

        Color[] palette = {Color.GREEN, Color.YELLOW, Color.ORANGE, Color.CYAN};
        int i = 0;
        for (Line2D line : scene.lines) {
            // kolor przypisany symbolowi, a jeśli go nie ma - kolejny kolor z palety
            Color symbolColor = scene.colors.get(i);
            g2.setColor(symbolColor != null ? symbolColor : palette[i % palette.length]);
            i++;
            g2.draw(line);
        }
    }

    /**
     * Zapisuje aktualny obraz panelu (razem z tłem) do pliku.
     * Format wybierany po rozszerzeniu: .jpg/.jpeg lub (domyślnie) .png
     */
    public void saveImage(File file) throws IOException {
        BufferedImage image = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = image.createGraphics();
        paint(g2);
        g2.dispose();
        String name = file.getName().toLowerCase();
        String format = (name.endsWith(".jpg") || name.endsWith(".jpeg")) ? "jpg" : "png";
        ImageIO.write(image, format, file);
    }
}
