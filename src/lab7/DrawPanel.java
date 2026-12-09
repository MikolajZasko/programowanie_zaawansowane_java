package lab7;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class DrawPanel extends JPanel {

    Image img = Toolkit.getDefaultToolkit().getImage("bird.png");
    Scene scene = new Scene();
    LSystem ls;

    public DrawPanel(LSystem ls) {
        this.ls=ls;

        setBackground(Color.BLACK);
        // możesz też ustawić bitmapę jako tło
    }

    public void paintComponent(Graphics g){
        // g.setFont(new Font("Helvetica", Font.BOLD, 18));
        // g.drawString("Hello World", 20, 20);
        //
        // g.drawLine(10,10,100,100);
        //
        // g.setColor(Color.yellow);
        // g.fillOval(300,301,30,30);
        // g.setColor(Color.black);
        // g.drawOval(300,301,30,30);
        //
        // int x[]={0,120,220,360,240};
        // int y[]={0,320,200,330,90};
        // g.fillPolygon(x,y,x.length);

        // g.drawImage(img,0,0,getWidth(),getHeight(),this);

        Graphics2D g2d= (Graphics2D)g;

        // zachowaj macierz przekształcenia
        AffineTransform mat = g2d.getTransform();
        // przesuń początek układu
        g2d.translate(100,100);
        // zastosuj skalowanie
        g2d.scale(.2,.2);
        // narysuj linie
        for(int i=0;i<12;i++){
            g2d.drawLine(0,0,100,100);
            g2d.rotate(2*Math.PI/12);
        }
        //oddtwórz poprzednie ustawienia transformacji układu współrzędnych
        g2d.setTransform(mat);

        g2d.translate(200,200);
        // zastosuj skalowanie
        g2d.scale(.2,.2);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        Font font = new Font("Serif", Font.PLAIN, 96);
        g2d.setFont(font);
        for(int i=0;i<12;i++){
            g2d.drawString("Ala ma kota",150,0);
            g2d.rotate(2*Math.PI/12);
        }

        mat = g2d.getTransform();
        GradientPaint grad = new GradientPaint(0,0,new Color(0,255,0),0,100, new Color(0,10,0));
        g2d.setPaint(grad);
        g2d.translate(0,50);
        g2d.scale(0.7,0.5);
        int x[]={286,286,223,0};
        int y[]={0,131,89,108,};
        g2d.fillPolygon(x,y,x.length);
        g2d.translate(670,0);
        g2d.scale(-1,1);
        g2d.fillPolygon(x,y,x.length);
        g2d.setTransform(mat);

        // // zachowaj macierz przekształcenia
        // AffineTransform mat = g2d.getTransform();
        // // przesuń początek układu
        // g2d.translate(200,200);
        // // zastosuj skalowanie
        // g2d.scale(.2,.2);
        // g2d.setStroke(new BasicStroke(50, CAP_ROUND,JOIN_MITER));
        // for(int i=0;i<12;i++){
        //     //g2d.drawString("Ala ma kota",150,0);
        //     g2d.drawLine(0,0,100,100);
        //     g2d.rotate(2*Math.PI/12);
        // }
        // //oddtwórz poprzednie ustawienia transformacji układu współrzędnych
        // g2d.setTransform(mat);

        System.out.println("painting");

    }
}
