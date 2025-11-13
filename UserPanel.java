import javax.swing.*;
import java.awt.*;

public class UserPanel extends JFrame {
    UserPanel() {
        setTitle("User Dashboard");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(249, 249, 249));
        setLayout(null);

        JButton viewBooksBtn = new JButton("View Available Books");
        viewBooksBtn.setBounds(100, 100, 200, 50);
        styleButton(viewBooksBtn);
        add(viewBooksBtn);

        viewBooksBtn.addActionListener(e -> new BookList());

        setVisible(true);
    }

    private void styleButton(JButton button) {
        button.setBackground(new Color(66, 133, 244));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }
}
