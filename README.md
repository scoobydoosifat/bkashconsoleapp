# bKash USSD Console Project

This is a simple Java console project for JDK 15. It simulates a bKash-style USSD menu using only core Java and text files.

## Project Folder Structure

```text
Java 1st Project/
├── src/
│   ├── Main.java
│   ├── BkashApp.java
│   ├── User.java
│   ├── FileManager.java
│   ├── TransactionService.java
│   ├── MyBkashService.java
│   ├── PinService.java
│   └── Validator.java
├── user_data.txt
├── transactions.txt
└── README.md
```

`user_data.txt` and `transactions.txt` are created automatically when the program runs.

## Sample user_data.txt Format

```text
name=Sifat Ibne Mazib
mobile=01700000000
pin=1212
balance=5000.00
```

## Sample transactions.txt Format

```text
2026-07-07 14:30:10 | Send Money | To: 01711111111 | Amount: 500.00 | Balance: 4500.00
2026-07-07 14:35:20 | Mobile Recharge | Number: 01822222222 | Operator: Robi | Amount: 100.00 | Balance: 4400.00
```

## How to Run in IntelliJ IDEA Ultimate Using JDK 15

1. Open IntelliJ IDEA Ultimate.
2. Click `Open` and select the `Java 1st Project` folder.
3. Go to `File > Project Structure > Project`.
4. Set `Project SDK` to JDK 15.
5. Set `Project language level` to `15`.
6. Open `src/Main.java`.
7. Click the green run button beside the `main` method.
8. In the console, type `*247#` and press Enter.

## How to Run from Terminal

```bash
javac src/*.java
java -cp src Main
```

## Class Explanation

`Main.java` starts the program, asks for the USSD code, and launches the menu when the user enters `*247#`.

`BkashApp.java` controls the main menu and sends the user to the correct service based on menu choice.

`User.java` stores the user's name, mobile number, PIN, and balance.

`FileManager.java` creates, reads, and writes `user_data.txt` and `transactions.txt`.

`TransactionService.java` handles Send Money, Mobile Recharge, Payment, and Cash Out.

`MyBkashService.java` handles Check Balance, Mini Statement, and Profile Info.

`PinService.java` verifies the PIN and resets the PIN.

`Validator.java` checks mobile numbers, transaction amounts, and PIN format.

## Default User Information

```text
User Name: Sifat Ibne Mazib
Mobile Number: 01700000000
bKash PIN: 1212
Initial Balance: 5000
```
