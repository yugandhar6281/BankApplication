
package Athentication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.ResultSet;

public class createaccount {

    public static final Scanner input = new Scanner(System.in);
    private static long loggedInAccount = -1;
    private static String loggedInPhone = "";

    public static void setLoggedInAccount(long number) {
        loggedInAccount = number;
        if (number <= 0) loggedInPhone = "";
    }
    public static void setLoggedInPhone(String phone) { loggedInPhone = phone; }
    public static String getLoggedInPhone() { return loggedInPhone; }
    public static long getLoggedInAccount() {
        if (loggedInAccount <= 0) throw new IllegalStateException("Please log in first.");
        return loggedInAccount;
    }
    public static boolean isLoggedIn() { return loggedInAccount > 0; }

    protected static BigDecimal readAmount() {
        String value = input.nextLine().trim();
        if (!value.matches("[0-9]{1,17}(\\.[0-9]{1,2})?"))
            throw new IllegalArgumentException("Enter a positive amount with up to two decimal places.");
        BigDecimal amount = new BigDecimal(value);
        if (amount.signum() <= 0) throw new IllegalArgumentException("Amount must be greater than zero.");
        return amount;
    }

    public static Connection connect(String url, String username, String password) throws SQLException {
        return java.sql.DriverManager.getConnection(
                System.getenv().getOrDefault("BANK_DB_URL", url),
                System.getenv().getOrDefault("BANK_DB_USER", username),
                System.getenv().getOrDefault("BANK_DB_PASSWORD", password));
    }

    private String name;
    private String adharnumber;
    private String phonenumber;
    private double balance;
    private String password;
    private String AccountType;

    public void setname(String name) {
        this.name = name;
    }

    public String getname() {
        return name;
    }

    public void setadharnumber(String adharnumber) {
        this.adharnumber = adharnumber;
    }

    public String getadharnumber() {
        return adharnumber;
    }

    public void setphonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

    public String getphonenumber() {
        return phonenumber;
    }

    public void setbalance(double balance) {
        this.balance = balance;
    }

    public double getbalance() {
        return balance;
    }

    public void setpassword(String password) {
        this.password = password;
    }

    public String getpassword() {
        return password;
    }

    public void setAccountType(String AccountType) {
        this.AccountType = AccountType;
    }

    public String getAccountType() {
        return AccountType;
    }

    public void CreateAccount() {

        Scanner ca = input;
        try {

            System.out.println("===== Create Bank Account =====");

            System.out.print("Your Name: ");
            setname(ca.nextLine());

            System.out.print("Your Aadhaar Number: ");
            setadharnumber(ca.nextLine());

            System.out.print("Your Phone Number: ");
            setphonenumber(ca.nextLine());

            System.out.print("Deposit Amount: ");
            BigDecimal initialBalance = readAmount();
            setbalance(initialBalance.doubleValue());

            if (getbalance() <= 0) {
                System.out.println(
                    "Deposit amount must be greater than zero.");
                return;
            }

            System.out.println("\nSelect Account Type:");
            System.out.println("1. Savings Account");
            System.out.println("2. Current Account");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(ca.nextLine());

            switch (choice) {

                case 1:
                    setAccountType("Savings");
                    break;

                case 2:
                    setAccountType("Current");
                    break;

                default:
                    System.out.println("Invalid account type!");
                    return;
            }

            System.out.print("PIN Number: ");
            setpassword(ca.nextLine());

            String driver = "com.mysql.cj.jdbc.Driver";
            String url = "jdbc:mysql://localhost:3306/bank";
            String username = "root";
            String dbpassword = "root";

            String query = "INSERT INTO accounts "
                    + "(name, adharnumber, phonenumber, balance, "
                    + "passwords, accounttype) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            Class.forName(driver);

            try (
            	Connection con = connect( url, username, dbpassword);
                       
                 PreparedStatement ps = con.prepareStatement(query)) {

                ps.setString(1, getname());
                ps.setString(2, getadharnumber());
                ps.setString(3, getphonenumber());
                ps.setBigDecimal(4, initialBalance);
                ps.setString(5, getpassword());
                ps.setString(6, getAccountType());

                int row = ps.executeUpdate();

                if (row > 0) {
                    System.out.println(
                        "\nAccount Successfully Created!");
                    System.out.println("Name: " + getname());
                    System.out.println(
                        "Account Type: " + getAccountType());
                    System.out.println(
                        "Initial Balance: " + getbalance());
                }
            }

        } catch (Exception e) {
            System.out.println("Account creation failed!");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        createaccount aa = new createaccount();
        aa.CreateAccount();
    }
}
