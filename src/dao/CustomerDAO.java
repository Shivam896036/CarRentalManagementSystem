package dao;

import config.DBConnection;
import model.Customer;

import java.sql.*;
import java.util.*;

public class CustomerDAO {

    // 1. ADD CUSTOMER
    public static boolean addCustomer(Customer customer) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO Customer(name, email, phone, password) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getEmail());
            ps.setString(3, customer.getPhone());
            ps.setString(4, customer.getPassword());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 2. GET ALL CUSTOMERS
    public static List<Customer> getAllCustomers() {
        List<Customer> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT * FROM Customer";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Customer c = new Customer();
                c.setCustomerId(rs.getInt("customer_id"));
                c.setName(rs.getString("name"));
                c.setEmail(rs.getString("email"));
                c.setPhone(rs.getString("phone"));
                c.setPassword(rs.getString("password"));
                list.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3. UPDATE CUSTOMER
    public static boolean updateCustomer(Customer customer) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE Customer SET name=?, email=?, phone=?, password=? WHERE customer_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getEmail());
            ps.setString(3, customer.getPhone());
            ps.setString(4, customer.getPassword());
            ps.setInt(5, customer.getCustomerId());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // 4. DELETE CUSTOMER
    public static boolean deleteCustomer(int customerId) {
        try (Connection con = DBConnection.getConnection()) {
            String sql = "DELETE FROM Customer WHERE customer_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, customerId);

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}