package lab7;

import javax.swing.*;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

public class main {
    public static void main(String[] args) throws FileNotFoundException, UnsupportedEncodingException {
        // write your code here
        JFrame frame = new JFrame("Grafika");

        frame.setContentPane(new DemoPanel());

        frame.setSize(1000, 700);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setResizable(true);
        frame.setVisible(true);

        LSystem ls = new LSystem();
        ls.setName("Sierpinski triangles");
        ls.setAxiom("F-G-G");
        ls.addRule('F', "F-G+F+G-F");
        ls.addRule('G', "GG");
        ls.setStepLength(6);
        ls.setAngleIncrement(120);
        ls.setIterations(3);
        ls.setAllLetterForward(true);

        var ex = ls.rewrite();
        System.out.println(ex);
        String js = ls.toJson();
        new PrintStream("sierpinski-triangles.json","UTF-8").append(js);
    }
}
