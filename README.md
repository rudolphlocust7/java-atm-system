# Smart ATM (Java)

A console-based ATM simulator written in Java. The user logs in with a 4-digit PIN and can check their balance, deposit, withdraw, transfer money and view a transaction history. It was built to practise core Java concepts: control structures, methods, arrays, sorting and input validation.

## Features

- **PIN login**: requires a 4-digit numeric PIN, with 3 attempts before the card is blocked
- **Check balance**: the account starts with R5000.00
- **Deposit**: adds money to the balance
- **Withdraw**: blocks withdrawals larger than the balance, and charges a 2% service fee on withdrawals over R2000 (the fee is included in the balance check, so the balance can never go negative)
- **Transfer**: sends money to an account number, and blocks transfers larger than the balance
- **Transaction history**: stores up to 100 transactions in arrays and displays them sorted by amount (bubble sort)
- **Input validation**: rejects zero and negative amounts, rejects invalid menu choices, and asks again if the user types letters instead of numbers
- **Session summary**: on exit, shows the transaction history, total deposits, total withdrawals (including fees), total transferred, final balance, number of transactions and a random 6-digit transaction ID

## Technologies

- Java 15 or later (the menu uses a text block)
- Standard library only: `Scanner`, `Random`, `DecimalFormat`

## Concepts Practised

- Selection (`if` / `else`, `switch`) and repetition (`do-while`, `for`, `while`)
- Static methods that organise the program into reusable parts
- Parallel arrays for storing transaction types and amounts
- Bubble sort on a copy of the data, keeping types and amounts in sync
- Input validation with `Scanner` (`hasNextInt`, `hasNextDouble`)
- Currency formatting with `DecimalFormat`
- Testing edge cases and fixing bugs (negative balance, invalid input, duplicate records)

## Project Structure

```
Bank.java    # the whole program (main menu + helper methods)
```

| Method | Purpose |
| --- | --- |
| `main` | PIN login, menu loop and session summary |
| `pinValidation` | Checks that the PIN is exactly 4 digits |
| `depositMoney` | Handles deposits |
| `withdrawMoney` | Handles withdrawals and the service fee |
| `transferMoney` | Handles transfers to another account number |
| `recordTransaction` | Saves a transaction to the arrays |
| `bubbleSort` | Sorts amounts (and matching types) in ascending order |
| `printTransactionHistory` | Prints the sorted transaction history |
| `readDoubleAmount` / `readIntAmount` | Read a valid number and ask again on bad input |

## How to Run

1. Install the JDK (version 15 or later) and check it with:
   ```
   java -version
   ```
2. Clone this repository:
   ```
   git clone https://github.com/rudolphlocust7/<your-repo-name>.git
   cd <your-repo-name>
   ```
3. Compile and run:
   ```
   javac Bank.java
   java Bank
   ```

Or open the project in IntelliJ IDEA or NetBeans and run the `Bank` class.

## Example Run

Enter any 4-digit PIN (for example `1234`) to log in. In this session the user deposits R500, withdraws R3000 (a R60 fee applies), transfers R200 to account 987654 and exits:

```
---- Transaction History (sorted by amount) ----
1. Transfer to 987654 : R200.00
2. Deposit : R500.00
3. Withdrawal : R3000.00
total deposits R500.00
total withdrawals R3060.00
total transfer amount R200.00
final balance R2240.00
Number of transactions 3
Number of transaction ID: 743978
```

## Planned Improvements

- [ ] Split the code into classes (`Account`, `Transaction`) for an object-oriented design
- [ ] Save account data to a file or database
- [ ] Show transactions in the order they happened, with an option to sort
- [ ] Record the service fee as its own transaction
- [ ] Add unit tests

## Author

**Maropeng Rudy Lepuru**
Computer Science student, Tshwane University of Technology
[GitHub](https://github.com/rudolphlocust7) · [LinkedIn](https://linkedin.com/in/maropeng-lepuru)
