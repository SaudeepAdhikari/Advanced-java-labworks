package Unit_1.Graphics;

import javax.swing.*;
import java.awt.*;

public class UseFont {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Java Programs");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 1000);
            frame.setResizable(false);
            JLabel label = new JLabel("With Great Power Comes Great Responsibility:SpiderMan");
            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setFont(new Font("Vladimir Script", Font.PLAIN, 50)); // 50 px size

            frame.add(label);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
