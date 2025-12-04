package Unit_1.Graphics;
import java.awt.*;
import javax.swing.*;

public class JFrameExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Java Programs");
        frame.setSize(1200, 1000);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

//        // Set window icon
        frame.setIconImage(new ImageIcon(JFrameExample.class.getResource("/resources/logo.png")).getImage());

        // Load image
        ImageIcon originalIcon = new ImageIcon((JFrameExample.class.getResource("/resources/logo.png")));
//        ImageIcon originalIcon = new ImageIcon("src/Unit_1.Graphics/resources/logo.png");
        Image img = originalIcon.getImage();

//         Scale proportionally
        Image scaledImg = img.getScaledInstance(800, 600, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImg);

        JLabel label = new JLabel(scaledIcon);

        frame.add(label);
        frame.setIconImage(img);
        frame.setVisible(true);
    }
}
