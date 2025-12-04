package Unit_1.Graphics.Adapters;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ActionListenerImage {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Java Programs");
        frame.setSize(1600, 2500);
        frame.setLayout(new BorderLayout());

        //  Label to show image
        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setVerticalAlignment(JLabel.CENTER);
        frame.add(imageLabel, BorderLayout.CENTER);

        //  Create buttons
        JButton button1 = new JButton("Logo");
        JButton button2 = new JButton("Jaguar");
        JButton button3 = new JButton("Thunder");

        //  Create panel to hold buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(button1);
        buttonPanel.add(button2);
        buttonPanel.add(button3);
        frame.add(buttonPanel, BorderLayout.NORTH);

        // ActionListeners for each button =
        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
//                setScaledImage(imageLabel, "src/resources/logo.png");
                ImageIcon img = new ImageIcon("src/resources/logo.png");
                imageLabel.setIcon(img);
            }
        });

        button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
//                setScaledImage(imageLabel, "src/resources/jaguar.jpg");
                ImageIcon img = new ImageIcon("src/resources/jaguar.jpg");
                imageLabel.setIcon(img);
            }
        });

        button3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
//                setScaledImage(imageLabel, "src/resources/thunder.jpg");
                ImageIcon img = new ImageIcon("src/resources/thunder.jpg");
                imageLabel.setIcon(img);
            }
        });

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

    }


    // === Method to load and scale image properly ===
//    private static void setScaledImage(JLabel label, String imagePath) {
//        ImageIcon icon = new ImageIcon(imagePath);
//        Image img = icon.getImage();
//
//        // Get label size (if not set yet, use default)
//        int labelWidth = label.getWidth() > 0 ? label.getWidth() : 500;
//        int labelHeight = label.getHeight() > 0 ? label.getHeight() : 400;
//
//        // Scale image smoothly to fit label size (without zoom/stretch)
//        Image scaledImg = img.getScaledInstance(labelWidth, labelHeight, Image.SCALE_SMOOTH);
//        label.setIcon(new ImageIcon(scaledImg));
//    }
}
