package lab7;

import java.util.HashMap;
import java.util.Map;

public class LSystem {
    String name="unknown";
    String axiom = "";
    Map<Character,String> rules = new HashMap<>();
    double stepLength = 1.0;
    double angleIncrement = 90;
    int iterations = 1;
    boolean allLetterForward=true;


    public void addRule(char lhs, String rhs) {
       ...
    }

    public void addRule(String lhs, String rhs) {
        ...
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

    public String rewrite(){
        return rewrite(iterations);
    }

    String toJson(){
        // Zastosuj Gson
    }
    static LSystem fromJson(String json){
        // Zastosuj Gson
    }
