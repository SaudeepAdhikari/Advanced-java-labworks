package Unit_1.Graphics.Layout_Management;
import javax.swing.*;
import java.awt.*;

public class BorderLayoutExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("BorderLayout Example");
        frame.setSize(400, 300);
        JPanel panel = new JPanel();
        frame.add(panel);
        panel.setLayout(new BorderLayout());

        panel.add(new JButton("yellow"), BorderLayout.SOUTH);
//        panel.add(new JButton("blue"), BorderLayout.NORTH);
//        panel.add(new JButton("red"), BorderLayout.WEST);
//        panel.add(new JButton("green"), BorderLayout.EAST);
//        panel.add(new JButton("center"), BorderLayout.CENTER);


        // Frame setup
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
