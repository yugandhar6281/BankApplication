package bankAccount;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import Athentication.createaccount;
public class accountDetails extends createaccount {
	public void Details() {
		String driver="com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/bank";
		String username = "root";
		String dbpassword = "root";
		System.out.println("===== Details =====");
		Scanner dt = input;
		System.out.print("Enter Pin :");
		String dtpassword = dt.nextLine();
		
		try {
			Class.forName(driver);
			Connection con = connect(url,username,dbpassword);
			String Query = "select * from accounts where passwords = ? and accountnumber = ?";
			
			PreparedStatement stmt = con.prepareStatement(Query);
			stmt.setString(1, dtpassword);
			stmt.setLong(2, getLoggedInAccount());
			
			ResultSet rs = stmt.executeQuery();	
			
			if(rs.next()) {
				System.out.println("========= Account Detals =========");
				System.out.println("Account Nuber:"+"\t"+ rs.getString("accountnumber"));
				System.out.println("Full Name    :"+"\t"+ rs.getString("name"));
				System.out.println("Adhar Number :"+"\t"+ rs.getString("adharnumber"));
				System.out.println("Phone NUmber :"+"\t"+ rs.getString("phonenumber"));
				System.out.println("Balance      :"+"\t"+ rs.getDouble("balance"));
				System.out.println("Account Type :"+"\t"+ rs.getString("accounttype"));

			}else {
				System.out.println("Invalid Pin");
			}
			con.close();
			stmt.close();
			rs.close();
		}
			catch(Exception e ) {
				e.printStackTrace();
			}
		}
		public static void main(String[] args) {
			new Athentication.login().Login();
			if (!isLoggedIn()) return;
			accountDetails dt=new accountDetails();
			dt.Details();
		}
	}

