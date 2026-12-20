
package Athentication;

import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class profilemanagement extends createaccount {

    public void UpdateAccount() {

        System.out.println("Update Your Details");

        Scanner ua = input;

        System.out.print("Enter Name: ");
        String upname = ua.nextLine();

        System.out.print("Enter Phone Number: ");
        String upnumber = ua.nextLine();

        System.out.print("Enter New Pin: ");
        String uppassword = ua.nextLine();

        System.out.print("Enter Aadhaar Number: ");
        String upaadhaar = ua.nextLine().trim();

        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/bank";
        String username = "root";
        String dbpassword = "root";

        String sql = "UPDATE accounts SET name = ?, "
                   + "phonenumber = ?, passwords = ?, adharnumber = ? "
                   + "WHERE accountnumber = ?";

        try {
            Class.forName(driver);

            try (Connection con = connect(url, username, dbpassword);
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, upname);
                ps.setString(2, upnumber);
                ps.setString(3, uppassword);
                ps.setString(4, upaadhaar);
                ps.setLong(5, getLoggedInAccount());

                int row = ps.executeUpdate();

                if (row > 0) {
                    setLoggedInPhone(upnumber);
                    System.out.println(
                        "Details Updated Successfully!");
                } else {
                    System.out.println(
                        "Account Not Found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver Not Found!");
        }
    }

    public static void main(String[] args) {
        new login().Login();
        if (!isLoggedIn()) return;
        profilemanagement pm = new profilemanagement();
        pm.UpdateAccount();
    }
}
