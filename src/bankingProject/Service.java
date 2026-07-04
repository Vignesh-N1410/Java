package bankingProject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Service {
	Connection con = DataBaseConn.getConnection();
	    Scanner sc = new Scanner(System.in);
	    
	    public Model login() {
	        try {
	            System.out.print("Username: ");
	            String username = sc.next();
	            System.out.print("Password: ");
	            String password = sc.next();

	            String query = "SELECT * FROM users WHERE username=? AND password=?";
	            PreparedStatement ps = con.prepareStatement(query);
	            ps.setString(1, username);
	            ps.setString(2, password);

	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                return new Model(
	                        rs.getInt("account_no"),
	                        rs.getString("name"),
	                        rs.getDouble("balance"));
	            } else {
	                System.out.println("Invalid credentials");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return null;
	    }
	    
	    public void checkBalance(int accNo) {
	        try {
	            String query = "SELECT balance FROM users WHERE account_no=?";
	            PreparedStatement ps = con.prepareStatement(query);
	            ps.setInt(1, accNo);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                System.out.println("Current Balance: ₹" + rs.getDouble(1));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    public void deposit(int accNo) {
	        try {
	            System.out.print("Enter amount: ");
	            double amount = sc.nextDouble();

	            String query = "UPDATE users SET balance = balance + ? WHERE account_no=?";
	            PreparedStatement ps = con.prepareStatement(query);
	            ps.setDouble(1, amount);
	            ps.setInt(2, accNo);

	            ps.executeUpdate();
	            System.out.println("Amount Deposited Successfully");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	    
	    public void withdraw(int accNo) {
	        try {
	            System.out.print("Enter amount: ");
	            double amount = sc.nextDouble();

	            String check = "SELECT balance FROM users WHERE account_no=?";
	            PreparedStatement ps1 = con.prepareStatement(check);
	            ps1.setInt(1, accNo);
	            ResultSet rs = ps1.executeQuery();

	            if (rs.next() && rs.getDouble(1) >= amount) {
	                String query = "UPDATE users SET balance = balance - ? WHERE account_no=?";
	                PreparedStatement ps2 = con.prepareStatement(query);
	                ps2.setDouble(1, amount);
	                ps2.setInt(2, accNo);
	                ps2.executeUpdate();
	                System.out.println("Withdrawal Successful");
	            } else {
	                System.out.println("Insufficient Balance");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}



