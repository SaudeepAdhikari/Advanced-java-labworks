package Unit_1.Graphics;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import javax.swing.*;

public class RectangleCircleText extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 🧭 Get current panel size
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        // 🟦 Rectangle — 60% of panel width and 40% of panel height
        double rectWidth = panelWidth * 0.6;
        double rectHeight = panelHeight * 0.4;

        // Center the rectangle
        double rectX = (panelWidth - rectWidth) / 2;
        double rectY = (panelHeight - rectHeight) / 2;

        Rectangle2D rect = new Rectangle2D.Double(rectX, rectY, rectWidth, rectHeight);

        // Fill rectangle background
        g2.setColor(new Color(173, 216, 230)); // Light blue
        g2.fill(rect);

        // Draw rectangle border
        g2.setColor(Color.BLUE);
        g2.draw(rect);

        // 🔵 Circle — 40% of rectangle width, centered inside rectangle
        double circleDiameter = rectWidth * 0.4;
        double circleX = rectX + (rectWidth - circleDiameter) / 2;
        double circleY = rectY + (rectHeight - circleDiameter) / 2;
        Ellipse2D circle = new Ellipse2D.Double(circleX, circleY, circleDiameter, circleDiameter);

        g2.setColor(Color.PINK);
        g2.fill(circle);
        g2.setColor(Color.RED);
        g2.draw(circle);

        // ✍️ Text inside the circle
        String text = "Hello";
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, (int)(circleDiameter / 6))); // Font scales with circle size

        FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int textHeight = fm.getAscent();

        int textX = (int) (circleX + (circleDiameter - textWidth) / 2);
        int textY = (int) (circleY + (circleDiameter + textHeight) / 2 - 5);

        g2.drawString(text, textX, textY);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Responsive 2D Components Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 700);
        frame.setResizable(true); // ✅ Now resizable
        frame.add(new RectangleCircleText());
        frame.setVisible(true);
    }
}
