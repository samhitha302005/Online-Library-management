import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AdminPanel extends JFrame {
    JTextField titleField, authorField;
    
    AdminPanel() {
        setTitle("Admin Dashboard");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(249, 249, 249));
        setLayout(null);

        JLabel heading = new JLabel("📖 Add New Book");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setBounds(150, 20, 200, 30);
        add(heading);

        JLabel titleLabel = new JLabel("Title:");
        titleLabel.setBounds(50, 80, 100, 25);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(titleLabel);

        titleField = new JTextField();
        titleField.setBounds(150, 80, 250, 30);
        add(titleField);

        JLabel authorLabel = new JLabel("Author:");
        authorLabel.setBounds(50, 130, 100, 25);
        authorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(authorLabel);

        authorField = new JTextField();
        authorField.setBounds(150, 130, 250, 30);
        add(authorField);

        JButton addBookBtn = new JButton("Add Book");
        addBookBtn.setBounds(150, 190, 120, 40);
        styleButton(addBookBtn);
        add(addBookBtn);

        JButton viewBooksBtn = new JButton("View All Books");
        viewBooksBtn.setBounds(150, 250, 150, 40);
        styleButton(viewBooksBtn);
        add(viewBooksBtn);

        addBookBtn.addActionListener(e -> addBook());
        viewBooksBtn.addActionListener(e -> new BookList());

        setVisible(true);
    }

    private void addBook() {
        String title = titleField.getText();
        String author = authorField.getText();

        if (title.isEmpty() || author.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Please fill all fields!");
            return;
        }

        try (Connection conn = Database.connect();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO books(title, author) VALUES (?, ?)")) {
            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "✅ Book Added!");
            titleField.setText("");
            authorField.setText("");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(66, 133, 244));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }
}
