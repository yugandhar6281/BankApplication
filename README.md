# BankApplication

# Yash Banking Network

A Java console banking project using JDBC, MySQL, and Eclipse.

## Folder structure

~~~text
BankApplication.java/
├── .project
├── .classpath
├── .settings/
├── src/
│   ├── Athentication/
│   │   ├── createaccount.java
│   │   ├── login.java
│   │   └── profilemanagement.java
│   ├── bankAccount/
│   │   ├── accountDetails.java
│   │   ├── accountStatement.java
│   │   └── balanceEnquiry.java
│   ├── depositWithdrawals/
│   │   ├── deposit.java
│   │   └── withdrawal.java
│   ├── moneyTransfer/
│   │   ├── mobleTransaction.java
│   │   └── transactionacc.java
│   └── Main/
│       └── Main.java
├── bin/
├── SETUP.md
└── README/
    └── README.md
~~~

## Packages and classes

| Package | Class | Purpose |
| --- | --- | --- |
| Athentication | createaccount | Creates accounts and holds the shared login session. |
| Athentication | login | Checks the phone number and PIN and remembers the matching account. |
| Athentication | profilemanagement | Updates the logged-in account's details. |
| bankAccount | accountDetails | Displays details for the logged-in account. |
| bankAccount | balanceEnquiry | Displays the logged-in account's balance. |
| bankAccount | accountStatement | Placeholder for a future statement feature. |
| depositWithdrawals | deposit | Deposits money into the logged-in account. |
| depositWithdrawals | withdrawal | Withdraws money after checking the PIN and available balance. |
| moneyTransfer | mobleTransaction | Transfers money to a phone number. |
| moneyTransfer | transactionacc | Starts a transfer to an account number. |
| Main | Main | Displays the menus and calls the selected service. |

## Requirements

- JDK 21
- Eclipse with Java development tools
- MySQL Server
- MySQL Connector/J on the project's build path

## Database setup

Prepare a database named **bank** with an **accounts** table containing these columns.

| Column | Suggested type |
| --- | --- |
| accountnumber | BIGINT, primary key, auto-increment |
| name | VARCHAR(100) |
| adharnumber | VARCHAR(12) |
| phonenumber | VARCHAR(10), unique |
| balance | DECIMAL(19,2) |
| passwords | VARCHAR(32) |
| accounttype | VARCHAR(10) |

The column spelling matches the Java source. The default connection URL is **jdbc:mysql://localhost:3306/bank**.

To override the original local connection settings, set **BANK_DB_URL**, **BANK_DB_USER**, and **BANK_DB_PASSWORD** under **Run Configurations > Environment** in Eclipse.

## Run in Eclipse

1. Import the project using **File > Import > Existing Projects into Workspace**.
2. Set the project JDK to Java 21.
3. Check **Project Properties > Java Build Path** and add your MySQL Connector/J JAR if the existing path is unavailable.
4. Start MySQL and prepare the database.
5. Open **src/Main/Main.java**, right-click it, and choose **Run As > Java Application**.

## Using the menus

The first menu offers **1. Create Account**, **2. Login**, and **3. Exit**. After login, the services menu displays the logged-in phone number.

Choose account details, balance, deposit, withdrawal, either transfer method, or profile updates. **8. Exit** stops the application.

The login phone and PIN identify the account. Services use the account number found during login. Transactions still ask for the PIN. Updating the phone number also updates the displayed session number.

## Security

This is a learning project. PINs are stored as plaintext in the existing schema, and the original local connection settings are present in the source. Use fictional data only. A production banking system needs secure credential storage, PIN hashing, access controls, and additional safeguards.
