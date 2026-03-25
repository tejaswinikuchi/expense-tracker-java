package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Category;
import model.Expense;
import model.Income;
import model.Transaction;

public class TransactionService {

	private Map<Integer, List<Transaction>> userTransactions = new HashMap<>();
	
	private List<Transaction> getUserTransactionList(int userId){
		
		if(!userTransactions.containsKey(userId)) {
			
			userTransactions.put(userId, new ArrayList<>());
			
		}
		return userTransactions.get(userId);
	}
	
	public void addIncome(int userId, double amount, String description, Category category) {
		
		Income income = new Income(amount, LocalDate.now(), description, category);
		
		
		getUserTransactionList(userId).add(income);
		
	}
	
	public void addExpense(int userId, double amount, String description, Category category) {
	
		Expense expense = new Expense(amount, LocalDate.now(),description , category);
		
		getUserTransactionList(userId).add(expense);
		
	}
	
	public List<Transaction> getTransactions(int userId){
		
		return getUserTransactionList(userId);
		
	}
	
	
}

