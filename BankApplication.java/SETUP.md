# Eclipse setup

Refresh the project, choose Project > Clean, and run Main/Main.java as a Java Application using JDK 21.

The application uses the original accounts table in the bank database. Its columns are accountnumber, name, adharnumber, phonenumber, balance, passwords, and accounttype. Account numbers must be generated automatically. Phone numbers should be unique and balances should use a decimal column.

The original local connection settings remain the defaults. You can override them in Eclipse under Run Configurations > Environment using BANK_DB_URL, BANK_DB_USER, and BANK_DB_PASSWORD.

No new database tables are required. The original code stores PINs as plaintext. This remains for compatibility with the existing table and is unsuitable for real banking or personal data. Use fictional data for learning.
