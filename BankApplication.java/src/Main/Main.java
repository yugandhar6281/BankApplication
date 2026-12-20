package Main;

import java.util.Scanner;

import Athentication.createaccount;
import Athentication.login;
import Athentication.profilemanagement;
import bankAccount.accountDetails;
import bankAccount.balanceEnquiry;
import depositWithdrawals.deposit;
import depositWithdrawals.withdrawal;
import moneyTransfer.mobleTransaction;
import moneyTransfer.transactionacc;
import java.util.NoSuchElementException;

public class Main {
	public static void main(String[] args) {
		Scanner mn = createaccount.input;
		while (true) {
		System.out.println("Welcome to Yash Banking Network");
		System.out.println("===== YBN =====");
		System.out.println("1.Create Account");
		System.out.println("2.Login");
		System.out.println("3.Exit");
		System.out.println("");
		System.out.println("Select Option");
		int choice;
		try { choice = Integer.parseInt(mn.nextLine().trim()); }
		catch (NumberFormatException e) {
			System.out.println("Invalid option.");
			continue;
		}
		catch (NoSuchElementException e) {
			return;
		}
		switch(choice) {
		case 1:
			createaccount ac = new createaccount();
			ac.CreateAccount();
			continue;
		case 2:
			login lg =new login();
			lg.Login();
			if (!createaccount.isLoggedIn()) continue;
			break;
		case 3:
			return;
		default:
			System.out.println("Invalid option.");
			continue;
		}
		while (true) {
		System.out.println(" ");	
		System.out.println("------ Bank Services ------");
		System.out.println("Logged in: " + createaccount.getLoggedInPhone());

		System.out.println("1. Account Details");
		System.out.println("2. Balance Enquairy");
		
		System.out.println("3. Deposit");
		System.out.println("4. Withdwal");
		
		System.out.println("5. Moble Number transaction");
		System.out.println("6. Account Number transaction");
		
		
		System.out.println("7.Update Account Details");
		System.out.println("8.Exit");
		
		
		
		System.out.println("Select Service");
		try { choice = Integer.parseInt(mn.nextLine().trim()); }
		catch (NumberFormatException e) {
			System.out.println("Invalid option.");
			continue;
		}
		catch (NoSuchElementException e) {
			return;
		}
		if (choice == 8) {
			createaccount.setLoggedInAccount(-1);
			return;
		}
		switch(choice) {
		case 1:
			accountDetails ad = new accountDetails(); 
			ad.Details();
		break;
		
		case 2:
			balanceEnquiry be = new balanceEnquiry();
			be.CheckBalance();
		break;
		
		case 3:
			deposit dp = new deposit();
			dp.Deposit();
		break;
		
		case 4:
			withdrawal wd = new withdrawal();
			wd.Withdrawal();
		break;
		
		case 5:
			mobleTransaction mt = new mobleTransaction();
			mt.Upi();
		break;
		
		case 6:
			new transactionacc().Transfer();
		break;
		case 7:
			profilemanagement pm = new profilemanagement();
			pm.UpdateAccount();
	    break;
		default:
			System.out.println("Invalid option.");
			
		}
		}
		}
		
		
		
	}
	
}
