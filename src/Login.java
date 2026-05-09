import java.awt.event.*;
import javax.swing.*;

public class Login extends JFrame implements ActionListener {

    JTextField userField;
    JPasswordField passField;
    JButton loginButton;

    Login() {

        setTitle("Password Manager Login");

        setSize(400,300);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("PASSWORD MANAGER");
        title.setBounds(100,20,250,30);
        add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50,80,100,30);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(150,80,180,30);
        add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50,130,100,30);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(150,130,180,30);
        add(passField);

        loginButton = new JButton("Login");
        loginButton.setBounds(130,200,120,35);
        loginButton.addActionListener(this);
        add(loginButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String username = userField.getText();

        String password = passField.getText();

        if(username.equals("admin") && password.equals("admin123")) {

            JOptionPane.showMessageDialog(this,"Login Successful");

            new Dashboard();

            dispose();

        } else {

            JOptionPane.showMessageDialog(this,"Invalid Login");
        }
    }
}