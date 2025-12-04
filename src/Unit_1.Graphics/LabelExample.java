// package Unit_1.Graphics;
import java.awt.*;
import javax.swing.*;

public class LabelExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Java Programs");
        frame.setSize(1200, 1000);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        JLabel label = new JLabel("Welcome to Java Programs", SwingConstants.CENTER);

        frame.add(label);

        frame.setVisible(true);
    }
}
