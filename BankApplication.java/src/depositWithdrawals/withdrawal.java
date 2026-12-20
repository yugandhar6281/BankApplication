package depositWithdrawals;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.math.BigDecimal;
import java.util.Scanner;
import Athentication.createaccount;

public class withdrawal extends createaccount {
    public void Withdrawal() {
        try {
            Scanner wd = input;
            System.out.println("===== Withdrawal =====");
            System.out.print("Enter Amount :");
            BigDecimal wdammount = readAmount();
            System.out.print("Pin :");
            String wdpassword = wd.nextLine();
            String driver = "com.mysql.cj.jdbc.Driver";
            String url = "jdbc:mysql://localhost:3306/bank";
            String username = "root";
            String wpassword = "root";
            Class.forName(driver);
            try (Connection con = connect(url, username, wpassword);
                 PreparedStatement stmt = con.prepareStatement(
                         "UPDATE accounts SET balance = balance - ? WHERE passwords = ? AND accountnumber = ? AND balance >= ?")) {
                stmt.setBigDecimal(1, wdammount);
                stmt.setString(2, wdpassword);
                stmt.setLong(3, getLoggedInAccount());
                stmt.setBigDecimal(4, wdammount);
                if (stmt.executeUpdate() != 1) {
                    System.out.println("Invalid PIN or insufficient balance.");
                    return;
                }
                System.out.println("Withdrawal Successful");
                try (PreparedStatement balance = con.prepareStatement(
                        "SELECT balance FROM accounts WHERE accountnumber = ?")) {
                    balance.setLong(1, getLoggedInAccount());
                    try (ResultSet rs = balance.executeQuery()) {
                        if (rs.next()) System.out.println("Current Balance :" + rs.getBigDecimal(1));
                    }
                }
            }
        } catch (Exception e) { System.out.println(e.getMessage()); }
    }
    public static void main(String[] args) {
        new Athentication.login().Login();
        if (isLoggedIn()) new withdrawal().Withdrawal();
    }
}
