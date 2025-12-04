package Unit_1.Graphics.Layout_Management;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    private JTextField display;

    double num1 = 0, num2 = 0;
    char operator;
    boolean isOperatorClicked = false;

    public Calculator() {

        setTitle("Calculator");
        setSize(350, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 28));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 10, 10));

        String[] buttons = {

                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "C"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 22));
            btn.addActionListener(this);
            if (text.equals("C")) {
                btn.setBackground(Color.RED);
            }
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();

        // CLEAR
        if (command.equals("C")) {
            display.setText("");
            num1 = num2 = 0;
            return;
        }

        // NUMBER or DECIMAL
        if ((command.charAt(0) >= '0' && command.charAt(0) <= '9') || command.equals(".")) {

            // If operator was clicked, clear once
            if (isOperatorClicked) {
                display.setText("");
                isOperatorClicked = false;
            }

            display.setText(display.getText() + command);
            return;
        }

        // OPERATOR (+ - * /)
        if ("+-*/".contains(command)) {
            num1 = Double.parseDouble(display.getText());
            operator = command.charAt(0);
            isOperatorClicked = true;
            return;
        }

        // EQUALS =
        if (command.equals("=")) {
            num2 = Double.parseDouble(display.getText());

            double result = 0;
            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/':
                    if (num2 == 0) {
                        display.setText("Error");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            // Show clean result → remove .0 if not needed
            if (result == (int) result) {
                display.setText(String.valueOf((int) result));
            } else {
                display.setText(String.valueOf(result));
            }
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
