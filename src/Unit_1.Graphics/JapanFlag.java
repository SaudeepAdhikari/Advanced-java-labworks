package Unit_1.Graphics;
import java.awt.*;
import java.awt.geom.*;
import javax.swing.*;

public class JapanFlag extends JPanel {
    static Toolkit kit = Toolkit.getDefaultToolkit();
    static Dimension screenSize = kit.getScreenSize();

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Panel dimensions
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        // Flag dimensions (fixed size)
        int rectWidth = 400;
        int rectHeight = 250;

        // Calculate rectangle position to center it inside the panel
        int rectX = (panelWidth - rectWidth) / 2;
        int rectY = (panelHeight - rectHeight) / 2;

        // Draw the flag rectangle (white)
        Rectangle2D rect = new Rectangle2D.Double(rectX, rectY, rectWidth, rectHeight);
        g2.setColor(Color.WHITE);
        g2.fill(rect);
        g2.setColor(Color.BLACK);
        g2.draw(rect);

        // Draw red circle (center of flag)
        int circleDiameter = 150;
        int circleX = rectX + (rectWidth - circleDiameter) / 2;
        int circleY = rectY + (rectHeight - circleDiameter) / 2;

        g2.setColor(Color.RED);
        g2.fillOval(circleX, circleY, circleDiameter, circleDiameter);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("2D Components Example");
        frame.setSize(screenSize.width / 2, screenSize.height / 2);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);

        JapanFlag flagPanel = new JapanFlag();
        flagPanel.setBackground(Color.BLUE);

        frame.add(flagPanel);
        frame.setVisible(true);
    }
}
