package services;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import java.sql.Connection;
import databaseOperations.DatabaseConnection;

public class LoginAsCustomer {
    static Scanner sc=new Scanner(System.in);
	public static boolean loginAsCustomer() {
		System.out.println("Enter a username:");
		String userName=sc.next();
		System.out.println("Enter a password:");
		String password=sc.next();
		System.out.println("Enter a pin:");
		int pin=sc.nextInt();
		try {
			Connection con = DatabaseConnection.getConnection();
			String query = "SELECT 1 FROM customer_login WHERE username = ? AND password = ? and pin=?";
			PreparedStatement ps = con.prepareStatement(query);
		    ps.setString(1, userName);
		    ps.setString(2, password);
            ps.setInt(3, pin);
		    ResultSet rs = ps.executeQuery();
	        return rs.next();
			}
	        catch (Exception e) {
	            e.printStackTrace();
	        }
		return false;
	}
}
