package com.jeevlife.bank.model;

import java.math.BigDecimal;

public class Customer {

	private int accountId;
	private String fullName;
	private String email;
	private String phone;
	private BigDecimal balance;

	public Customer() {
	}

	public Customer(String fullName, String email, String phone, BigDecimal balance) {

		this.fullName = fullName;
		this.email = email;
		this.phone = phone;
		this.balance = balance;
	}

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
		this.balance = balance;
	}

	@Override
	public String toString() {

		return "Customer{" + "accountId=" + accountId + ", fullName='" + fullName + '\'' + ", email='" + email + '\''
				+ ", phone='" + phone + '\'' + ", balance=" + balance + '}';
	}
}