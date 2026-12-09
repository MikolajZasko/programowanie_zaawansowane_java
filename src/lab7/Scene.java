package lab7;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Scene {
    List<Line2D> lines = new ArrayList<>();
    List<Color> colors = new ArrayList<>();
    
    // flags for get bounds
    boolean bounds_changed = true;
    Rectangle2D bounds;

    void addLine(double x1, double y1, double x2, double y2) {
        // dodaj Line2D.Double
        lines.add(new Line2D.Double(x1,y1,x2,y2));
        
        bounds_changed = true;
    }

    Rectangle2D getBounds(){
        // oblicz sumę (unię) wszystkich bbox dla linii
        
        if (!bounds_changed) {
            return bounds;
        }

        // finished here ????!!!
        lines.getLast().getBounds2D()
        return bounds;
    }


    /**
     * Wypełnia lines i colors wykonując polecenia dla żółwia
     * @param commands - rozwinięte słowo
     * @param step - wielkość kroku do przodu
     * @param angleIncrement - wielkość o którą zmienia się kat dla znaków + oraz -
     * @param allLettersForward - czy wszystkie litery powodują przesunięcie żółwia, czy tylko F
     */
    void render(String commands, double step, double angleIncrement,boolean allLettersForward){
        double x=0; // połozenie żółwia
        double y=0; // połozenie żółwia
        double angle=0; // kąt w radianach
        Stack<double[]> stack = new Stack<>(); // stos przechowujący tablice  {x,y,angle}
        lines.clear();

        for (char c : commands.toCharArray()) {
            // pamietaj o konwersji kąta na radiany
            // angle += Math.toRadians(angleIncrement);
        }

    }
