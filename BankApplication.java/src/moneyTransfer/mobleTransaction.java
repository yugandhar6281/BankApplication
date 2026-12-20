package moneyTransfer;
import Athentication.createaccount;
import java.sql.*;
import java.math.BigDecimal;
import java.util.Scanner;

public class mobleTransaction extends createaccount {
    public void Upi() {
        transfer(true);
    }
    public void transfer(boolean byPhone) {
        try {
            long sender = getLoggedInAccount();
            System.out.println(byPhone ? "==== Send Money With Mobile Number ====" : "==== Send Money With Account Number ====");
            Scanner up = input;
            System.out.print(byPhone ? "Enter Mobile Number to :" : "Enter Account Number to :");
            String destination = up.nextLine().trim();
            System.out.print("Enter Amount :");
            BigDecimal amount = readAmount();
            System.out.print("Enter Pin :");
            String pin = up.nextLine();
            String driver = "com.mysql.cj.jdbc.Driver";
            String url = "jdbc:mysql://localhost:3306/bank";
            String username = "root";
            String dbpassword = "root";
            Class.forName(driver);
            try (Connection con = connect(url, username, dbpassword)) {
                con.setAutoCommit(false);
                try {
                    long receiver;
                    String query = byPhone ? "SELECT accountnumber FROM accounts WHERE phonenumber = ?"
                                           : "SELECT accountnumber FROM accounts WHERE accountnumber = ?";
                    try (PreparedStatement find = con.prepareStatement(query)) {
                        if (byPhone) find.setString(1, destination);
                        else find.setLong(1, Long.parseLong(destination));
                        try (ResultSet rs = find.executeQuery()) {
                            if (!rs.next()) throw new IllegalArgumentException("Recipient not found.");
                            receiver = rs.getLong(1);
                            if (rs.next()) throw new IllegalArgumentException("Recipient phone is not unique.");
                        }
                    }
                    if (sender == receiver) throw new IllegalArgumentException("Cannot transfer to the same account.");
                    try (PreparedStatement stmt = con.prepareStatement(
                            "UPDATE accounts SET balance = balance - ? WHERE accountnumber = ? AND passwords = ? AND balance >= ?");
                         PreparedStatement stmt2 = con.prepareStatement(
                            "UPDATE accounts SET balance = balance + ? WHERE accountnumber = ?")) {
                        stmt.setBigDecimal(1, amount); stmt.setLong(2, sender);
                        stmt.setString(3, pin); stmt.setBigDecimal(4, amount);
                        if (stmt.executeUpdate() != 1) throw new IllegalArgumentException("Invalid PIN or insufficient balance.");
                        stmt2.setBigDecimal(1, amount); stmt2.setLong(2, receiver);
                        if (stmt2.executeUpdate() != 1) throw new IllegalArgumentException("Recipient not found.");
                    }
                    con.commit();
                    System.out.println("Transaction Successful");
                } catch (Exception e) {
                    con.rollback();
                    throw e;
                }
            }
        } catch (Exception e) { System.out.println(e.getMessage()); }
    }
    public static void main(String[] args) {
        new Athentication.login().Login();
        if (isLoggedIn()) new mobleTransaction().Upi();
    }
}
