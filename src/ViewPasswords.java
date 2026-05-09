import java.sql.*;
import javax.swing.*;

public class ViewPasswords extends JFrame {

    JTextArea area;

    ViewPasswords() {

        setTitle("Saved Passwords");

        setSize(500,400);

        setLayout(null);

        setLocationRelativeTo(null);

        area = new JTextArea();

        JScrollPane pane = new JScrollPane(area);

        pane.setBounds(20,20,440,300);

        add(pane);

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM passwords");

            while(rs.next()) {

                area.append(
                        "ID: " + rs.getInt("id") +
                        "\nWebsite: " + rs.getString("website") +
                        "\nUsername: " + rs.getString("username") +
                        "\nPassword: " + rs.getString("password") +
                        "\n------------------------\n"
                );
            }

        } catch(Exception e) {

            System.out.println(e);
        }

        setVisible(true);
    }
}