package services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import databaseOperations.DatabaseConnection;

public class UpdateDetails {
    static Scanner sc=new Scanner(System.in);
	public static void updateMobileNumber(long accNo) {
		System.out.println("Enter your new mobile number:");
		long mobileNo=sc.nextLong();
		try {
    		Connection con = DatabaseConnection.getConnection();
    		String query="update customerdetails set mobilenumber=? where accountnumber=?";
    		PreparedStatement ps=con.prepareStatement(query);
    		ps.setLong(1, mobileNo);
    		ps.setLong(2, accNo);
    		int rows=ps.executeUpdate();
    		if(rows>=1) 
    			System.out.println("Customer mobile number updated successfully.\n");
    		else 
    			System.out.println("Check the account number.\n");
    	}
    	catch(Exception e){
    		e.printStackTrace();
    	}
	}
}
