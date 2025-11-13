import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class project{

    private static String registeredUsername;
    private static String registeredPassword;

    public static void main(String[] args) {
         registerUser();
        JFrame frame = new JFrame("Login Interface");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(10, 10, 10, 10);
        constraints.anchor = GridBagConstraints.WEST;

        constraints.gridx = 0;
        constraints.gridy = 0;
        panel.add(new JLabel("Username:"), constraints);

        constraints.gridx = 1;
        JTextField loginUsernameField = new JTextField(15);
        panel.add(loginUsernameField, constraints);

        constraints.gridx = 0;
        constraints.gridy = 1;
        panel.add(new JLabel("Password:"), constraints);

        constraints.gridx = 1;
        JPasswordField loginPasswordField = new JPasswordField(15);
        panel.add(loginPasswordField, constraints);

        constraints.gridx = 0;
        constraints.gridy = 2;
        constraints.gridwidth = 2;
        constraints.anchor = GridBagConstraints.CENTER;
        JButton loginButton = new JButton("Login");
        panel.add(loginButton, constraints);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String enteredUsername = loginUsernameField.getText().trim();
                String enteredPassword = new String(loginPasswordField.getPassword()).trim();

           
                if (enteredUsername.isEmpty() || enteredPassword.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Login failed: Username and Password cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (registeredUsername.equals(enteredUsername) && registeredPassword.equals(enteredPassword)) {
                    
                    int changeChoice = JOptionPane.showConfirmDialog(frame,
                            "Login successful!\nDo you want to change your username or password?",
                            "Update Credentials", JOptionPane.YES_NO_OPTION);

                    if (changeChoice == JOptionPane.YES_OPTION) {
                       
                        JPasswordField oldPasswordField = new JPasswordField();
                        int passCheck = JOptionPane.showConfirmDialog(null, oldPasswordField,
                                "Enter current password to continue", JOptionPane.OK_CANCEL_OPTION);

                        if (passCheck == JOptionPane.OK_OPTION) {
                            String oldPasswordInput = new String(oldPasswordField.getPassword());

                            if (oldPasswordInput.equals(registeredPassword)) {
                                registerUser(); 
                                JOptionPane.showMessageDialog(frame, "Credentials updated successfully!");
                            } else {
                                JOptionPane.showMessageDialog(frame, "Incorrect password. Cannot update credentials.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog(frame, "Login successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    }

                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid username or password.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }


    private static void registerUser() {
        JPanel registerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JTextField usernameField = new JTextField(10);
        JPasswordField passwordField = new JPasswordField(10);

        registerPanel.add(new JLabel("New Username:"));
        registerPanel.add(usernameField);
        registerPanel.add(new JLabel("New Password:"));
        registerPanel.add(passwordField);

        int result = JOptionPane.showConfirmDialog(null, registerPanel, "Register",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String newUsername = usernameField.getText().trim();
            String newPassword = new String(passwordField.getPassword()).trim();

            if (newUsername.isEmpty() || newPassword.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Username and Password cannot be empty. Exiting.");
                System.exit(0);
            }

            registeredUsername = newUsername;
            registeredPassword = newPassword;

        } else {
            JOptionPane.showMessageDialog(null, "Update canceled.");
            System.exit(0); 
        }
    }
}