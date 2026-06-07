package com.jeevlife.bank.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Transaction {

	private int transactionId;
	private int accountId;
	private String type;
	private BigDecimal amount;
	private String description;
	private Timestamp transactionDate;

	public Transaction() {
	}

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Timestamp getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(Timestamp transactionDate) {
		this.transactionDate = transactionDate;
	}

	@Override
	public String toString() {
		return transactionId + " | " + type + " | " + amount + " | " + description + " | " + transactionDate;
	}
}