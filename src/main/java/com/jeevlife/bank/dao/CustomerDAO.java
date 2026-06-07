package com.jeevlife.bank.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.jeevlife.bank.model.Customer;
import com.jeevlife.bank.util.DBConnection;

public class CustomerDAO {

    private static final String INSERT =
            "INSERT INTO customers(full_name,email,phone,balance) VALUES(?,?,?,?)";

    private static final String FIND_BY_ID =
            "SELECT * FROM customers WHERE account_id=?";

    private static final String FIND_ALL =
            "SELECT * FROM customers";

    private static final String UPDATE =
            "UPDATE customers SET full_name=?,email=?,phone=? WHERE account_id=?";

    private static final String DELETE =
            "DELETE FROM customers WHERE account_id=?";

    public boolean createCustomer(Customer customer) {

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(INSERT)
        ) {

            ps.setString(1, customer.getFullName());
            ps.setString(2, customer.getEmail());
            ps.setString(3, customer.getPhone());
            ps.setBigDecimal(4, customer.getBalance());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }

    public Customer getCustomerById(int id) {

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(FIND_BY_ID)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Customer customer = new Customer();

                customer.setAccountId(rs.getInt("account_id"));
                customer.setFullName(rs.getString("full_name"));
                customer.setEmail(rs.getString("email"));
                customer.setPhone(rs.getString("phone"));
                customer.setBalance(rs.getBigDecimal("balance"));

                return customer;
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }

    public List<Customer> getAllCustomers() {

        List<Customer> customers = new ArrayList<>();

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(FIND_ALL)
        ) {

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Customer customer = new Customer();

                customer.setAccountId(rs.getInt("account_id"));
                customer.setFullName(rs.getString("full_name"));
                customer.setEmail(rs.getString("email"));
                customer.setPhone(rs.getString("phone"));
                customer.setBalance(rs.getBigDecimal("balance"));

                customers.add(customer);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return customers;
    }
    
    
    public boolean updateCustomer(Customer customer) {

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(UPDATE)
        ) {

            ps.setString(1, customer.getFullName());
            ps.setString(2, customer.getEmail());
            ps.setString(3, customer.getPhone());
            ps.setInt(4, customer.getAccountId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteCustomer(int id) {

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(DELETE)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return false;
    }
}