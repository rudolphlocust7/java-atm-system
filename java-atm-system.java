import java.util.Random;
import java.util.Scanner;
import java.text.DecimalFormat;

public class Bank
{
	// ---- Transaction history storage (arrays) ----
	static final int MAX_TRANSACTIONS = 100;
	static double[] transactionAmounts = new double[MAX_TRANSACTIONS];
	static String[] transactionTypes = new String[MAX_TRANSACTIONS];
	static int transactionCount = 0;
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		Random rc = new Random();
		DecimalFormat dc = new DecimalFormat("R#0.00");

		 int option = 0, transactionID;
		double balance = 5000,before = 0;
		double totdeposit = 0, totwithdrawals = 0, totAmountTransfered = 0;
		final double SERVICE_FEE = 0.02;
        String pin = "";
		transactionID = rc.nextInt(900000) + 100000;

		   for(int i = 0;i < 3;i++)
		   {
			   System.out.print("Enter 4-digit pin: ");
               pin = sc.next();
			   
			   if(pinValidation(pin))
			   {
				   break;
			   }
		   }
		   
		if (pinValidation(pin))
		{
			do
			{
				System.out.print("""
				                \n==== SMART ATM ===
				                 1. Check Balance
				                 2. Deposit money
				                 3. Withdraw Money
				                 4. Transfer money
				                 5. View Transaction History
				                 6. Exit
				                 option:""");
				option = readIntAmount(sc);

				if (option < 1 || option > 6)
				{
					System.out.println("\nInvalid option!!!");
				}
				else
				{
					switch (option)
					{
						case 1:
							System.out.println("\nCurrent balance: " + dc.format(balance));
							break;
						case 2:
							before = balance;
							balance = depositMoney(sc, balance, dc);
							totdeposit += (balance - before);
							break;
						case 3:
							before = balance;
							balance = withdrawMoney(sc, balance, dc, SERVICE_FEE);
							if (balance < before)
							{
								totwithdrawals += (before - balance);
							}
							break;
						case 4:
							before = balance;
							balance = transferMoney(sc, balance, dc);
							if (balance < before)
							{
								totAmountTransfered += (before - balance);
							}
							break;
						case 5:
							printTransactionHistory(dc);
							break;
					}
					
				}
			}
			while (option != 6);
		printTransactionHistory(dc);	
		System.out.println("total deposits " + dc.format(totdeposit));
		System.out.println("total withdrawals " + dc.format(totwithdrawals));
		System.out.println("total transfer amount " + dc.format(totAmountTransfered));
		System.out.println("final balance " + dc.format(balance));
		System.out.println("Number of transactions " + transactionCount);
		System.out.println("Number of transaction ID: " + transactionID);
		
		}
		else
		{
			System.out.println("Too many wrong attempts. Card blocked.");
		}
	}
	public static boolean pinValidation(String pin)
	{
		boolean status = true;
		if(pin.length() == 4)
		{
			for(int i = 0;i < pin.length();i++)
			{
				char cPin = pin.charAt(i);
				
				if(!Character.isDigit(cPin))
				{
					status = false;
				}
			}
		}
		else
		{
			status = false;
		}
			
		return status;
	}

	// Records a transaction into the arrays (if there's room)
	public static void recordTransaction(String type, double amount)
	{
		if (transactionCount < MAX_TRANSACTIONS)
		{
			transactionTypes[transactionCount] = type;
			transactionAmounts[transactionCount] = amount;
			transactionCount++;
		}
	}
	public static double depositMoney(Scanner sc, double balance, DecimalFormat dc)
	{
		System.out.print("Enter deposit amount: R");
		double deposit = readDoubleAmount(sc);

		while (deposit <= 0)
		{
			System.out.print("Enter correct amount to deposit: R");
			deposit = readDoubleAmount(sc);
		}

		balance += deposit;
		recordTransaction("Deposit", deposit);
		return balance;
	}
	public static double withdrawMoney(Scanner sc, double balance, DecimalFormat dc, final double SERVICE_FEE)
	{
		System.out.print("How much money to Withdraw: R");
		double withdraw = readDoubleAmount(sc);
		
		while (withdraw <= 0)
		{
			System.out.print("Enter correct amount to withdraw: R");
			withdraw = readDoubleAmount(sc);
		}
		double fee = (withdraw > 2000) ? withdraw * SERVICE_FEE : 0;

        if (withdraw + fee > balance)
		{
			System.out.println("Insufficient money to withdraw");
        }
		else
		{
			balance -= (withdraw + fee);
            recordTransaction("Withdrawal", withdraw);
        }
		return balance;
	}
	public static double transferMoney(Scanner sc, double balance, DecimalFormat dc)
	{
		System.out.print("Enter Account number: ");
		String accountNum = sc.next();
		System.out.print("Enter transfer amount: R");
		double transferAmount = readDoubleAmount(sc);
		
		while (transferAmount <= 0)
		{
			System.out.print("Enter correct amount to transfer Amount: R");
			transferAmount = readDoubleAmount(sc);
		}

		if (transferAmount > balance)
		{
			System.out.print("you have " + dc.format(balance) + " left money transfer cannot take place");
		}
		else
		{
			balance -= transferAmount;
			recordTransaction("Transfer to " + accountNum, transferAmount);
		}
		return balance;
	}

	// ---- Bubble sort on the transaction amounts array (ascending) ----
	// Keeps transactionTypes in sync so each amount still matches its type.
	public static void bubbleSort(double[] amounts, String[] types, int n)
	{
		for (int i = 0; i < n - 1; i++)
		{
			for (int j = 0; j < n - 1 - i; j++)
			{
				if (amounts[j] > amounts[j + 1])
				{
					// swap amounts
					double tempAmount = amounts[j];
					amounts[j] = amounts[j + 1];
					amounts[j + 1] = tempAmount;

					// swap matching types so they stay lined up
					String tempType = types[j];
					types[j] = types[j + 1];
					types[j + 1] = tempType;
				}
			}
		}
	}

	public static void printTransactionHistory(DecimalFormat dc)
	{
		if (transactionCount == 0)
		{
			System.out.println("No transactions yet.");
			return;
		}

		// sort a copy so we don't disturb the original recorded order
		double[] sortedAmounts = new double[transactionCount];
		String[] sortedTypes = new String[transactionCount];
		for (int i = 0; i < transactionCount; i++)
		{
			sortedAmounts[i] = transactionAmounts[i];
			sortedTypes[i] = transactionTypes[i];
		}

		bubbleSort(sortedAmounts, sortedTypes, transactionCount);

		System.out.println("\n---- Transaction History (sorted by amount) ----");
		for (int i = 0; i < transactionCount; i++)
		{
			System.out.println((i + 1) + ". " + sortedTypes[i] + " : " + dc.format(sortedAmounts[i]));
		}
		
	}
	public static double readDoubleAmount(Scanner sc)
	{
		while (!sc.hasNextDouble())
		{
			System.out.print("Invalid input. Enter a number: ");
			sc.next();   // throw away the bad input
        }
        return sc.nextDouble();
    }
	public static int readIntAmount(Scanner sc)
	{
		while(!sc.hasNextInt())
		{
			System.out.print("Invalid input. Enter a number: ");
			sc.next();
		}
		return sc.nextInt();
	}
	
}
