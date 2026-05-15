import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {

    ATMService atmService;

    String accountNumber;

    public DashboardUI(String accountNumber) {

        this.accountNumber = accountNumber;

        atmService = new ATMService();

        setTitle("Dashboard");

        setSize(400, 400);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new GridLayout(5, 1, 10, 10));

        JButton balanceButton =
                new JButton("Check Balance");

        JButton depositButton =
                new JButton("Deposit");

        JButton withdrawButton =
                new JButton("Withdraw");

        JButton historyButton =
                new JButton("Transaction History");

        JButton exitButton =
                new JButton("Exit");

        add(balanceButton);

        add(depositButton);

        add(withdrawButton);

        add(historyButton);

        add(exitButton);

        balanceButton.addActionListener(e -> {

            atmService.checkBalance(accountNumber);
        });

        depositButton.addActionListener(e -> {

            String amount =
                    JOptionPane.showInputDialog(
                            "Enter Deposit Amount"
                    );

            atmService.deposit(
                    accountNumber,
                    Double.parseDouble(amount)
            );
        });

        withdrawButton.addActionListener(e -> {

            String amount =
                    JOptionPane.showInputDialog(
                            "Enter Withdrawal Amount"
                    );

            atmService.withdraw(
                    accountNumber,
                    Double.parseDouble(amount)
            );
        });

        historyButton.addActionListener(e -> {

            atmService.showTransactionHistory(
                    accountNumber
            );
        });

        exitButton.addActionListener(e -> {

            System.exit(0);
        });

        setVisible(true);
    }
}