package myFirstJavaProject;

import java.util.Scanner;

 class Account {

	private long AccountNumber;
	private int pin;
	private double balance;

	public Account(long AccountNumber, int pin, double balance) {
		this.AccountNumber = AccountNumber;
		this.pin = pin;
		this.balance = balance;
	}

	public boolean authenticate(long accno, int pinentered) {
		return AccountNumber == accno && pin == pinentered;
	}

	public double getBalance() {
		return balance;
	}

	public void deposit(double depositamount) {
		if (depositamount > 0) {
			balance += depositamount;
			System.out.println(
					"you have deposited " + depositamount + " amount successfully . your available balance is " + balance);
		} else {
			System.out.println("you entered invalid deposit amount");
		}
	}

	public void withdraw(double withdrawal) {
		if (withdrawal > 0 && balance >= withdrawal) {
			balance-= withdrawal;
			System.out.println("Your withdrawal amount "+withdrawal+" was successfull. your available balance is "+balance);
		}else {
			System.out.println("You entered invalid withdrawal amount ");
		}
	}
}


public class ATM {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Account[] card = new Account[3];

		card[0] = new Account(112233, 1111, 5000.00);
		card[1] = new Account(445566, 2222, 5000.00);
		card[2] = new Account(778899, 3333, 5000.00);

		System.out.println("Enter account number:");
		long accno = sc.nextLong();

		System.out.println("Enter pin:");
		int pin = sc.nextInt();

		Account currentaccount = null;

		for (Account acc : card) {
			if (acc.authenticate(accno, pin)) {
				currentaccount = acc;
				break;
			}
		}
		if (currentaccount != null) {
			int choice;
			do {
				System.out.println("-------Menu-------");
				System.out.println("1.Check balance");
				System.out.println("2.Deposit ");
				System.out.println("3.Withdraw ");
				System.out.println("4.Exit");
				System.out.println("Enter your choice");
				choice = sc.nextInt();

				switch (choice) {
				case 1:
					System.out.println("Available balance:"+currentaccount.getBalance());
					break;
				case 2:
					System.out.println("Enter amount to deposit:");
					double deposit = sc.nextDouble();
					currentaccount.deposit(deposit);
					break;
				case 3:
					System.out.println("Enter withdrawal amount:");
					double withdraw = sc.nextDouble();
					currentaccount.withdraw(withdraw);
					break;
				case 4:
					System.out.println("Thank you for visiting !!!!");
					break;
				default:
					System.out.println("Invalid choice");
				}

			} while (choice != 4);

		} else {
			System.out.println("Invalid account number or pin");
		}
		sc.close();
	}

}
