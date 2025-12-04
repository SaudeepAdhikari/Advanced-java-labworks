package Unit_1.Graphics;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import javax.swing.*;
public class TwoDComponents extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        //Draw Rectangle
        Rectangle2D rect= new Rectangle2D.Double(250, 250, 200, 100);
        g2.setColor(Color.BLUE);
        g2.setColor(new Color(135, 206, 250)); // Light Blue color
        g2.fill(rect);
        g2.draw(rect);

        //Draw Circle
        Ellipse2D circle = new Ellipse2D.Double(150, 100, 150, 150); // x, y, width, height
        g2.setColor(Color.RED);
        g2.draw(circle);
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("2D Components Example");
        frame.setSize(700, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(new TwoDComponents());
        frame.setVisible(true);
    }
}