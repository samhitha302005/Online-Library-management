import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Main {
    public static void main(String[] args) {
        Database.createTables();
        new LoginPage();
    }
}

class LoginPage extends JFrame {
    JTextField usernameField;
    JPasswordField passwordField;

    LoginPage() {
        setTitle("📚 Library Management - Login/Register");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center window
        getContentPane().setBackground(new Color(249, 249, 249));
        setLayout(null);

        JLabel heading = new JLabel("Welcome to Library 📚");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setBounds(80, 30, 300, 30);
        add(heading);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setBounds(50, 100, 100, 25);
        add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(150, 100, 180, 30);
        usernameField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passLabel.setBounds(50, 150, 100, 25);
        add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 150, 180, 30);
        passwordField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(passwordField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(50, 220, 120, 40);
        styleButton(loginBtn);
        add(loginBtn);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(210, 220, 120, 40);
        styleButton(registerBtn);
        add(registerBtn);

        loginBtn.addActionListener(e -> login());
        registerBtn.addActionListener(e -> register());

        setVisible(true);
    }

    private void login() {
        String username = usernameField.getText();
        String password = String.valueOf(passwordField.getPassword());

        if (username.equals("admin") && password.equals("admin123")) {
            dispose();
            new AdminPanel();
            return;
        }

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM users WHERE username = ? AND password = ?")) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "✅ Login successful!");
                dispose();
                new UserPanel();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Invalid credentials!");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void register() {
        String username = usernameField.getText();
        String password = String.valueOf(passwordField.getPassword());

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO users(username, password) VALUES (?, ?)")) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "🎉 Registered Successfully! Now Login.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "⚠️ Username already exists!");
        }
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(66, 133, 244));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }
}
