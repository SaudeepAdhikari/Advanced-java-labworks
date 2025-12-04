package Unit_1.Graphics;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CheckBoxExample extends JFrame {
    private JLabel label;
    private JCheckBox bold;
    private JCheckBox italic;
    private static final int FONTSIZE = 24;

    public CheckBoxExample() {
        label = new JLabel ("King is back .........", SwingConstants.CENTER);
        label.setFont(new Font("Serif", Font.BOLD, FONTSIZE));
        add(label, BorderLayout.CENTER);

// this listener sets the font attribute of
// the label to the check box state

        ActionListener listener = event -> {
            int mode = 0;
            if (bold.isSelected()) mode += Font.BOLD;
            if (italic.isSelected()) mode += Font.ITALIC;
            label.setFont(new Font("Serif", mode,40));
        };
        JPanel buttonPanel = new JPanel();

        bold = new JCheckBox("Bold");
        bold.addActionListener(listener);
        bold.setSelected(true);
        buttonPanel.add(bold);

        italic = new JCheckBox("Italic");
        italic.addActionListener(listener);
        buttonPanel.add(italic);

        add(buttonPanel, BorderLayout. SOUTH);
        pack();
    }
    public static  void main(String[] args) {
        JFrame frame = new CheckBoxExample();
        frame.setSize(1200, 1000);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("CheckBox Example");
        frame.setVisible(true);
    }
}


