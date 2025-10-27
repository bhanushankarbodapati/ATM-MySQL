import java.sql.*;
import java.util.Scanner;

public class BankAccount {
    private String accountNumber;
    private String pin;

    public BankAccount(String accountNumber, String pin) {
        this.accountNumber = accountNumber;
        this.pin = pin;
    }

    public boolean authenticate() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM accounts WHERE account_number=? AND pin=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, accountNumber);
            pst.setString(2, pin);
            ResultSet rs = pst.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public double getBalance() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT balance FROM accounts WHERE account_number=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, accountNumber);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) return rs.getDouble("balance");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid deposit amount.");
            return;
        }
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setDouble(1, amount);
            pst.setString(2, accountNumber);
            pst.executeUpdate();

            // Record transaction
            String tSql = "INSERT INTO transactions(account_number, type, amount) VALUES(?, 'Deposit', ?)";
            PreparedStatement tPst = conn.prepareStatement(tSql);
            tPst.setString(1, accountNumber);
            tPst.setDouble(2, amount);
            tPst.executeUpdate();

            System.out.println("✅ Deposit successful.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount % 500 != 0) {
            System.out.println("❌ Withdrawal must be in multiples of ₹500.");
            return;
        }
        double balance = getBalance();
        if (amount > balance) {
            System.out.println("❌ Insufficient balance.");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "UPDATE accounts SET balance = balance - ? WHERE account_number=?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setDouble(1, amount);
            pst.setString(2, accountNumber);
            pst.executeUpdate();

            // Record transaction
            String tSql = "INSERT INTO transactions(account_number, type, amount) VALUES(?, 'Withdraw', ?)";
            PreparedStatement tPst = conn.prepareStatement(tSql);
            tPst.setString(1, accountNumber);
            tPst.setDouble(2, amount);
            tPst.executeUpdate();

            System.out.println("✅ Withdrawal successful.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showMiniStatement() {
        System.out.println("\n📜 Mini Statement:");
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT type, amount, timestamp FROM transactions WHERE account_number=? ORDER BY timestamp DESC LIMIT 5";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, accountNumber);
            ResultSet rs = pst.executeQuery();
            boolean empty = true;
            while (rs.next()) {
                System.out.println("- " + rs.getString("type") + " ₹" + rs.getDouble("amount") + " at " + rs.getTimestamp("timestamp"));
                empty = false;
            }
            if (empty) System.out.println("No transactions yet.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
