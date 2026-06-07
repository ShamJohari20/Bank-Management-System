package com.jeevlife.bank;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import com.jeevlife.bank.model.Customer;
import com.jeevlife.bank.model.Transaction;
import com.jeevlife.bank.service.BankingService;

public class Bank {

	private static final Scanner scanner = new Scanner(System.in);

	private static final BankingService service = new BankingService();

	public static void main(String[] args) {

		while (true) {

			printMenu();

			int choice = Integer.parseInt(scanner.nextLine());

			switch (choice) {
			case 1:
				createCustomer();
				break;
			case 2:
				viewAllCustomers();
				break;
			case 3:
				searchCustomer();
				break;
			case 4:
				updateCustomer();
				break;
			case 5:
				deleteCustomer();
				break;
			case 6:
				deposit();
				break;
			case 7:
				withdraw();
				break;
			case 8:
				transfer();
				break;
			case 9:
				checkBalance();
				break;
			case 10:
				transactionHistory();
				break;
			case 0:
				System.out.println("Thank You!");
				System.exit(0);
				break;
			default:
				System.out.println("Invalid Choice");
				break;
			}

		}
	}

	private static void printMenu() {

		System.out.println("\n========== BANK MENU ==========");

		System.out.println("1. Create Account");
		System.out.println("2. View All Accounts");
		System.out.println("3. Search Account");
		System.out.println("4. Update Account");
		System.out.println("5. Delete Account");
		System.out.println("6. Deposit");
		System.out.println("7. Withdraw");
		System.out.println("8. Transfer");
		System.out.println("9. Check Balance");
		System.out.println("10. Transaction History");
		System.out.println("0. Exit");

		System.out.print("Choice: ");
	}

	private static void createCustomer() {

		System.out.print("Name: ");
		String name = scanner.nextLine();

		System.out.print("Email: ");
		String email = scanner.nextLine();

		System.out.print("Phone: ");
		String phone = scanner.nextLine();

		System.out.print("Initial Balance: ");
		BigDecimal balance = new BigDecimal(scanner.nextLine());

		Customer customer = new Customer(name, email, phone, balance);

		boolean result = service.createCustomer(customer);

		System.out.println(result ? "Account Created" : "Failed");
	}

	private static void viewAllCustomers() {

		service.getAllCustomers().forEach(System.out::println);
	}

	private static void searchCustomer() {

		System.out.print("Account ID: ");

		int id = Integer.parseInt(scanner.nextLine());

		System.out.println(service.getCustomer(id));
	}

	private static void updateCustomer() {

		System.out.print("Account ID: ");

		int id = Integer.parseInt(scanner.nextLine());

		Customer customer = service.getCustomer(id);

		if (customer == null) {

			System.out.println("Not Found");

			return;
		}

		System.out.print("New Name: ");
		customer.setFullName(scanner.nextLine());

		System.out.print("New Email: ");
		customer.setEmail(scanner.nextLine());

		System.out.print("New Phone: ");
		customer.setPhone(scanner.nextLine());

		boolean result = service.updateCustomer(customer);

		System.out.println(result ? "Updated" : "Failed");
	}

	private static void deleteCustomer() {

		System.out.print("Account ID: ");

		int id = Integer.parseInt(scanner.nextLine());

		boolean result = service.deleteCustomer(id);

		System.out.println(result ? "Deleted" : "Failed");
	}

	private static void deposit() {

		System.out.print("Account ID: ");

		int id = Integer.parseInt(scanner.nextLine());

		System.out.print("Amount: ");

		BigDecimal amount = new BigDecimal(scanner.nextLine());

		System.out.println(service.deposit(id, amount) ? "Deposit Successful" : "Failed");
	}

	private static void withdraw() {

		System.out.print("Account ID: ");

		int id = Integer.parseInt(scanner.nextLine());

		System.out.print("Amount: ");

		BigDecimal amount = new BigDecimal(scanner.nextLine());

		System.out.println(service.withdraw(id, amount) ? "Withdrawal Successful" : "Failed");
	}

	private static void transfer() {

		System.out.print("From Account: ");

		int from = Integer.parseInt(scanner.nextLine());

		System.out.print("To Account: ");

		int to = Integer.parseInt(scanner.nextLine());

		System.out.print("Amount: ");

		BigDecimal amount = new BigDecimal(scanner.nextLine());

		System.out.println(service.transfer(from, to, amount) ? "Transfer Successful" : "Failed");
	}

	private static void checkBalance() {

		System.out.print("Account ID: ");

		int id = Integer.parseInt(scanner.nextLine());

		System.out.println("Balance = ₹" + service.getBalance(id));
	}

	private static void transactionHistory() {

		System.out.print("Account ID: ");

		int id = Integer.parseInt(scanner.nextLine());

		List<Transaction> transactions = service.getHistory(id);

		transactions.forEach(System.out::println);
	}
}