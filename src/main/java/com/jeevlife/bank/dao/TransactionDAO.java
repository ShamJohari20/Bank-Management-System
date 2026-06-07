package com.jeevlife.bank.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.jeevlife.bank.model.Transaction;
import com.jeevlife.bank.util.DBConnection;

public class TransactionDAO {

	private static final String INSERT_TRANSACTION = "INSERT INTO transactions(account_id,type,amount,description) VALUES(?,?,?,?)";

	private static final String GET_HISTORY = "SELECT * FROM transactions WHERE account_id=? ORDER BY transaction_date DESC";

	public boolean addTransaction(int accountId, String type, BigDecimal amount, String description) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(INSERT_TRANSACTION)) {

			ps.setInt(1, accountId);
			ps.setString(2, type);
			ps.setBigDecimal(3, amount);
			ps.setString(4, description);

			return ps.executeUpdate() > 0;

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return false;
	}

	public List<Transaction> getTransactionHistory(int accountId) {

		List<Transaction> transactions = new ArrayList<>();

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement ps = connection.prepareStatement(GET_HISTORY)) {

			ps.setInt(1, accountId);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {

				Transaction transaction = new Transaction();

				transaction.setTransactionId(rs.getInt("transaction_id"));

				transaction.setAccountId(rs.getInt("account_id"));

				transaction.setType(rs.getString("type"));

				transaction.setAmount(rs.getBigDecimal("amount"));

				transaction.setDescription(rs.getString("description"));

				transaction.setTransactionDate(rs.getTimestamp("transaction_date"));

				transactions.add(transaction);
			}

		} catch (SQLException e) {

			e.printStackTrace();
		}

		return transactions;
	}
}