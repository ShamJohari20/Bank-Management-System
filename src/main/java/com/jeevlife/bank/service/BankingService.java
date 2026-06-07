package com.jeevlife.bank.service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import com.jeevlife.bank.dao.CustomerDAO;
import com.jeevlife.bank.dao.TransactionDAO;
import com.jeevlife.bank.model.Customer;
import com.jeevlife.bank.model.Transaction;
import com.jeevlife.bank.util.DBConnection;

public class BankingService {

	private final CustomerDAO customerDAO = new CustomerDAO();

	private final TransactionDAO transactionDAO = new TransactionDAO();

	public boolean createCustomer(Customer customer) {

		return customerDAO.createCustomer(customer);
	}

	public Customer getCustomer(int accountId) {

		return customerDAO.getCustomerById(accountId);
	}

	public List<Customer> getAllCustomers() {

		return customerDAO.getAllCustomers();
	}

	public boolean updateCustomer(Customer customer) {

		return customerDAO.updateCustomer(customer);
	}

	public boolean deleteCustomer(int accountId) {

		return customerDAO.deleteCustomer(accountId);
	}

	public BigDecimal getBalance(int accountId) {

		Customer customer = customerDAO.getCustomerById(accountId);

		if (customer == null) {

			return BigDecimal.ZERO;
		}

		return customer.getBalance();
	}

	public boolean deposit(int accountId, BigDecimal amount) {

		Customer customer = customerDAO.getCustomerById(accountId);

		if (customer == null) {

			return false;
		}

		BigDecimal newBalance = customer.getBalance().add(amount);

		return updateBalance(accountId, newBalance, "DEPOSIT", amount, "Amount Deposited");
	}

	public boolean withdraw(int accountId, BigDecimal amount) {

		Customer customer = customerDAO.getCustomerById(accountId);

		if (customer == null) {

			return false;
		}

		if (customer.getBalance().compareTo(amount) < 0) {

			System.out.println("Insufficient Balance.");

			return false;
		}

		BigDecimal newBalance = customer.getBalance().subtract(amount);

		return updateBalance(accountId, newBalance, "WITHDRAW", amount, "Amount Withdrawn");
	}

	private boolean updateBalance(int accountId, BigDecimal balance, String type, BigDecimal amount,
			String description) {

		String sql = "UPDATE customers SET balance=? WHERE account_id=?";

		try (Connection connection = DBConnection.getConnection();

				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setBigDecimal(1, balance);
			ps.setInt(2, accountId);

			int rows = ps.executeUpdate();

			if (rows > 0) {

				transactionDAO.addTransaction(accountId, type, amount, description);

				return true;
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return false;
	}

	public boolean transfer(int fromAccount, int toAccount, BigDecimal amount) {

		String debitSql = "UPDATE customers SET balance=balance-? WHERE account_id=?";

		String creditSql = "UPDATE customers SET balance=balance+? WHERE account_id=?";

		Connection connection = null;

		try {

			Customer sender = customerDAO.getCustomerById(fromAccount);

			if (sender == null) {

				return false;
			}

			if (sender.getBalance().compareTo(amount) < 0) {

				System.out.println("Insufficient Balance.");

				return false;
			}

			connection = DBConnection.getConnection();

			connection.setAutoCommit(false);

			PreparedStatement debitStmt = connection.prepareStatement(debitSql);

			debitStmt.setBigDecimal(1, amount);
			debitStmt.setInt(2, fromAccount);

			debitStmt.executeUpdate();

			PreparedStatement creditStmt = connection.prepareStatement(creditSql);

			creditStmt.setBigDecimal(1, amount);
			creditStmt.setInt(2, toAccount);

			creditStmt.executeUpdate();

			String transactionSql = "INSERT INTO transactions(account_id,type,amount,description) VALUES(?,?,?,?)";

			PreparedStatement transactionStmt = connection.prepareStatement(transactionSql);

			transactionStmt.setInt(1, fromAccount);
			transactionStmt.setString(2, "TRANSFER_OUT");
			transactionStmt.setBigDecimal(3, amount);
			transactionStmt.setString(4, "Transferred To Account " + toAccount);

			transactionStmt.executeUpdate();

			transactionStmt.setInt(1, toAccount);
			transactionStmt.setString(2, "TRANSFER_IN");
			transactionStmt.setBigDecimal(3, amount);
			transactionStmt.setString(4, "Received From Account " + fromAccount);

			transactionStmt.executeUpdate();

			connection.commit();

			return true;

		} catch (Exception e) {

			try {

				if (connection != null) {

					connection.rollback();
				}

			} catch (SQLException ex) {

				ex.printStackTrace();
			}

			e.printStackTrace();
		} finally {

			try {

				if (connection != null) {

					connection.setAutoCommit(true);
					connection.close();
				}

			} catch (SQLException e) {

				e.printStackTrace();
			}
		}

		return false;
	}

	public List<Transaction> getHistory(int accountId) {

		return transactionDAO.getTransactionHistory(accountId);
	}
}