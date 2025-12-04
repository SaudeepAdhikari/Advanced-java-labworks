package Unit_1.Graphics;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MouseMotionExample extends MouseAdapter {
    Frame f;
    MouseMotionExample(){
        f = new Frame("Mouse motion example");
        f.setSize(2400,2400);
        f.addMouseMotionListener(this);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
    public void mouseDragged(MouseEvent e){
        Graphics g = f.getGraphics();
        g.setColor(Color.RED);
        g.fillOval(e.getX(),  e.getY(), 10, 10);
    }
    public static void main(String[] args){
        new MouseMotionExample();

    }
}

////////////////////////////////////////////////////////////////////////////////////////////////////////////
//package Unit_1.Graphics;
//
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.*;
//import java.awt.event.MouseAdapter;
//import java.awt.event.MouseEvent;
//public class MouseEventEx extends MouseAdapter implements ActionListener {
//    Frame f;
//    Button dragButton, colorButton;
//    boolean dragMode = false;
//    Color currentColor = Color.RED;
//
//    MouseEventEx() {
//        f = new Frame("MouseEvent Example");
//        f.setSize(500, 500);
//        f.setLayout(new FlowLayout());
//        f.setLocationRelativeTo(null);
//
//        // === Buttons ===
//        dragButton = new Button("Enable Drag Draw");
//        colorButton = new Button("Change Color");
//
//        // Add buttons to frame
//        f.add(dragButton);
//        f.add(colorButton);
//
//        // Add Listeners
//        dragButton.addActionListener(this);
//        colorButton.addActionListener(this);
//        f.addMouseListener(this);
//        f.addMouseMotionListener(this);
//
//        f.setVisible(true);
//    }
//
//    // === Mouse Click Event ===
//    public void mouseClicked(MouseEvent e) {
//        Graphics g = f.getGraphics();
//        g.setColor(currentColor);
//        g.fillOval(e.getX(), e.getY(), 40, 40);
//    }
//
//    // === Mouse Drag Event (only works if dragMode is true) ===
//    public void mouseDragged(MouseEvent e) {
//        if (dragMode) {
//            Graphics g = f.getGraphics();
//            g.setColor(currentColor);
//            g.fillOval(e.getX(), e.getY(), 20, 20);
//        }
//    }
//
//    // === Handle Button Clicks ===
//    public void actionPerformed(ActionEvent e) {
//        if (e.getSource() == dragButton) {
//            dragMode = !dragMode; // toggle drag mode
//            if (dragMode) {
//                dragButton.setLabel("Disable Drag Draw");
//            } else {
//                dragButton.setLabel("Enable Drag Draw");
//            }
//        } else if (e.getSource() == colorButton) {
//            // Toggle between RED and BLUE for simplicity
//            if (currentColor == Color.RED) {
//                currentColor = Color.BLUE;
//                colorButton.setLabel("Change to Red");
//            } else {
//                currentColor = Color.RED;
//                colorButton.setLabel("Change to Blue");
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        new MouseEventEx();
//    }
//}

