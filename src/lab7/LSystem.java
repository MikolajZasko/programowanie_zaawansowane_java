package lab7;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class LSystem {

    private String name = "unknown";
    private String axiom = "";
    Map<Character, String> rules = new HashMap<>();
    private double stepLength = 1.0;
    private double angleIncrement = 90;
    private int iterations = 1;
    private boolean allLetterForward = true;
    // kolory symboli: symbol -> nazwa koloru (np. "F": "red"), Color nie da się zapisać w JSON
    private Map<String, String> colors = new HashMap<>();
    // opcjonalny adres (URL lub ścieżka do pliku) bitmapy użytej jako tło
    private String backgroundUrl;


    public void addRule(char lhs, String rhs) {
        rules.put(lhs, rhs);
    }

    public void addRule(String lhs, String rhs) {
        if (lhs == null || lhs.length() != 1) {
            throw new IllegalArgumentException("Lewa strona reguły musi być pojedynczym znakiem: " + lhs);
        }
        addRule(lhs.charAt(0), rhs);
    }

    public void addColor(char symbol, String colorName) {
        colors.put(String.valueOf(symbol), colorName);
    }

    /**
     * Zamienia mapę string -> nazwa koloru na mapę znak -> Color.
     * Symbole z nieznaną nazwą koloru są pomijane (z ostrzeżeniem).
     */
    public Map<Character, Color> getSymbolColors() {
        Map<Character, Color> result = new HashMap<>();
        for (Map.Entry<String, String> e : colors.entrySet()) {
            if (e.getKey().length() != 1) {
                continue;
            }
            Color c = parseColor(e.getValue());
            if (c == null) {
                System.err.println("Nieznany kolor '" + e.getValue() + "' dla symbolu " + e.getKey());
            } else {
                result.put(e.getKey().charAt(0), c);
            }
        }
        return result;
    }

    /** Obsługuje nazwy (red, yellow, ...) oraz zapis szesnastkowy #RRGGBB. */
    static Color parseColor(String name) {
        if (name == null) {
            return null;
        }
        String n = name.trim().toLowerCase();
        switch (n) {
            case "black": return Color.BLACK;
            case "white": return Color.WHITE;
            case "red": return Color.RED;
            case "green": return Color.GREEN;
            case "blue": return Color.BLUE;
            case "yellow": return Color.YELLOW;
            case "orange": return Color.ORANGE;
            case "cyan": return Color.CYAN;
            case "magenta": return Color.MAGENTA;
            case "pink": return Color.PINK;
            case "gray": return Color.GRAY;
            case "lightgray": return Color.LIGHT_GRAY;
            case "darkgray": return Color.DARK_GRAY;
            case "brown": return new Color(139, 90, 43);
            case "darkgreen": return new Color(0, 130, 40);
            default:
                if (n.startsWith("#")) {
                    try {
                        return Color.decode(n);
                    } catch (NumberFormatException ex) {
                        return null;
                    }
                }
                return null;
        }
    }


    /**
     * Rozwija (przepisuje) słowo current w kolejnych iteracjach zaczynając od axiom
     *
     * @param iterations
     * @return przepisane słowo
     */

    public String rewrite(int iterations) {
        String current = getAxiom();
        for (int i = 0; i < iterations; i++) {
            StringBuilder next = new StringBuilder();
            for (char c : current.toCharArray()) {
                // zastosuj regułę dopasowaną do znaku
                //lub przepisz znak, jeśli nie znajdziesz reguły
                String replacement = rules.get(c);
                if (replacement != null) {
                    next.append(replacement);
                } else {
                    next.append(c);
                }
            }
            current = next.toString();
        }
        return current;
    }

    public String rewrite() {
        return rewrite(getIterations());
    }

    String toJson() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.toJson(this);
    }

    static LSystem fromJson(String json) {
        return new Gson().fromJson(json, LSystem.class);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAxiom() {
        return axiom;
    }

    public void setAxiom(String axiom) {
        this.axiom = axiom;
    }

    public double getStepLength() {
        return stepLength;
    }

    public void setStepLength(double stepLength) {
        this.stepLength = stepLength;
    }

    public double getAngleIncrement() {
        return angleIncrement;
    }

    public void setAngleIncrement(double angleIncrement) {
        this.angleIncrement = angleIncrement;
    }

    public int getIterations() {
        return iterations;
    }

    public void setIterations(int iterations) {
        this.iterations = iterations;
    }

    public boolean isAllLetterForward() {
        return allLetterForward;
    }

    public void setAllLetterForward(boolean allLetterForward) {
        this.allLetterForward = allLetterForward;
    }

    public Map<String, String> getColors() {
        return colors;
    }

    public void setColors(Map<String, String> colors) {
        this.colors = colors;
    }

    public String getBackgroundUrl() {
        return backgroundUrl;
    }

    public void setBackgroundUrl(String backgroundUrl) {
        this.backgroundUrl = backgroundUrl;
    }
}