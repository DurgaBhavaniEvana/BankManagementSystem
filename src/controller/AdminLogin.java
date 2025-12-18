package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import databaseOperations.DatabaseConnection;

public class AdminLogin {
    static Scanner sc=new Scanner(System.in);
	public static boolean adminLogin() {
		System.out.println("Enter a username:");
		String userName=sc.next();
		System.out.println("Enter a password:");
		String password=sc.next();
		try {
			Connection con = DatabaseConnection.getConnection();
			String query = "select * from adminLoginCredentals";
			PreparedStatement ps = con.prepareStatement(query);
		    ResultSet rs = ps.executeQuery();
		   while(rs.next()) {
			   if(rs.getString("username").equals(userName)&&rs.getString("password").equals(password))
				   return true;
		   }
		}
		catch (Exception e) {
            e.printStackTrace();
        }
		return false;
	}
}
