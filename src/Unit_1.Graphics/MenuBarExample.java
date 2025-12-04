package Unit_1.Graphics;

import javax.swing.*;

public class MenuBarExample {
    public  static void main(String[] args) {
        JFrame frame = new JFrame("Menu Bar Example");
        //creating Menu Bar
        JMenuBar menuBar = new JMenuBar();
        frame.setJMenuBar(menuBar);
        JMenu menu = new JMenu("Menu");
        JMenu help = new JMenu("Help");
        JMenuItem home= new JMenuItem("Home");
        JMenuItem about = new JMenuItem("About");
        JMenuItem contact = new JMenuItem("Contact");
        JMenuItem i = new JMenuItem("i");
        JMenuItem am = new JMenuItem("am");
        JMenuItem back = new JMenuItem("back");
        JMenu options = new JMenu("Options");
        /* adding Menu Items */
        menuBar.add(menu);
        menuBar.add(help);

        help.add(i);
        help.add(am);
        help.add(back);
        menu.add(home);
        menu.add(about);
        menu.add(contact);
        menu.add(options);
        frame.setSize(1200, 1000);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}











//package Unit_1.Graphics;
//
//import javax.swing.*;
//import java.awt.event.*;
//
//public class MenuBarExample {
//    public static void main(String[] args) {
//
//        JFrame frame = new JFrame("Menu Bar Example");
//
//        // ===== MENU BAR =====
//        JMenuBar menuBar = new JMenuBar();
//        frame.setJMenuBar(menuBar);
//
//        // ===== MAIN MENU =====
//        JMenu menu = new JMenu("Menu");
//        menuBar.add(menu);
//
//        // ===== MENU ITEMS =====
//        JMenuItem home = new JMenuItem("Home");
//        JMenuItem about = new JMenuItem("About");
//        JMenuItem contact = new JMenuItem("Contact");
//        JMenuItem exit = new JMenuItem("Exit");
//
//        // Add items to the menu
//        menu.add(home);
//        menu.add(about);
//        menu.add(contact);
//        menu.addSeparator();  // a line separator
//        menu.add(exit);
//
//        // ===== ADD SHORTCUT KEYS =====
//        home.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_H, ActionEvent.CTRL_MASK));
//        about.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, ActionEvent.CTRL_MASK));
//        contact.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, ActionEvent.CTRL_MASK));
//        exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_E, ActionEvent.CTRL_MASK));
//
//        // ===== ACTION LISTENERS =====
//        home.addActionListener(e -> JOptionPane.showMessageDialog(frame, "You clicked HOME"));
//        about.addActionListener(e -> JOptionPane.showMessageDialog(frame, "About this application:\nCreated using Java Swing."));
//        contact.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Contact us at: support@example.com"));
//        exit.addActionListener(e -> System.exit(0)); // closes program
//
//        // ===== FRAME SETTINGS =====
//        frame.setSize(1200, 1000);
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setResizable(false);
//        frame.setVisible(true);
//    }
//}

