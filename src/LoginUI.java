import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginUI extends JFrame {

    JTextField accountField;

    JPasswordField pinField;

    JButton loginButton;

    ATMService atmService;

    public LoginUI() {

        atmService = new ATMService();

        setTitle("Digital Banking System");

        setSize(400, 300);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new GridLayout(4, 2, 10, 10));

        JLabel accLabel =
                new JLabel("Account Number:");

        accountField =
                new JTextField();

        JLabel pinLabel =
                new JLabel("PIN:");

        pinField =
                new JPasswordField();

        loginButton =
                new JButton("Login");

        add(accLabel);

        add(accountField);

        add(pinLabel);

        add(pinField);

        add(new JLabel());

        add(loginButton);

        loginButton.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(
                            ActionEvent e
                    ) {

                        loginUser();
                    }
                }
        );

        setVisible(true);
    }

    public void loginUser() {

        String accountNumber =
                accountField.getText();

        int pin =
                Integer.parseInt(
                        pinField.getText()
                );

        boolean success =
                atmService.authenticate(
                        accountNumber,
                        pin
                );

        if(success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login Successful"
            );

            new DashboardUI(accountNumber);

            dispose();
        }
        else {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Credentials"
            );
        }
    }

    public static void main(String[] args) {

        new LoginUI();
    }
}