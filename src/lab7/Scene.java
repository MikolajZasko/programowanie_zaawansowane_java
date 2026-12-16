package lab7;

import java.awt.*;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class Scene {
    List<Line2D> lines = new ArrayList<>();
    // kolor linii o tym samym indeksie; null oznacza "brak koloru dla symbolu" (DrawPanel użyje wtedy palety)
    List<Color> colors = new ArrayList<>();

    // flags for get bounds
    boolean bounds_changed = true;
    Rectangle2D bounds;

    void addLine(double x1, double y1, double x2, double y2) {
        addLine(x1, y1, x2, y2, null);
    }

    void addLine(double x1, double y1, double x2, double y2, Color color) {
        // dodaj Line2D.Double
        lines.add(new Line2D.Double(x1,y1,x2,y2));
        colors.add(color);

        bounds_changed = true;
    }

    Rectangle2D getBounds(){
        // oblicz sumę (unię) wszystkich bbox dla linii

        if (!bounds_changed) {
            return bounds;
        }

        if (lines.isEmpty()) {
            bounds = new Rectangle2D.Double();
        } else {
            bounds = lines.get(0).getBounds2D();
            for (int i = 1; i < lines.size(); i++) {
                Rectangle2D.union(bounds, lines.get(i).getBounds2D(), bounds);
            }
        }
        bounds_changed = false;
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
        render(commands, step, angleIncrement, allLettersForward, new HashMap<>());
    }

    /**
     * To samo co wyżej, ale dodatkowo przyjmuje kolory przypisane do symboli.
     * Linia rysowana przez symbol bez przypisanego koloru dostaje null.
     * @param symbolColors - mapa symbol -> kolor
     */
    void render(String commands, double step, double angleIncrement,boolean allLettersForward, Map<Character, Color> symbolColors){
        double x=0; // połozenie żółwia
        double y=0; // połozenie żółwia
        double angle=0; // kąt w radianach
        Stack<double[]> stack = new Stack<>(); // stos przechowujący tablice  {x,y,angle}
        lines.clear();
        colors.clear();
        bounds_changed = true;

        for (char c : commands.toCharArray()) {
            // pamietaj o konwersji kąta na radiany
            // angle += Math.toRadians(angleIncrement);
            switch (c) {
                case '+':
                    angle += Math.toRadians(angleIncrement);
                    break;
                case '-':
                    angle -= Math.toRadians(angleIncrement);
                    break;
                case '[':
                    stack.push(new double[]{x, y, angle});
                    break;
                case ']':
                    if (!stack.isEmpty()) {
                        double[] state = stack.pop();
                        x = state[0];
                        y = state[1];
                        angle = state[2];
                    }
                    break;
                default:
                    // F zawsze rysuje, inne litery tylko gdy allLettersForward; pozostałe znaki są ignorowane
                    if (c == 'F' || (allLettersForward && Character.isLetter(c))) {
                        double nx = x + step * Math.cos(angle);
                        double ny = y + step * Math.sin(angle);
                        addLine(x, y, nx, ny, symbolColors.get(c));
                        x = nx;
                        y = ny;
                    }
                    break;
            }
        }

    }
}