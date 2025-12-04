// java
package Unit_1.Graphics.Adapters;

import javax.swing.*;
import java.awt.*;

public class UserFrameExample extends JFrame {
    private final JTextField userField;
    private final JPasswordField passField;
    private final JTextArea textArea;
    private final JButton insertButton;

    public UserFrameExample() {
        super("Login Frame");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(450, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        // Top: username and password
        JPanel topPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        topPanel.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        userField = new JTextField(18);
        topPanel.add(userField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        topPanel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        passField = new JPasswordField(18);
        topPanel.add(passField, gbc);

        add(topPanel, BorderLayout.NORTH);

        // Center: text area to display entries
        textArea = new JTextArea();
        textArea.setEditable(false);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Bottom: insert button (labeled "insert")
        insertButton = new JButton("insert");
        insertButton.addActionListener(e -> onInsert());
        JPanel bottom = new JPanel();
        bottom.add(insertButton);
        add(bottom, BorderLayout.SOUTH);

    }


    private void onInsert() {
        String username = userField.getText().trim();
        String password = new String(passField.getPassword());
        if (username.isEmpty() && password.isEmpty()) {
            textArea.append("[empty entry]\n");
        } else {
            textArea.append("Username: " + username + " | Password: " + password + "\n");
        }
        userField.setText("");
        passField.setText("");
        userField.requestFocusInWindow();

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UserFrameExample frame = new UserFrameExample();
            frame.setVisible(true);
        });
    }
}
