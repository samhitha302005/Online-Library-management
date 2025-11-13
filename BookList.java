import javax.swing.*;
import java.sql.*;

public class BookList extends JFrame {
    BookList() {
        setTitle("Available Books 📚");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] columns = {"ID", "Title", "Author"};
        String[][] data = new String[50][3];

        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM books")) {

            int i = 0;
            while (rs.next()) {
                data[i][0] = String.valueOf(rs.getInt("id"));
                data[i][1] = rs.getString("title");
                data[i][2] = rs.getString("author");
                i++;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        JTable table = new JTable(data, columns);
        JScrollPane sp = new JScrollPane(table);
        add(sp);

        setVisible(true);
    }
}

