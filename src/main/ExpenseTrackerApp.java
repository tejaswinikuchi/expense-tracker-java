package main;

import java.util.List;
import java.util.Scanner;

import model.Transaction;
import model.User;
import service.AuthenticationService;
import service.TransactionService;

public class ExpenseTrackerApp {

public static void main(String[] args) {
	
	Scanner scanner = new Scanner(System.in);
	
	//Authentication Service Object
	AuthenticationService authService = new AuthenticationService();
	
	//Transaction Service Object
	TransactionService transactionService = new TransactionService();
	
	User currentUser = null;
	

	while(true) {
		System.out.println("\n====== Expense Tracker ======");
		System.out.println("Choose option:");
		System.out.println(" ");
		System.out.println("1. Register");
		System.out.println("2. Login");
		System.out.println("3. Add Income");
		System.out.println("4. Add Expense");
		System.out.println("5. View Transactions");
		System.out.println("6. Exit");
		
		int choice  = scanner.nextInt();
		scanner.nextLine();
		
		if (choice==1) {
			System.out.print("Enter your User Name: ");
			String username = scanner.nextLine();
			
			System.out.print("Enter your password: ");
			String password = scanner.nextLine();
			
			User user = authService.registerUser(username, password);
			
			System.out.println("User registered succesfully! Your ID: "+ user.getUserId());
			
		}
		
		else if(choice ==2) {
			
			System.out.print("Enter your User Name: ");
			String username = scanner.nextLine();
			
			System.out.print("Enter your Password: ");
			String password = scanner.nextLine();
			
			currentUser = authService.loginUser(username, password);
			
			if(currentUser!=null) {
				System.out.println("Login successful.\n");
			}
			else {
				System.out.println("Invalid username or password.\n");
			}
			
		}
		else if(choice==3) {
			
			if(currentUser==null) {
				System.out.print("Please login first.\n");
			}
			else {
				System.out.print("Enter the amount: ");
				double amount = scanner.nextDouble();
				scanner.nextLine();
				
				System.out.print("Enter the description: ");
				String description = scanner.nextLine();
				
				transactionService.addIncome(
						currentUser.getUserId(), 
						amount,
						description, 
						model.Category.SALARY
						);
				System.out.println("Income added successfully.\n");
			}
			
		}
		
		else if(choice==4) {
			
			if(currentUser==null) {
				System.out.print("Please login first.\n");
			}
			else {
				System.out.print("Enter the amount: ");
				double amount = scanner.nextDouble();
				scanner.nextLine();
				
				System.out.print("Enter the description: ");
				String description = scanner.nextLine();
				
				transactionService.addExpense(
						currentUser.getUserId(), 
						amount,
						description, 
						model.Category.OTHER
						);
				System.out.println("Expense added successfully.\n");
			}
			
		}
		
		else if(choice == 5) {
			
			if(currentUser == null) {
				System.out.println("Please login first.\n");
			}
			else {
				List<Transaction> transactions = 
						transactionService.getTransactions(currentUser.getUserId());
				if(transactions.isEmpty()) {
				    System.out.println("No transactions found.\n");
				}
				
				else {
				for(Transaction t : transactions) {
				System.out.println(t);
				}
			}
		  }
		}
		
		else if(choice == 6) {
			
			System.out.println("Goodbye.\n");
			
			break;
			
		}
		
		else {
			System.out.println("Invalid Option.\n");
		}
		
		
		
		
	}
	scanner.close();
}
	
	
	
}
