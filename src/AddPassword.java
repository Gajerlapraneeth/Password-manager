import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.*;

public class AddPassword extends JFrame implements ActionListener {

    JTextField websiteField;
    JTextField usernameField;
    JTextField passwordField;

    JButton saveButton;

    AddPassword() {

        setTitle("Add Password");

        setSize(450,350);

        setLayout(null);

        setLocationRelativeTo(null);

        JLabel title = new JLabel("SAVE PASSWORD");
        title.setBounds(150,20,200,30);
        add(title);

        JLabel websiteLabel = new JLabel("Website:");
        websiteLabel.setBounds(50,80,100,30);
        add(websiteLabel);

        websiteField = new JTextField();
        websiteField.setBounds(160,80,200,30);
        add(websiteField);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(50,130,100,30);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(160,130,200,30);
        add(usernameField);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50,180,100,30);
        add(passwordLabel);

        passwordField = new JTextField();
        passwordField.setBounds(160,180,200,30);
        add(passwordField);

        saveButton = new JButton("Save Password");
        saveButton.setBounds(130,250,160,40);
        saveButton.addActionListener(this);
        add(saveButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO passwords(website,username,password) VALUES(?,?,?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, websiteField.getText());
            pst.setString(2, usernameField.getText());
            pst.setString(3, passwordField.getText());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,"Password Saved Successfully");

            websiteField.setText("");
            usernameField.setText("");
            passwordField.setText("");

        } catch(Exception ex) {

            System.out.println(ex);
        }
    }
}