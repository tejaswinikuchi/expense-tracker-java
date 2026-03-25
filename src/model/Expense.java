package model;

import java.time.LocalDate;

public class Expense extends Transaction{

	public Expense(double amount, LocalDate date, String description, Category category) {
		super(amount, date, description, category);
		
	}

}
