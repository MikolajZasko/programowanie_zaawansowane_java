package lab7;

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


    public void addRule(char lhs, String rhs) {
        rules.put(lhs, rhs);
    }

    public void addRule(String lhs, String rhs) {
        // ...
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
                // ...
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
}
