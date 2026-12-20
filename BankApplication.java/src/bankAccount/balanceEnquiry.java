package bankAccount;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import Athentication.createaccount;
public class balanceEnquiry extends createaccount {
	public void CheckBalance() {
		Scanner ck = input;
		System.out.println("===== Balance Enquary =====");
		
		System.out.print("Enter Pin :");
		String cbpassword = ck.nextLine();
		
		String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/bank";
        String username = "root";
        String wpassword = "root";
        try {
		Class.forName(driver);
		Connection con = connect(url,username,wpassword);
		String query = "select * from accounts where passwords = ? and accountnumber = ?";
		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, cbpassword);
		ps.setLong(2, getLoggedInAccount());
		ResultSet rs = ps.executeQuery();
//		String pass = rs.getString("passwords");
		if(rs.next()) {
				System.out.println("Current Balance :" + rs.getDouble("balance"));
			}else {
			System.out.println("Your Input IsInvalid Password");
		}
		 ps.close();
		 rs.close();
		 con.close();
        }
        catch(Exception e){
		e.printStackTrace();
        }
	}
	public static void main(String[] args) {
		new Athentication.login().Login();
		if (!isLoggedIn()) return;
		balanceEnquiry bl = new balanceEnquiry();
		bl.CheckBalance();
	}
}
