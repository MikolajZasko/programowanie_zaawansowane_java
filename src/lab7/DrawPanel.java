package lab7;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;


public class DrawPanel extends JPanel {

    Image img = Toolkit.getDefaultToolkit().getImage("bird.png");
    Scene scene = new Scene();
    LSystem ls;

    public DrawPanel(LSystem ls) {
        this.ls = ls;

        setBackground(Color.BLACK);
        // możesz też ustawić bitmapę jako tło
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        if (scene.lines.isEmpty()) {
            String commands = ls.rewrite();
            scene.render(commands, ls.getStepLength(), ls.getAngleIncrement(), ls.isAllLetterForward());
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
        // Move the scene center to (0, 0)
        g2.translate(-bounds.getCenterX(), -bounds.getCenterY());

        // Drawing: keep the line thickness constant on screen (compensate for scale)
        g2.setStroke(new BasicStroke((float) (1.0 / scale)));

        Color[] palette = {Color.GREEN, Color.YELLOW, Color.ORANGE, Color.CYAN};
        int i = 0;
        for (Line2D line : scene.lines) {
            g2.setColor(palette[i++ % palette.length]);
            g2.draw(line);
        }
    }
}
