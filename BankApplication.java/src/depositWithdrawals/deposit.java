package depositWithdrawals;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.math.BigDecimal;
import java.util.Scanner;
import Athentication.createaccount;

public class deposit extends createaccount {
    public void Deposit() {
        try {
            System.out.println("====== Deposit ======");
            Scanner sc = input;
            System.out.print("Enter Deposit Amount :");
            BigDecimal dpamount = readAmount();
            System.out.print("Enter Pin            :");
            String dppassword = sc.nextLine();
            String driver = "com.mysql.cj.jdbc.Driver";
            String url = "jdbc:mysql://localhost:3306/bank";
            String username = "root";
            String password = "root";
            Class.forName(driver);
            try (Connection con = connect(url, username, password);
                 PreparedStatement stmt = con.prepareStatement(
                         "UPDATE accounts SET balance = balance + ? WHERE passwords = ? AND accountnumber = ?")) {
                stmt.setBigDecimal(1, dpamount);
                stmt.setString(2, dppassword);
                stmt.setLong(3, getLoggedInAccount());
                if (stmt.executeUpdate() != 1) {
                    System.out.println("Invalid PIN or account not found.");
                    return;
                }
                System.out.println("Deposit Successful");
                try (PreparedStatement balance = con.prepareStatement(
                        "SELECT balance FROM accounts WHERE accountnumber = ?")) {
                    balance.setLong(1, getLoggedInAccount());
                    try (ResultSet rs = balance.executeQuery()) {
                        if (rs.next()) System.out.println("Balance :" + rs.getBigDecimal(1));
                    }
                }
            }
        } catch (Exception e) { System.out.println(e.getMessage()); }
    }
    public static void main(String[] args) {
        new Athentication.login().Login();
        if (isLoggedIn()) new deposit().Deposit();
    }
}
