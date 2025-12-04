package Unit_1.Graphics;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MouseEventEx extends MouseAdapter {
    Frame f;
    MouseEventEx(){
        f = new Frame("MouseEvent");
        f.setSize(400,400);
        f.addMouseListener(this);
        f.setLocationRelativeTo(null);
        f.setVisible(true);

    }
    public void mouseClicked(MouseEvent e){
        Graphics g = f.getGraphics();
        g.setColor(Color.RED);
        g.fillOval(e.getX(),  e.getY(), 40, 40);
    }
    public static void main(String[] args){
        new MouseEventEx();

    }
}


