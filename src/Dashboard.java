import java.awt.event.*;
import javax.swing.*;

public class Dashboard extends JFrame implements ActionListener {

    JButton addButton;
    JButton viewButton;

    Dashboard() {

        setTitle("Dashboard");

        setSize(400,300);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("PASSWORD MANAGER DASHBOARD");
        title.setBounds(70,30,300,30);
        add(title);

        addButton = new JButton("Add Password");
        addButton.setBounds(110,90,160,40);
        addButton.addActionListener(this);
        add(addButton);

        viewButton = new JButton("View Passwords");
        viewButton.setBounds(110,150,160,40);
        viewButton.addActionListener(this);
        add(viewButton);

        setVisible(true);
    }
// action when performed 
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == addButton) {

            new AddPassword();
        }

        if(e.getSource() == viewButton) {

            new ViewPasswords();
        }
    }
}