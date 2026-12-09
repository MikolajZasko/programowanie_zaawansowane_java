package lab7;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Line2D;
import java.util.ArrayList;
import java.util.Random;
import java.util.List;

public class DemoPanel extends JPanel {

    List<Shape> shapes = new ArrayList<>();
    List<Color> colors = new ArrayList<>();
    DemoPanel(){
        Random rand = new Random();
        for(int i = 0; i<100; i++){
            shapes.add(new Line2D.Double(rand.nextDouble() *500,rand.nextDouble()*500,rand.nextDouble()*500,rand.nextDouble()*500));
            colors.add(new Color(rand.nextInt(255),rand.nextInt(255),rand.nextInt(255)));
        }

        for(int i = 0; i<10; i++){
            System.out.println(shapes.get(i).getBounds2D());
        }
    }
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(5, BasicStroke.CAP_ROUND, BasicStroke.JOIN_MITER));
        for(int i = 0; i<shapes.size(); i++){
            g2.setColor(colors.get(i));
            g2.draw(shapes.get(i));
        }
    }
}
