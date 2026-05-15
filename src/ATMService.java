import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ATMService {

    public boolean authenticate(String accountNumber, int pin) {

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            String query =
                    "SELECT * FROM users WHERE account_number=? AND pin=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, accountNumber);

            ps.setInt(2, pin);

            ResultSet rs =
                    ps.executeQuery();

            return rs.next();

        }
        catch(Exception e) {

            System.out.println(e);

        }

        return false;
    }

    public void checkBalance(String accountNumber) {

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            String query =
                    "SELECT balance FROM users WHERE account_number=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, accountNumber);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                double balance =
                        rs.getDouble("balance");

                System.out.println(
                        "Current Balance: ₹" + balance
                );

            }

        }
        catch(Exception e) {

            System.out.println(e);

        }
    }

    public void deposit(String accountNumber,
                        double amount) {

        try {

            if(amount <= 0) {

                System.out.println(
                        "Invalid Deposit Amount"
                );

                return;
            }

            Connection con =
                    DatabaseConnection.getConnection();

            String query =
                    "UPDATE users " +
                            "SET balance = balance + ? " +
                            "WHERE account_number=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setDouble(1, amount);

            ps.setString(2, accountNumber);

            int rows =
                    ps.executeUpdate();

            if(rows > 0) {

                System.out.println(
                        "₹" + amount +
                                " Deposited Successfully"
                );
                addTransaction(accountNumber,
                        "Deposit",
                        amount);
            }

        }
        catch(Exception e) {

            System.out.println(e);

        }
    }


    public void withdraw(String accountNumber,
                         double amount) {

        try {

            if(amount <= 0) {

                System.out.println(
                        "Invalid Withdrawal Amount"
                );

                return;
            }

            Connection con =
                    DatabaseConnection.getConnection();

            String balanceQuery =
                    "SELECT balance FROM users " +
                            "WHERE account_number=?";

            PreparedStatement ps1 =
                    con.prepareStatement(balanceQuery);

            ps1.setString(1, accountNumber);

            ResultSet rs =
                    ps1.executeQuery();

            if(rs.next()) {

                double currentBalance =
                        rs.getDouble("balance");

                if(amount > currentBalance) {

                    System.out.println(
                            "Insufficient Balance"
                    );

                    return;
                }

                String withdrawQuery =
                        "UPDATE users " +
                                "SET balance = balance - ? " +
                                "WHERE account_number=?";

                PreparedStatement ps2 =
                        con.prepareStatement(withdrawQuery);

                ps2.setDouble(1, amount);

                ps2.setString(2, accountNumber);

                ps2.executeUpdate();

                System.out.println(
                        "₹" + amount +
                                " Withdrawn Successfully"
                );
                addTransaction(accountNumber,
                        "Withdraw",
                        amount);
            }
        }
        catch(Exception e) {

            System.out.println(e);
        }
    }

    public void addTransaction(String accountNumber,
                               String type,
                               double amount) {

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            String query =
                    "INSERT INTO transactions " +
                            "(account_number, type, amount) " +
                            "VALUES (?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, accountNumber);

            ps.setString(2, type);

            ps.setDouble(3, amount);

            ps.executeUpdate();

        }
        catch(Exception e) {

            System.out.println(e);

        }
    }

    public void showTransactionHistory(
            String accountNumber) {

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            String query =
                    "SELECT * FROM transactions " +
                            "WHERE account_number=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, accountNumber);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\n===== TRANSACTION HISTORY ====="
            );

            while(rs.next()) {

                System.out.println(

                        rs.getInt("transaction_id")
                                + " | " +

                                rs.getString("type")
                                + " | ₹" +

                                rs.getDouble("amount")
                                + " | " +

                                rs.getTimestamp(
                                        "transaction_time"
                                )
                );
            }

        }
        catch(Exception e) {

            System.out.println(e);

        }
    }

    public void createAccount(String accountNumber,
                              String name,
                              int pin,
                              double balance) {

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            String checkQuery =
                    "SELECT * FROM users " +
                            "WHERE account_number=?";

            PreparedStatement checkPs =
                    con.prepareStatement(checkQuery);

            checkPs.setString(1, accountNumber);

            ResultSet rs =
                    checkPs.executeQuery();

            if(rs.next()) {

                System.out.println(
                        "Account Number Already Exists"
                );

                return;
            }

            String insertQuery =
                    "INSERT INTO users " +
                            "(account_number, name, pin, balance) " +
                            "VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(insertQuery);

            ps.setString(1, accountNumber);

            ps.setString(2, name);

            ps.setInt(3, pin);

            ps.setDouble(4, balance);

            int rows =
                    ps.executeUpdate();

            if(rows > 0) {

                System.out.println(
                        "Account Created Successfully"
                );

            }

        }
        catch(Exception e) {

            System.out.println(e);

        }
    }
}