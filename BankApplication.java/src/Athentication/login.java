package Athentication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class login extends createaccount {
	public void Login() {
		
		setLoggedInAccount(-1);
		Scanner lg = input;
		System.out.println("======== Login ========");
		System.out.println("Enter Phone Number");
		String LgPhone = lg.nextLine().trim();
		
		System.out.println("Enter Password");
		String LgPassword = lg.nextLine();
		
		String driver = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/bank";
		String username = "root";
		String dbpassword = "root";
		
		String query = "select * from accounts where phonenumber =? and passwords =?";
		
	try {
		Class.forName(driver);
		try (Connection con = connect(url,username,dbpassword);
		     PreparedStatement ps = con.prepareStatement(query)) {
		ps.setString(1, LgPhone);
		ps.setString(2, LgPassword);
		
		try (ResultSet rs = ps.executeQuery()) {
		
		if(rs.next() ) {
			setLoggedInAccount(rs.getLong("accountnumber"));
			setLoggedInPhone(rs.getString("phonenumber"));
			System.out.println("==== Login Succesfull ====");
			System.out.println("Welcome To "+ rs.getString("name"));
		}else {
			System.out.println("Invalid Phone Number Or Password");
		}
		}
		}
	} catch(Exception e) {
		e.printStackTrace();
	}
	}
//	public static void main(String[] args) {
//		login l = new login();
//		l.Login();
//	}
}
