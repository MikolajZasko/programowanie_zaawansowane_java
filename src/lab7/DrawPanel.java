package lab7;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

public class DrawPanel extends JPanel {

    Image img = Toolkit.getDefaultToolkit().getImage("bird.png");
    Scene scene = new Scene();
    LSystem ls;

    public DrawPanel(LSystem ls) {
        this.ls=ls;

        setBackground(Color.BLACK);
        // możesz też ustawić bitmapę jako tło
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);


        if (scene.lines.isEmpty()) {
            String commands = ls.rewrite();
            scene.render(commands, ls.getStepLength(), ls.getAngleIncrement(),ls.isAllLetterForward());
            System.out.printf("Wygenerowaneo %d linii",scene.lines.size());
        }

        // Wycentruj i wyskaluj obraz

        // Przenieś układ współrzędnych na środek panelu
        g2.translate(getWidth() / 2.0, getHeight() / 2.0);

        // Rotacja - dopasowanie do przykładów
        g2.rotate(-Math.PI / 2);

        // Ustal granice sceny
        Rectangle2D bounds = scene.getBounds();

        // Skalowanie – dopasowanie sceny do panelu z marginesem
        // Zamieniona wysokość i szerokość ze wzgledu na obrót
        int margin  = 20;
        double scale = Math.min(...);

        g2.scale(scale, -scale);

        // Przesunięcie środka sceny do (0, 0)
        double cx = bounds.getCenterX();
        double cy = bounds.getCenterY();
        g2.translate(-cx, -cy);

        // Rysowanie
        // zmieniaj kolory i rysuj linie
}
