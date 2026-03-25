package model;

import java.time.LocalDate;

public abstract class Transaction {

	private final double amount;
	
	private final LocalDate date;
	
	private final String description;
	
	private final Category category;

	public Transaction(double amount, LocalDate date, String description, Category category) {
//		super();
		this.amount = amount;
		this.date = date;
		this.description = description;
		this.category = category;
	}

	public double getAmount() {
		return amount;
	}

	public LocalDate getDate() {
		return date;
	}

	public String getDescription() {
		return description;
	}

	public Category getCategory() {
		return category;
	}

	@Override
	public String toString() {
		return "Transaction [amount=" + amount + ", date=" + date + ", description=" + description + ", category="
				+ category + "]";
	}

	
	
	
}
